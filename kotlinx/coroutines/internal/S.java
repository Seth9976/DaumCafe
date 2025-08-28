package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlin.f;
import kotlinx.coroutines.L;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.l0;

public final class s extends L implements e0 {
    public final L b;
    public final int c;
    public final e0 d;
    public final y e;
    public final Object f;
    public static final AtomicIntegerFieldUpdater g;
    private volatile int runningWorkers$volatile;

    static {
        s.g = AtomicIntegerFieldUpdater.newUpdater(s.class, "runningWorkers$volatile");
    }

    public s(L l0, int v) {
        super();
        this.b = l0;
        this.c = v;
        e0 e00 = l0 instanceof e0 ? ((e0)l0) : null;
        if(e00 == null) {
            e00 = a0.getDefaultDelay();
        }
        this.d = e00;
        this.e = new y(false);
        this.f = new Object();
    }

    public final Runnable a() {
        Runnable runnable0;
        while((runnable0 = (Runnable)this.e.removeFirstOrNull()) == null) {
            Object object0 = this.f;
            __monitor_enter(object0);
            try {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = s.g;
                atomicIntegerFieldUpdater0.decrementAndGet(this);
                if(this.e.getSize() == 0) {
                    goto label_14;
                }
                atomicIntegerFieldUpdater0.incrementAndGet(this);
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            continue;
        label_14:
            __monitor_exit(object0);
            return null;
        }
        return runnable0;
    }

    public static final L access$getDispatcher$p(s s0) {
        return s0.b;
    }

    public static final Runnable access$obtainTaskOrDeallocateWorker(s s0) {
        return s0.a();
    }

    public final boolean b() {
        Object object0 = this.f;
        __monitor_enter(object0);
        try {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = s.g;
            if(atomicIntegerFieldUpdater0.get(this) < this.c) {
                atomicIntegerFieldUpdater0.incrementAndGet(this);
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_9:
        __monitor_exit(object0);
        return true;
    label_11:
        __monitor_exit(object0);
        return false;
    }

    @Override  // kotlinx.coroutines.e0
    @f
    public Object delay(long v, d d0) {
        return this.d.delay(v, d0);
    }

    @Override  // kotlinx.coroutines.L
    public void dispatch(m m0, Runnable runnable0) {
        this.e.addLast(runnable0);
        if(s.g.get(this) < this.c && this.b()) {
            Runnable runnable1 = this.a();
            if(runnable1 != null) {
                r r0 = new r(this, runnable1);
                this.b.dispatch(this, r0);
            }
        }
    }

    @Override  // kotlinx.coroutines.L
    public void dispatchYield(m m0, Runnable runnable0) {
        this.e.addLast(runnable0);
        if(s.g.get(this) < this.c && this.b()) {
            Runnable runnable1 = this.a();
            if(runnable1 != null) {
                r r0 = new r(this, runnable1);
                this.b.dispatchYield(this, r0);
            }
        }
    }

    @Override  // kotlinx.coroutines.e0
    public l0 invokeOnTimeout(long v, Runnable runnable0, m m0) {
        return this.d.invokeOnTimeout(v, runnable0, m0);
    }

    @Override  // kotlinx.coroutines.L
    public L limitedParallelism(int v) {
        t.checkParallelism(v);
        return v >= this.c ? this : super.limitedParallelism(v);
    }

    @Override  // kotlinx.coroutines.e0
    public void scheduleResumeAfterDelay(long v, kotlinx.coroutines.r r0) {
        this.d.scheduleResumeAfterDelay(v, r0);
    }
}

