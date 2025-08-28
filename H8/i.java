package H8;

import java.util.concurrent.Executor;
import kotlin.coroutines.m;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.A0;

public class i extends A0 {
    public final int b;
    public final int c;
    public final long d;
    public final String e;
    public d f;

    public i() {
        this(0, 0, 0L, null, 15, null);
    }

    public i(int v, int v1, long v2, String s) {
        super();
        this.b = v;
        this.c = v1;
        this.d = v2;
        this.e = s;
        this.f = new d(v, v1, v2, s);
    }

    public i(int v, int v1, long v2, String s, int v3, s s1) {
        if((v3 & 1) != 0) {
            v = o.CORE_POOL_SIZE;
        }
        if((v3 & 2) != 0) {
            v1 = o.MAX_POOL_SIZE;
        }
        if((v3 & 4) != 0) {
            v2 = o.IDLE_WORKER_KEEP_ALIVE_NS;
        }
        if((v3 & 8) != 0) {
            s = "CoroutineScheduler";
        }
        this(v, v1, v2, s);
    }

    @Override  // kotlinx.coroutines.A0
    public void close() {
        this.f.close();
    }

    @Override  // kotlinx.coroutines.L
    public void dispatch(m m0, Runnable runnable0) {
        d.dispatch$default(this.f, runnable0, null, false, 6, null);
    }

    public final void dispatchWithContext$kotlinx_coroutines_core(Runnable runnable0, l l0, boolean z) {
        this.f.dispatch(runnable0, l0, z);
    }

    @Override  // kotlinx.coroutines.L
    public void dispatchYield(m m0, Runnable runnable0) {
        d.dispatch$default(this.f, runnable0, null, true, 2, null);
    }

    @Override  // kotlinx.coroutines.A0
    public Executor getExecutor() {
        return this.f;
    }

    public final void restore$kotlinx_coroutines_core() {
        this.usePrivateScheduler$kotlinx_coroutines_core();
    }

    public final void shutdown$kotlinx_coroutines_core(long v) {
        __monitor_enter(this);
        try {
            this.f.shutdown(v);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void usePrivateScheduler$kotlinx_coroutines_core() {
        __monitor_enter(this);
        try {
            this.f.shutdown(1000L);
            this.f = new d(this.b, this.c, this.d, this.e);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

