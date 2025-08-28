package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlin.L;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;

public final class h extends a {
    public final Thread e;
    public final p0 f;

    public h(m m0, Thread thread0, p0 p00) {
        super(m0, true, true);
        this.e = thread0;
        this.f = p00;
    }

    @Override  // kotlinx.coroutines.JobSupport
    public final void a(Object object0) {
        L l0;
        Thread thread0 = this.e;
        if(!A.areEqual(Thread.currentThread(), thread0)) {
            b b0 = c.a;
            if(b0 == null) {
                l0 = null;
            }
            else {
                b0.unpark(thread0);
                l0 = L.INSTANCE;
            }
            if(l0 == null) {
                LockSupport.unpark(thread0);
            }
        }
    }

    public final Object joinBlocking() {
        L l0;
        b b0 = c.a;
        if(b0 != null) {
            b0.registerTimeLoopThread();
        }
        p0 p00 = this.f;
        F f0 = null;
        if(p00 != null) {
            try {
                p0.incrementUseCount$default(p00, false, 1, null);
            }
            catch(Throwable throwable0) {
                goto label_30;
            }
        }
        try {
            while(true) {
                if(Thread.interrupted()) {
                    InterruptedException interruptedException0 = new InterruptedException();
                    this.cancelCoroutine(interruptedException0);
                    throw interruptedException0;
                }
                long v = p00 == null ? 0x7FFFFFFFFFFFFFFFL : p00.processNextEvent();
                if(this.isCompleted()) {
                    goto label_26;
                }
                b b1 = c.a;
                if(b1 == null) {
                    l0 = null;
                }
                else {
                    b1.parkNanos(this, v);
                    l0 = L.INSTANCE;
                }
                if(l0 == null) {
                    LockSupport.parkNanos(this, v);
                }
            }
        }
        catch(Throwable throwable1) {
        }
        try {
            if(p00 != null) {
                p0.decrementUseCount$default(p00, false, 1, null);
            }
            throw throwable1;
        label_26:
            if(p00 != null) {
                p0.decrementUseCount$default(p00, false, 1, null);
            }
        }
        catch(Throwable throwable0) {
        label_30:
            b b2 = c.a;
            if(b2 != null) {
                b2.unregisterTimeLoopThread();
            }
            throw throwable0;
        }
        b b3 = c.a;
        if(b3 != null) {
            b3.unregisterTimeLoopThread();
        }
        Object object0 = Z0.unboxState(this.getState$kotlinx_coroutines_core());
        if(object0 instanceof F) {
            f0 = (F)object0;
        }
        if(f0 != null) {
            throw f0.cause;
        }
        return object0;
    }
}

