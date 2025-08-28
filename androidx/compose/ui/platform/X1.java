package androidx.compose.ui.platform;

public final class x1 {
    public static final x1 a;

    static {
        x1.a = new x1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final C1 getDefault() {
        return ViewCompositionStrategy.DisposeOnDetachedFromWindowOrReleasedFromPool.INSTANCE;
    }
}

