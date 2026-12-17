package ar.edu.dai.robotmonitor.data

import ar.edu.dai.robotmonitor.local.RobotDao
import ar.edu.dai.robotmonitor.mock.OperatorSource
import ar.edu.dai.robotmonitor.model.Robot
import ar.edu.dai.robotmonitor.model.toDomain
import ar.edu.dai.robotmonitor.model.toEntity
import ar.edu.dai.robotmonitor.remote.ApiClient
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

sealed interface SyncResult {
    data class Success(val count: Int) : SyncResult
    data class Error(val cause: Throwable) : SyncResult
}

sealed interface OperationOutcome {
    data class Accepted(val detail: String) : OperationOutcome
    data class Rejected(val detail: String) : OperationOutcome
    data class Unknown(val reason: String) : OperationOutcome
}

sealed interface OperatorResult {
    data class Success(val sourceLabel: String, val name: String, val username: String) : OperatorResult
    data class Error(val cause: Throwable) : OperatorResult
}

interface RobotRepository {
    fun observeRobots(): Flow<List<Robot>>
    suspend fun refreshFleet(): SyncResult
    suspend fun requestOperation(robotId: String): OperationOutcome
    suspend fun fetchOperator(): OperatorResult
}

class DefaultRobotRepository(
    private val dao: RobotDao,
    private val client: ApiClient
) : RobotRepository {

    override fun observeRobots(): Flow<List<Robot>> =
        dao.observarTodos().map { entities -> entities.map { it.toDomain() } }

    override suspend fun refreshFleet(): SyncResult = withContext(Dispatchers.IO) {
        try {
            val remoteRobots = client.api.obtenerRobots()
            dao.reemplazarTodos(remoteRobots.map { it.toEntity() })
            SyncResult.Success(remoteRobots.size)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            SyncResult.Error(e)
        }
    }

    override suspend fun requestOperation(robotId: String): OperationOutcome =
        withContext(Dispatchers.IO) {
            try {
                val reply = client.api.solicitarOperacion(robotId)
                if (reply.accepted) {
                    OperationOutcome.Accepted(reply.detail)
                } else {
                    OperationOutcome.Rejected(reply.detail)
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                OperationOutcome.Unknown(
                    e.message ?: "Error de comunicación; no se pudo confirmar el resultado."
                )
            }
        }

    override suspend fun fetchOperator(): OperatorResult = withContext(Dispatchers.IO) {
        try {
            val isPublic = client.operatorSource() == OperatorSource.PUBLIC
            val sourceLabel = if (isPublic) "HTTPS público" else "Mock local"
            val api = if (isPublic) client.publicOperator else client.mockOperator
            val operator = api.consultarOperador()
            OperatorResult.Success(sourceLabel, operator.name, operator.username)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            OperatorResult.Error(e)
        }
    }
}