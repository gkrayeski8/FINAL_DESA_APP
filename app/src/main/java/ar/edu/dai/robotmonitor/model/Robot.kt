package ar.edu.dai.robotmonitor.model

import ar.edu.dai.robotmonitor.local.RobotEntity
import ar.edu.dai.robotmonitor.remote.RobotDto

data class Robot(
    val id: String,
    val name: String,
    val sector: String,
    val battery: Int,
    val status: String,
    val updatedAt: Long
)

sealed interface ValidationResult {
    data object Allowed : ValidationResult
    data class Denied(val reasons: List<String>) : ValidationResult
}

object RobotRules {
    const val MIN_BATTERY_FOR_OPERATION = 20
    const val MAX_TELEMETRY_AGE_MS = 30_000L
    const val STATUS_IDLE = "IDLE"
    const val STATUS_ERROR = "ERROR"

    fun isCritical(robot: Robot): Boolean =
        robot.status.equals(STATUS_ERROR, ignoreCase = true) ||
                robot.battery < MIN_BATTERY_FOR_OPERATION

    fun telemetryAgeSeconds(robot: Robot, nowMs: Long = System.currentTimeMillis()): Long =
        ((nowMs - robot.updatedAt) / 1000L).coerceAtLeast(0L)

    fun validateOperation(
        robot: Robot,
        isRequestInFlight: Boolean,
        nowMs: Long = System.currentTimeMillis()
    ): ValidationResult {
        val reasons = buildList {
            if (!robot.status.equals(STATUS_IDLE, ignoreCase = true)) {
                add("Estado debe ser IDLE (actual: ${robot.status}).")
            }
            if (robot.battery < MIN_BATTERY_FOR_OPERATION) {
                add("Batería insuficiente (${robot.battery}%, mínimo $MIN_BATTERY_FOR_OPERATION%).")
            }
            val ageMs = (nowMs - robot.updatedAt).coerceAtLeast(0L)
            if (ageMs > MAX_TELEMETRY_AGE_MS) {
                add("Telemetría desactualizada (${ageMs / 1000L}s, máximo ${MAX_TELEMETRY_AGE_MS / 1000L}s).")
            }
            if (isRequestInFlight) {
                add("Ya hay una solicitud en curso para este robot.")
            }
        }
        return if (reasons.isEmpty()) ValidationResult.Allowed else ValidationResult.Denied(reasons)
    }
}

fun RobotDto.toEntity(): RobotEntity = RobotEntity(
    id = id,
    name = name,
    sector = sector,
    battery = battery,
    status = status,
    updatedAt = updatedAt
)

fun RobotEntity.toDomain(): Robot = Robot(
    id = id,
    name = name,
    sector = sector,
    battery = battery,
    status = status,
    updatedAt = updatedAt
)