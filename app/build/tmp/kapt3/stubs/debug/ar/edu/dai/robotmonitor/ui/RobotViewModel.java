package ar.edu.dai.robotmonitor.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\tJ\u000e\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0011J\u0006\u0010\u001c\u001a\u00020\u0017J\u000e\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u0011R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006 "}, d2 = {"Lar/edu/dai/robotmonitor/ui/RobotViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lar/edu/dai/robotmonitor/data/RobotRepository;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "(Lar/edu/dai/robotmonitor/data/RobotRepository;Landroidx/lifecycle/SavedStateHandle;)V", "filter", "Lkotlinx/coroutines/flow/StateFlow;", "Lar/edu/dai/robotmonitor/ui/FleetFilter;", "internalState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lar/edu/dai/robotmonitor/ui/SyncInternalState;", "latestRobots", "", "Lar/edu/dai/robotmonitor/model/Robot;", "searchQuery", "", "uiState", "Lar/edu/dai/robotmonitor/ui/RobotUiState;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "fetchOperator", "", "onFilterChange", "newFilter", "onSearchChange", "value", "refreshFleet", "requestOperation", "robotId", "Companion", "app_debug"})
public final class RobotViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.data.RobotRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.SavedStateHandle savedStateHandle = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> searchQuery = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<ar.edu.dai.robotmonitor.ui.FleetFilter> filter = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<ar.edu.dai.robotmonitor.ui.SyncInternalState> internalState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<ar.edu.dai.robotmonitor.model.Robot>> latestRobots = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<ar.edu.dai.robotmonitor.ui.RobotUiState> uiState = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_SEARCH = "search_query";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_FILTER = "fleet_filter";
    @org.jetbrains.annotations.NotNull()
    public static final ar.edu.dai.robotmonitor.ui.RobotViewModel.Companion Companion = null;
    
    public RobotViewModel(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.data.RobotRepository repository, @org.jetbrains.annotations.NotNull()
    androidx.lifecycle.SavedStateHandle savedStateHandle) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<ar.edu.dai.robotmonitor.ui.RobotUiState> getUiState() {
        return null;
    }
    
    public final void onSearchChange(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    public final void onFilterChange(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.ui.FleetFilter newFilter) {
    }
    
    public final void refreshFleet() {
    }
    
    public final void fetchOperator() {
    }
    
    public final void requestOperation(@org.jetbrains.annotations.NotNull()
    java.lang.String robotId) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lar/edu/dai/robotmonitor/ui/RobotViewModel$Companion;", "", "()V", "KEY_FILTER", "", "KEY_SEARCH", "factory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "repository", "Lar/edu/dai/robotmonitor/data/RobotRepository;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final androidx.lifecycle.ViewModelProvider.Factory factory(@org.jetbrains.annotations.NotNull()
        ar.edu.dai.robotmonitor.data.RobotRepository repository) {
            return null;
        }
    }
}