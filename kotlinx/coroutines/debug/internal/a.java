package kotlinx.coroutines.debug.internal;

public final class a {
    public static final a INSTANCE;
    public static boolean a;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final boolean isInstalledStatically$kotlinx_coroutines_core() {
        return a.a;
    }

    public final void setInstalledStatically$kotlinx_coroutines_core(boolean z) {
        a.a = z;
    }
}

