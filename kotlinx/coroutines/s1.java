package kotlinx.coroutines;

import kotlinx.coroutines.internal.N;
import kotlinx.coroutines.internal.V;

public final class s1 {
    public static final s1 INSTANCE;
    public static final ThreadLocal a;

    static {
        s1.INSTANCE = new s1();  // 初始化器: Ljava/lang/Object;-><init>()V
        s1.a = V.commonThreadLocal(new N("ThreadLocalEventLoop"));
    }

    public final p0 currentOrNull$kotlinx_coroutines_core() {
        return (p0)s1.a.get();
    }

    public final p0 getEventLoop$kotlinx_coroutines_core() {
        ThreadLocal threadLocal0 = s1.a;
        p0 p00 = (p0)threadLocal0.get();
        if(p00 == null) {
            p00 = w0.createEventLoop();
            threadLocal0.set(p00);
        }
        return p00;
    }

    public final void resetEventLoop$kotlinx_coroutines_core() {
        s1.a.set(null);
    }

    public final void setEventLoop$kotlinx_coroutines_core(p0 p00) {
        s1.a.set(p00);
    }
}

