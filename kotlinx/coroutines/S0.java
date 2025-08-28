package kotlinx.coroutines;

import kotlinx.coroutines.internal.W;
import kotlinx.coroutines.internal.X;

public abstract class s0 implements Comparable, Runnable, X, l0 {
    private volatile Object _heap;
    public int b;
    public long nanoTime;

    public s0(long v) {
        super();
        this.nanoTime = v;
        this.b = -1;
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((s0)object0));
    }

    public int compareTo(s0 s00) {
        int v = Long.compare(this.nanoTime - s00.nanoTime, 0L);
        if(v > 0) {
            return 1;
        }
        return v >= 0 ? 0 : -1;
    }

    @Override  // kotlinx.coroutines.l0
    public final void dispose() {
        __monitor_enter(this);
        try {
            Object object0 = this._heap;
            if(object0 != x0.access$getDISPOSED_TASK$p()) {
                t0 t00 = object0 instanceof t0 ? ((t0)object0) : null;
                if(t00 != null) {
                    t00.remove(this);
                }
                this._heap = x0.access$getDISPOSED_TASK$p();
                goto label_11;
            }
            goto label_13;
        }
        catch(Throwable throwable0) {
        }
        __monitor_exit(this);
        throw throwable0;
    label_11:
        __monitor_exit(this);
        return;
    label_13:
        __monitor_exit(this);
    }

    // 去混淆评级： 低(20)
    @Override  // kotlinx.coroutines.internal.X
    public W getHeap() {
        return this._heap instanceof W ? ((W)this._heap) : null;
    }

    @Override  // kotlinx.coroutines.internal.X
    public int getIndex() {
        return this.b;
    }

    public final int scheduleTask(long v, t0 t00, u0 u00) {
        __monitor_enter(this);
        try {
            if(this._heap != x0.access$getDISPOSED_TASK$p()) {
                __monitor_enter(t00);
                goto label_3;
            }
            goto label_31;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        try {
        label_3:
            s0 s00 = (s0)t00.firstImpl();
            if(!u0.access$isCompleted(u00)) {
                if(s00 == null) {
                    t00.timeNow = v;
                }
                else {
                    long v1 = s00.nanoTime;
                    if(v1 - v < 0L) {
                        v = v1;
                    }
                    if(v - t00.timeNow > 0L) {
                        t00.timeNow = v;
                    }
                }
                long v2 = t00.timeNow;
                if(this.nanoTime - v2 < 0L) {
                    this.nanoTime = v2;
                }
                t00.addImpl(this);
                goto label_21;
            }
            goto label_24;
        }
        catch(Throwable throwable1) {
        }
        try {
            __monitor_exit(t00);
            throw throwable1;
        label_21:
            __monitor_exit(t00);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return 0;
        try {
        label_24:
            __monitor_exit(t00);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return 1;
    label_31:
        __monitor_exit(this);
        return 2;
    }

    @Override  // kotlinx.coroutines.internal.X
    public void setHeap(W w0) {
        if(this._heap == x0.access$getDISPOSED_TASK$p()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._heap = w0;
    }

    @Override  // kotlinx.coroutines.internal.X
    public void setIndex(int v) {
        this.b = v;
    }

    public final boolean timeToExecute(long v) {
        return v - this.nanoTime >= 0L;
    }

    @Override
    public String toString() {
        return "Delayed[nanos=" + this.nanoTime + ']';
    }
}

