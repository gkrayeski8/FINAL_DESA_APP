package ar.edu.dai.robotmonitor.ui

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import ar.edu.dai.robotmonitor.data.OperationOutcome
import ar.edu.dai.robotmonitor.data.OperatorResult
import ar.edu.dai.robotmonitor.data.RobotRepository
import ar.edu.dai.robotmonitor.data.SyncResult
import ar.edu.dai.robotmonitor.model.Robot
import ar.edu.dai.robotmonitor.model.RobotRules
import ar.edu.dai.robotmonitor.model.ValidationResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class FleetFilter { ALL, CRITICAL }

sealed interface RobotOperationUiState {
    data object InProgress : RobotOperationUiState
    data class Accepted(val detail: String) : RobotOperationUiState
    data class Rejected(val detail: String) : RobotOperationUiState
    data class Unknown(val reason: String) : RobotOperationUiState
    data class Blocked(val reasons: List<String>) : RobotOperationUiState
}

sealed interface FleetStatus {
    data object InitialLoading : FleetStatus
    data object EmptyConfirmed : FleetStatus
    data class ErrorNoData(val message: String) : FleetStatus
    data class ErrorWithData(val message: String) : FleetStatus
    data object Ready : FleetStatus
}

data class RobotUiState(
    val robots: List<Robot> = emptyList(),
    val visibleRobots: List<Robot> = emptyList(),
    val filter: FleetFilter = FleetFilter.ALL,
    val searchQuery: String = "",
    val isRefreshing: Boolean = false,
    val fleetStatus: FleetStatus = FleetStatus.InitialLoading,
    val operatorLoading: Boolean = false,
    val operatorMessage: String = "Sin consulta",
    val operationStates: Map<String, RobotOperationUiState> = emptyMap(),
    val lastOperationSummary: String = "Sin solicitudes"
)

private data class SyncInternalState(
    val isRefreshing: Boolean = false,
    val hasSuccessfulSync: Boolean = false,
    val lastErrorMessage: String? = null,
    val operatorLoading: Boolean = false,
    val operatorMessage: String = "Sin consulta",
    val operationStates: Map<String, RobotOperationUiState> = emptyMap(),
    val lastOperationSummary: String = "Sin solicitudes"
)

class RobotViewModel(
    private val repository: RobotRepository,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val searchQuery: StateFlow<String> =
        savedStateHandle.getStateFlow(KEY_SEARCH, "")

    private val filter: StateFlow<FleetFilter> =
        savedStateHandle.getStateFlow(KEY_FILTER, FleetFilter.ALL)

    private val internalState = MutableStateFlow(SyncInternalState())
    private val latestRobots = MutableStateFlow<List<Robot>>(emptyList())

    val uiState: StateFlow<RobotUiState> = combine(
        repository.observeRobots(),
        searchQuery,
        filter,
        internalState
    ) { robots, query, activeFilter, internal ->
        latestRobots.value = robots

        val visible = robots.filter { robot ->
            val matchesFilter = when (activeFilter) {
                FleetFilter.ALL -> true
                FleetFilter.CRITICAL -> RobotRules.isCritical(robot)
            }
            val matchesQuery = query.isBlank() ||
                    robot.name.contains(query, ignoreCase = true) ||
                    robot.id.contains(query, ignoreCase = true)
            matchesFilter && matchesQuery
        }

        val status = when {
            internal.isRefreshing && robots.isEmpty() && internal.lastErrorMessage == null ->
                FleetStatus.InitialLoading
            internal.lastErrorMessage != null && robots.isEmpty() ->
                FleetStatus.ErrorNoData(internal.lastErrorMessage)
            internal.lastErrorMessage != null && robots.isNotEmpty() ->
                FleetStatus.ErrorWithData(internal.lastErrorMessage)
            robots.isEmpty() && internal.hasSuccessfulSync ->
                FleetStatus.EmptyConfirmed
            robots.isEmpty() ->
                FleetStatus.InitialLoading
            else -> FleetStatus.Ready
        }

        RobotUiState(
            robots = robots,
            visibleRobots = visible,
            filter = activeFilter,
            searchQuery = query,
            isRefreshing = internal.isRefreshing,
            fleetStatus = status,
            operatorLoading = internal.operatorLoading,
            operatorMessage = internal.operatorMessage,
            operationStates = internal.operationStates,
            lastOperationSummary = internal.lastOperationSummary
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = RobotUiState()
    )

    init {
        refreshFleet()
    }

    fun onSearchChange(value: String) {
        savedStateHandle[KEY_SEARCH] = value
    }

    fun onFilterChange(newFilter: FleetFilter) {
        savedStateHandle[KEY_FILTER] = newFilter
    }

    fun refreshFleet() {
        if (internalState.value.isRefreshing) return
        internalState.update { it.copy(isRefreshing = true) }
        viewModelScope.launch {
            when (val result = repository.refreshFleet()) {
                is SyncResult.Success -> internalState.update {
                    it.copy(
                        isRefreshing = false,
                        hasSuccessfulSync = true,
                        lastErrorMessage = null
                    )
                }
                is SyncResult.Error -> internalState.update {
                    it.copy(
                        isRefreshing = false,
                        lastErrorMessage = "No se pudo actualizar la flota. Verificá la conexión."
                    )
                }
            }
        }
    }

    fun fetchOperator() {
        if (internalState.value.operatorLoading) return
        internalState.update {
            it.copy(operatorLoading = true, operatorMessage = "Consultando operador...")
        }
        viewModelScope.launch {
            when (val result = repository.fetchOperator()) {
                is OperatorResult.Success -> internalState.update {
                    it.copy(
                        operatorLoading = false,
                        operatorMessage = "${result.sourceLabel}: ${result.name} (${result.username})"
                    )
                }
                is OperatorResult.Error -> internalState.update {
                    it.copy(
                        operatorLoading = false,
                        operatorMessage = "No se pudo consultar el operador."
                    )
                }
            }
        }
    }

    fun requestOperation(robotId: String) {
        val robot = latestRobots.value.find { it.id == robotId } ?: return
        val inFlight = internalState.value.operationStates[robotId] is RobotOperationUiState.InProgress

        when (val validation = RobotRules.validateOperation(robot, isRequestInFlight = inFlight)) {
            is ValidationResult.Denied -> {
                val summary = "$robotId: ${validation.reasons.joinToString(" ")}"
                internalState.update { state ->
                    state.copy(
                        operationStates = state.operationStates + (robotId to RobotOperationUiState.Blocked(validation.reasons)),
                        lastOperationSummary = summary
                    )
                }
                return
            }
            ValidationResult.Allowed -> Unit
        }

        internalState.update { state ->
            state.copy(
                operationStates = state.operationStates + (robotId to RobotOperationUiState.InProgress),
                lastOperationSummary = "$robotId: solicitud en curso..."
            )
        }

        viewModelScope.launch {
            val newState = when (val outcome = repository.requestOperation(robotId)) {
                is OperationOutcome.Accepted ->
                    RobotOperationUiState.Accepted(outcome.detail)
                is OperationOutcome.Rejected ->
                    RobotOperationUiState.Rejected(outcome.detail)
                is OperationOutcome.Unknown ->
                    RobotOperationUiState.Unknown(outcome.reason)
            }
            val summary = when (newState) {
                is RobotOperationUiState.Accepted ->
                    "$robotId: solicitud aceptada (${newState.detail}). La aceptación no confirma ejecución física."
                is RobotOperationUiState.Rejected ->
                    "$robotId: solicitud rechazada (${newState.detail})."
                is RobotOperationUiState.Unknown ->
                    "$robotId: resultado desconocido (${newState.reason}). No se reenviará automáticamente."
                else -> "$robotId: sin cambios."
            }
            internalState.update { state ->
                state.copy(
                    operationStates = state.operationStates + (robotId to newState),
                    lastOperationSummary = summary
                )
            }
        }
    }

    companion object {
        private const val KEY_SEARCH = "search_query"
        private const val KEY_FILTER = "fleet_filter"

        fun factory(repository: RobotRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(
                    modelClass: Class<T>,
                    extras: CreationExtras
                ): T {
                    val savedStateHandle = extras.createSavedStateHandle()
                    return RobotViewModel(repository, savedStateHandle) as T
                }
            }
    }
}