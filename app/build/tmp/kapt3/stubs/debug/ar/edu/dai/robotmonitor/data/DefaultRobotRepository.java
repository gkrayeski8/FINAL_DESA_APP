package ar.edu.dai.robotmonitor.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u0014\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bH\u0016J\u000e\u0010\u000e\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@\u00a2\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lar/edu/dai/robotmonitor/data/DefaultRobotRepository;", "Lar/edu/dai/robotmonitor/data/RobotRepository;", "dao", "Lar/edu/dai/robotmonitor/local/RobotDao;", "client", "Lar/edu/dai/robotmonitor/remote/ApiClient;", "(Lar/edu/dai/robotmonitor/local/RobotDao;Lar/edu/dai/robotmonitor/remote/ApiClient;)V", "fetchOperator", "Lar/edu/dai/robotmonitor/data/OperatorResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeRobots", "Lkotlinx/coroutines/flow/Flow;", "", "Lar/edu/dai/robotmonitor/model/Robot;", "refreshFleet", "Lar/edu/dai/robotmonitor/data/SyncResult;", "requestOperation", "Lar/edu/dai/robotmonitor/data/OperationOutcome;", "robotId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class DefaultRobotRepository implements ar.edu.dai.robotmonitor.data.RobotRepository {
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.local.RobotDao dao = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.remote.ApiClient client = null;
    
    public DefaultRobotRepository(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.local.RobotDao dao, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.remote.ApiClient client) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<ar.edu.dai.robotmonitor.model.Robot>> observeRobots() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object refreshFleet(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super ar.edu.dai.robotmonitor.data.SyncResult> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object requestOperation(@org.jetbrains.annotations.NotNull()
    java.lang.String robotId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super ar.edu.dai.robotmonitor.data.OperationOutcome> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object fetchOperator(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super ar.edu.dai.robotmonitor.data.OperatorResult> $completion) {
        return null;
    }
}