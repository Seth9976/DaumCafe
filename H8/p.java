package H8;

import kotlin.coroutines.m;
import kotlinx.coroutines.L;
import kotlinx.coroutines.internal.t;

public final class p extends L {
    public static final p INSTANCE;

    static {
        p.INSTANCE = new p();  // 初始化器: Lkotlinx/coroutines/L;-><init>()V
    }

    @Override  // kotlinx.coroutines.L
    public void dispatch(m m0, Runnable runnable0) {
        f.INSTANCE.dispatchWithContext$kotlinx_coroutines_core(runnable0, o.BlockingContext, false);
    }

    @Override  // kotlinx.coroutines.L
    public void dispatchYield(m m0, Runnable runnable0) {
        f.INSTANCE.dispatchWithContext$kotlinx_coroutines_core(runnable0, o.BlockingContext, true);
    }

    @Override  // kotlinx.coroutines.L
    public L limitedParallelism(int v) {
        t.checkParallelism(v);
        return v >= o.MAX_POOL_SIZE ? this : super.limitedParallelism(v);
    }
}

