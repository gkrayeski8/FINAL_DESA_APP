package ar.edu.dai.robotmonitor.model;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0004J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Lar/edu/dai/robotmonitor/model/RobotRules;", "", "()V", "MAX_TELEMETRY_AGE_MS", "", "MIN_BATTERY_FOR_OPERATION", "", "STATUS_ERROR", "", "STATUS_IDLE", "isCritical", "", "robot", "Lar/edu/dai/robotmonitor/model/Robot;", "telemetryAgeSeconds", "nowMs", "validateOperation", "Lar/edu/dai/robotmonitor/model/ValidationResult;", "isRequestInFlight", "app_debug"})
public final class RobotRules {
    public static final int MIN_BATTERY_FOR_OPERATION = 20;
    public static final long MAX_TELEMETRY_AGE_MS = 30000L;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String STATUS_IDLE = "IDLE";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String STATUS_ERROR = "ERROR";
    @org.jetbrains.annotations.NotNull()
    public static final ar.edu.dai.robotmonitor.model.RobotRules INSTANCE = null;
    
    private RobotRules() {
        super();
    }
    
    public final boolean isCritical(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.model.Robot robot) {
        return false;
    }
    
    public final long telemetryAgeSeconds(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.model.Robot robot, long nowMs) {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.model.ValidationResult validateOperation(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.model.Robot robot, boolean isRequestInFlight, long nowMs) {
        return null;
    }
}