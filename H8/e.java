package H8;

import Z7.B;
import java.util.concurrent.Executor;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.m;
import kotlinx.coroutines.A0;
import kotlinx.coroutines.L;
import kotlinx.coroutines.internal.O;

public final class e extends A0 implements Executor {
    public static final e INSTANCE;
    public static final L b;

    static {
        e.INSTANCE = new e();  // 初始化器: Lkotlinx/coroutines/A0;-><init>()V
        int v = O.systemProp$default("kotlinx.coroutines.io.parallelism", B.coerceAtLeast(0x40, O.getAVAILABLE_PROCESSORS()), 0, 0, 12, null);
        e.b = p.INSTANCE.limitedParallelism(v);
    }

    @Override  // kotlinx.coroutines.A0
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override  // kotlinx.coroutines.L
    public void dispatch(m m0, Runnable runnable0) {
        e.b.dispatch(m0, runnable0);
    }

    @Override  // kotlinx.coroutines.L
    public void dispatchYield(m m0, Runnable runnable0) {
        e.b.dispatchYield(m0, runnable0);
    }

    @Override
    public void execute(Runnable runnable0) {
        this.dispatch(EmptyCoroutineContext.INSTANCE, runnable0);
    }

    @Override  // kotlinx.coroutines.A0
    public Executor getExecutor() {
        return this;
    }

    @Override  // kotlinx.coroutines.L
    public L limitedParallelism(int v) {
        return p.INSTANCE.limitedParallelism(v);
    }

    @Override  // kotlinx.coroutines.L
    public String toString() {
        return "Dispatchers.IO";
    }
}

