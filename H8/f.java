package H8;

import kotlinx.coroutines.L;
import kotlinx.coroutines.internal.t;

public final class f extends i {
    public static final f INSTANCE;

    static {
        f.INSTANCE = new f(o.CORE_POOL_SIZE, o.MAX_POOL_SIZE, o.IDLE_WORKER_KEEP_ALIVE_NS, o.DEFAULT_SCHEDULER_NAME);  // 初始化器: LH8/i;-><init>(IIJLjava/lang/String;)V
    }

    @Override  // H8.i
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override  // kotlinx.coroutines.L
    public L limitedParallelism(int v) {
        t.checkParallelism(v);
        return v >= o.CORE_POOL_SIZE ? this : super.limitedParallelism(v);
    }

    public final void shutdown$kotlinx_coroutines_core() {
        super.close();
    }

    @Override  // kotlinx.coroutines.L
    public String toString() {
        return "Dispatchers.Default";
    }
}

