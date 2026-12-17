package ar.edu.dai.robotmonitor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ar.edu.dai.robotmonitor.data.DefaultRobotRepository
import ar.edu.dai.robotmonitor.local.RobotDatabase
import ar.edu.dai.robotmonitor.mock.MockSettings
import ar.edu.dai.robotmonitor.model.Robot
import ar.edu.dai.robotmonitor.model.RobotRules
import ar.edu.dai.robotmonitor.model.ValidationResult
import ar.edu.dai.robotmonitor.remote.ApiClient
import ar.edu.dai.robotmonitor.ui.FleetFilter
import ar.edu.dai.robotmonitor.ui.FleetStatus
import ar.edu.dai.robotmonitor.ui.RobotOperationUiState
import ar.edu.dai.robotmonitor.ui.RobotUiState
import ar.edu.dai.robotmonitor.ui.RobotViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: RobotViewModel by viewModels {
        val db = RobotDatabase.get(applicationContext)
        val settings = MockSettings(applicationContext)
        val client = ApiClient(settings)
        val repository = DefaultRobotRepository(db.robotDao(), client)
        RobotViewModel.factory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(primary = Color(0xFF174C72))) {
                val state by viewModel.uiState.collectAsStateWithLifecycle()
                RobotScreen(
                    state = state,
                    onSearchChange = viewModel::onSearchChange,
                    onFilterChange = viewModel::onFilterChange,
                    onRefresh = viewModel::refreshFleet,
                    onFetchOperator = viewModel::fetchOperator,
                    onRequestOperation = viewModel::requestOperation
                )
            }
        }
    }
}

@Composable
fun RobotScreen(
    state: RobotUiState,
    onSearchChange: (String) -> Unit,
    onFilterChange: (FleetFilter) -> Unit,
    onRefresh: () -> Unit,
    onFetchOperator: () -> Unit,
    onRequestOperation: (String) -> Unit
) {
    Scaffold { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Text("Robot Operations Monitor", style = MaterialTheme.typography.headlineSmall)
                Text("DAI · MVVM + Room + StateFlow", style = MaterialTheme.typography.labelMedium)
            }
            item {
                Card(Modifier.fillMaxWidth()) {
                    Column(
                        Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Text("Operador", style = MaterialTheme.typography.titleSmall)
                        OutlinedButton(
                            onClick = onFetchOperator,
                            enabled = !state.operatorLoading
                        ) { Text("Consultar operador") }
                        if (state.operatorLoading) LinearProgressIndicator(Modifier.fillMaxWidth())
                        Text(state.operatorMessage, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
            item {
                OutlinedTextField(
                    value = state.searchQuery,
                    onValueChange = onSearchChange,
                    label = { Text("Buscar por nombre o ID") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = state.filter == FleetFilter.ALL,
                        onClick = { onFilterChange(FleetFilter.ALL) },
                        label = { Text("Todos") }
                    )
                    FilterChip(
                        selected = state.filter == FleetFilter.CRITICAL,
                        onClick = { onFilterChange(FleetFilter.CRITICAL) },
                        label = { Text("Críticos") }
                    )
                }
            }
            item {
                Button(
                    onClick = onRefresh,
                    enabled = !state.isRefreshing,
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Actualizar") }
                if (state.isRefreshing) LinearProgressIndicator(Modifier.fillMaxWidth())

                val statusText = when (val s = state.fleetStatus) {
                    FleetStatus.InitialLoading -> "Cargando flota inicial..."
                    FleetStatus.EmptyConfirmed -> "Flota vacía confirmada."
                    is FleetStatus.ErrorNoData -> "Error sin datos locales: ${s.message}"
                    is FleetStatus.ErrorWithData -> "Error al actualizar (mostrando datos guardados): ${s.message}"
                    FleetStatus.Ready -> "Flota sincronizada (${state.robots.size} robots en total)."
                }
                Text(statusText, style = MaterialTheme.typography.bodyMedium)
                Text("Última solicitud: ${state.lastOperationSummary}", style = MaterialTheme.typography.bodySmall)
            }
            item {
                Text("Mostrando: ${state.visibleRobots.size}", style = MaterialTheme.typography.titleMedium)
            }
            items(state.visibleRobots, key = { it.id }) { robot ->
                RobotCard(
                    robot = robot,
                    operationState = state.operationStates[robot.id],
                    onOperation = { onRequestOperation(robot.id) }
                )
            }
        }
    }
}

@Composable
private fun RobotCard(
    robot: Robot,
    operationState: RobotOperationUiState?,
    onOperation: () -> Unit
) {
    val isInFlight = operationState is RobotOperationUiState.InProgress
    val validation = RobotRules.validateOperation(robot, isRequestInFlight = isInFlight)
    val ageSeconds = RobotRules.telemetryAgeSeconds(robot)

    Card(Modifier.fillMaxWidth()) {
        Column(
            Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Text("${robot.id} · ${robot.name}", style = MaterialTheme.typography.titleMedium)
            Text("Sector: ${robot.sector}")
            Text("Batería: ${robot.battery}% · Estado: ${robot.status}")
            LinearProgressIndicator(
                progress = { (robot.battery / 100f).coerceIn(0f, 1f) },
                modifier = Modifier.fillMaxWidth()
            )
            Text("Antigüedad de telemetría: ${ageSeconds}s", style = MaterialTheme.typography.bodySmall)

            if (validation is ValidationResult.Denied) {
                Text(
                    text = "No disponible: ${validation.reasons.joinToString(" ")}",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            operationState?.let { opState ->
                val opText = when (opState) {
                    RobotOperationUiState.InProgress -> "Solicitud en curso..."
                    is RobotOperationUiState.Accepted -> "Aceptada: ${opState.detail} (no confirma ejecución física)."
                    is RobotOperationUiState.Rejected -> "Rechazada: ${opState.detail}"
                    is RobotOperationUiState.Unknown -> "Resultado desconocido: ${opState.reason}"
                    is RobotOperationUiState.Blocked -> "Bloqueada: ${opState.reasons.joinToString(" ")}"
                }
                Text(opText, style = MaterialTheme.typography.bodySmall)
            }

            Button(
                onClick = onOperation,
                enabled = validation is ValidationResult.Allowed,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (isInFlight) "Enviando..." else "Solicitar operación")
            }
        }
    }
}