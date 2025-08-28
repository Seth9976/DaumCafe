package H8;

import Z7.B;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.internal.O;

public abstract class o {
    public static final l BlockingContext = null;
    public static final int CORE_POOL_SIZE = 0;
    public static final String DEFAULT_SCHEDULER_NAME = null;
    public static final long IDLE_WORKER_KEEP_ALIVE_NS = 0L;
    public static final int MAX_POOL_SIZE = 0;
    public static final l NonBlockingContext = null;
    public static final int TASK_NON_BLOCKING = 0;
    public static final int TASK_PROBABLY_BLOCKING = 1;
    public static final long WORK_STEALING_TIME_RESOLUTION_NS;
    public static j schedulerTimeSource;

    static {
        o.DEFAULT_SCHEDULER_NAME = O.systemProp("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");
        o.WORK_STEALING_TIME_RESOLUTION_NS = O.systemProp$default("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 0L, 0L, 12, null);
        o.CORE_POOL_SIZE = O.systemProp$default("kotlinx.coroutines.scheduler.core.pool.size", B.coerceAtLeast(O.getAVAILABLE_PROCESSORS(), 2), 1, 0, 8, null);
        o.MAX_POOL_SIZE = O.systemProp$default("kotlinx.coroutines.scheduler.max.pool.size", 0x1FFFFE, 0, 0x1FFFFE, 4, null);
        o.IDLE_WORKER_KEEP_ALIVE_NS = TimeUnit.SECONDS.toNanos(O.systemProp$default("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 0L, 0L, 12, null));
        o.schedulerTimeSource = h.INSTANCE;
        o.NonBlockingContext = new m(0);
        o.BlockingContext = new m(1);
    }

    public static final boolean isBlocking(k k0) {
        return ((m)k0.taskContext).getTaskMode() == 1;
    }
}

