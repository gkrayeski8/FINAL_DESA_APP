package ar.edu.dai.robotmonitor.local;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00a7@\u00a2\u0006\u0002\u0010\tJ\u0014\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u000bH\'J\u001c\u0010\f\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0097@\u00a2\u0006\u0002\u0010\t\u00a8\u0006\r"}, d2 = {"Lar/edu/dai/robotmonitor/local/RobotDao;", "", "eliminarTodos", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertarTodos", "robots", "", "Lar/edu/dai/robotmonitor/local/RobotEntity;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observarTodos", "Lkotlinx/coroutines/flow/Flow;", "reemplazarTodos", "app_debug"})
@androidx.room.Dao()
public abstract interface RobotDao {
    
    @androidx.room.Query(value = "SELECT * FROM robots ORDER BY id")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<ar.edu.dai.robotmonitor.local.RobotEntity>> observarTodos();
    
    @androidx.room.Query(value = "DELETE FROM robots")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object eliminarTodos(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 3)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertarTodos(@org.jetbrains.annotations.NotNull()
    java.util.List<ar.edu.dai.robotmonitor.local.RobotEntity> robots, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Transaction()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object reemplazarTodos(@org.jetbrains.annotations.NotNull()
    java.util.List<ar.edu.dai.robotmonitor.local.RobotEntity> robots, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
        
        @androidx.room.Transaction()
        @org.jetbrains.annotations.Nullable()
        public static java.lang.Object reemplazarTodos(@org.jetbrains.annotations.NotNull()
        ar.edu.dai.robotmonitor.local.RobotDao $this, @org.jetbrains.annotations.NotNull()
        java.util.List<ar.edu.dai.robotmonitor.local.RobotEntity> robots, @org.jetbrains.annotations.NotNull()
        kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
            return null;
        }
    }
}