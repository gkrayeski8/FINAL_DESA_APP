package ar.edu.dai.robotmonitor.remote;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0016\u001a\u00020\u0017H\u0086@\u00a2\u0006\u0002\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2 = {"Lar/edu/dai/robotmonitor/remote/ApiClient;", "", "settings", "Lar/edu/dai/robotmonitor/mock/MockSettings;", "(Lar/edu/dai/robotmonitor/mock/MockSettings;)V", "api", "Lar/edu/dai/robotmonitor/remote/RobotApi;", "getApi", "()Lar/edu/dai/robotmonitor/remote/RobotApi;", "mock", "Lar/edu/dai/robotmonitor/mock/MockHttpInterceptor;", "getMock", "()Lar/edu/dai/robotmonitor/mock/MockHttpInterceptor;", "mockOperator", "Lar/edu/dai/robotmonitor/remote/OperatorApi;", "getMockOperator", "()Lar/edu/dai/robotmonitor/remote/OperatorApi;", "mockRetrofit", "Lretrofit2/Retrofit;", "kotlin.jvm.PlatformType", "publicOperator", "getPublicOperator", "operatorSource", "Lar/edu/dai/robotmonitor/mock/OperatorSource;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class ApiClient {
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.mock.MockSettings settings = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.mock.MockHttpInterceptor mock = null;
    private final retrofit2.Retrofit mockRetrofit = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.remote.RobotApi api = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.remote.OperatorApi mockOperator = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.remote.OperatorApi publicOperator = null;
    
    public ApiClient(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.mock.MockSettings settings) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.mock.MockHttpInterceptor getMock() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object operatorSource(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super ar.edu.dai.robotmonitor.mock.OperatorSource> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.remote.RobotApi getApi() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.remote.OperatorApi getMockOperator() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.remote.OperatorApi getPublicOperator() {
        return null;
    }
}