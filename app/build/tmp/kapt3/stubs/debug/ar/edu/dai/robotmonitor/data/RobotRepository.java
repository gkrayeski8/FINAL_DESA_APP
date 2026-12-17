package ar.edu.dai.robotmonitor.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H&J\u000e\u0010\t\u001a\u00020\nH\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u00a6@\u00a2\u0006\u0002\u0010\u000f\u00a8\u0006\u0010"}, d2 = {"Lar/edu/dai/robotmonitor/data/RobotRepository;", "", "fetchOperator", "Lar/edu/dai/robotmonitor/data/OperatorResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeRobots", "Lkotlinx/coroutines/flow/Flow;", "", "Lar/edu/dai/robotmonitor/model/Robot;", "refreshFleet", "Lar/edu/dai/robotmonitor/data/SyncResult;", "requestOperation", "Lar/edu/dai/robotmonitor/data/OperationOutcome;", "robotId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface RobotRepository {
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<ar.edu.dai.robotmonitor.model.Robot>> observeRobots();
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object refreshFleet(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super ar.edu.dai.robotmonitor.data.SyncResult> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object requestOperation(@org.jetbrains.annotations.NotNull()
    java.lang.String robotId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super ar.edu.dai.robotmonitor.data.OperationOutcome> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object fetchOperator(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super ar.edu.dai.robotmonitor.data.OperatorResult> $completion);
}