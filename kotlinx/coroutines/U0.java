package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.L;
import kotlin.collections.v;
import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.internal.B;
import kotlinx.coroutines.internal.N;
import kotlinx.coroutines.internal.X;

public abstract class u0 extends v0 implements e0 {
    private volatile Object _delayed$volatile;
    private volatile int _isCompleted$volatile;
    private volatile Object _queue$volatile;
    public static final AtomicReferenceFieldUpdater e;
    public static final AtomicReferenceFieldUpdater f;
    public static final AtomicIntegerFieldUpdater g;

    static {
        u0.e = AtomicReferenceFieldUpdater.newUpdater(u0.class, Object.class, "_queue$volatile");
        u0.f = AtomicReferenceFieldUpdater.newUpdater(u0.class, Object.class, "_delayed$volatile");
        u0.g = AtomicIntegerFieldUpdater.newUpdater(u0.class, "_isCompleted$volatile");
    }

    public u0() {
        super();
        this._isCompleted$volatile = 0;
    }

    public static final boolean access$isCompleted(u0 u00) {
        u00.getClass();
        return u0.g.get(u00) != 0;
    }

    public final boolean c(Runnable runnable0) {
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = u0.e;
            Object object0 = atomicReferenceFieldUpdater0.get(this);
            if(u0.g.get(this) != 0) {
                return false;
            }
            if(object0 == null) {
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, null, runnable0)) {
                        return true;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == null);
            }
            else {
                if(object0 instanceof B) {
                    A.checkNotNull(object0, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                    int v = ((B)object0).addLast(runnable0);
                    switch(v) {
                        case 0: {
                            return true;
                        label_15:
                            if(v != 2) {
                                continue;
                            }
                            return false;
                        }
                        case 1: {
                            B b0 = ((B)object0).next();
                            while(!atomicReferenceFieldUpdater0.compareAndSet(this, object0, b0) && atomicReferenceFieldUpdater0.get(this) == object0) {
                            }
                            continue;
                        }
                        default: {
                            goto label_15;
                        }
                    }
                }
                if(object0 == x0.access$getCLOSED_EMPTY$p()) {
                    return false;
                }
                B b1 = new B(8, true);
                A.checkNotNull(object0, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                b1.addLast(((Runnable)object0));
                b1.addLast(runnable0);
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, b1)) {
                        return true;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == object0);
            }
        }
    }

    public final boolean d() {
        if(!this.isUnconfinedQueueEmpty()) {
            return false;
        }
        t0 t00 = (t0)u0.f.get(this);
        if(t00 != null && !t00.isEmpty()) {
            return false;
        }
        Object object0 = u0.e.get(this);
        if(object0 == null) {
            return true;
        }
        return object0 instanceof B ? ((B)object0).isEmpty() : object0 == x0.access$getCLOSED_EMPTY$p();
    }

    @Override  // kotlinx.coroutines.e0
    @f
    public Object delay(long v, d d0) {
        return d0.delay(this, v, d0);
    }

    @Override  // kotlinx.coroutines.L
    public final void dispatch(m m0, Runnable runnable0) {
        this.enqueue(runnable0);
    }

    public void enqueue(Runnable runnable0) {
        L l0;
        if(this.c(runnable0)) {
            Thread thread0 = this.a();
            if(Thread.currentThread() != thread0) {
                b b0 = c.access$getTimeSource$p();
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
        else {
            Z.INSTANCE.enqueue(runnable0);
        }
    }

    @Override  // kotlinx.coroutines.e0
    public l0 invokeOnTimeout(long v, Runnable runnable0, m m0) {
        return d0.invokeOnTimeout(this, v, runnable0, m0);
    }

    @Override  // kotlinx.coroutines.p0
    public long processNextEvent() {
        long v2;
        X x1;
        if(this.processUnconfinedEvent()) {
            return 0L;
        }
        t0 t00 = (t0)u0.f.get(this);
        Runnable runnable0 = null;
        if(t00 != null && !t00.isEmpty()) {
            b b0 = c.access$getTimeSource$p();
            long v = b0 == null ? System.nanoTime() : b0.nanoTime();
            while(true) {
                __monitor_enter(t00);
                try {
                    X x0 = t00.firstImpl();
                    if(x0 == null) {
                        goto label_20;
                    }
                    else {
                        x1 = (((s0)x0).timeToExecute(v) ? this.c(((s0)x0)) : false) ? t00.removeAtImpl(0) : null;
                        goto label_18;
                    }
                    goto label_22;
                }
                catch(Throwable throwable0) {
                }
                __monitor_exit(t00);
                throw throwable0;
            label_18:
                __monitor_exit(t00);
                goto label_22;
            label_20:
                __monitor_exit(t00);
                x1 = null;
            label_22:
                if(((s0)x1) == null) {
                    break;
                }
            }
        }
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = u0.e;
            Object object0 = atomicReferenceFieldUpdater0.get(this);
            if(object0 == null) {
                break;
            }
            if(!(object0 instanceof B)) {
                if(object0 != x0.access$getCLOSED_EMPTY$p()) {
                label_37:
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, null)) {
                        A.checkNotNull(object0, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                        runnable0 = (Runnable)object0;
                    }
                    else {
                        if(atomicReferenceFieldUpdater0.get(this) != object0) {
                            continue;
                        }
                        if(false) {
                            break;
                        }
                        goto label_37;
                    }
                }
                break;
            }
            A.checkNotNull(object0, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
            Object object1 = ((B)object0).removeFirstOrNull();
            if(object1 != B.REMOVE_FROZEN) {
                runnable0 = (Runnable)object1;
                break;
            }
            B b1 = ((B)object0).next();
            while(!atomicReferenceFieldUpdater0.compareAndSet(this, object0, b1) && atomicReferenceFieldUpdater0.get(this) == object0) {
            }
        }
        if(runnable0 != null) {
            runnable0.run();
            return 0L;
        }
        v v1 = this.d;
        if(v1 == null) {
            v2 = 0x7FFFFFFFFFFFFFFFL;
        }
        else if(!v1.isEmpty()) {
            v2 = 0L;
        }
        else {
            v2 = 0x7FFFFFFFFFFFFFFFL;
        }
        if(v2 != 0L) {
            Object object2 = u0.e.get(this);
            if(object2 != null) {
                if(!(object2 instanceof B)) {
                    return object2 == x0.access$getCLOSED_EMPTY$p() ? 0x7FFFFFFFFFFFFFFFL : 0L;
                }
                else if(!((B)object2).isEmpty()) {
                    return 0L;
                }
            }
            t0 t01 = (t0)u0.f.get(this);
            if(t01 != null) {
                s0 s00 = (s0)t01.peek();
                if(s00 != null) {
                    b b2 = c.access$getTimeSource$p();
                    return b2 == null ? Z7.B.coerceAtLeast(s00.nanoTime - System.nanoTime(), 0L) : Z7.B.coerceAtLeast(s00.nanoTime - b2.nanoTime(), 0L);
                }
            }
            return 0x7FFFFFFFFFFFFFFFL;
        }
        return 0L;
    }

    public final void schedule(long v, s0 s00) {
        int v1;
        boolean z = u0.g.get(this) != 0;
        L l0 = null;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = u0.f;
        if(z) {
            v1 = 1;
        }
        else {
            t0 t00 = (t0)atomicReferenceFieldUpdater0.get(this);
            if(t00 == null) {
                t0 t01 = new t0(v);
                while(!atomicReferenceFieldUpdater0.compareAndSet(this, null, t01) && atomicReferenceFieldUpdater0.get(this) == null) {
                }
                Object object0 = atomicReferenceFieldUpdater0.get(this);
                A.checkNotNull(object0);
                t00 = (t0)object0;
            }
            v1 = s00.scheduleTask(v, t00, this);
        }
        switch(v1) {
            case 0: {
                t0 t02 = (t0)atomicReferenceFieldUpdater0.get(this);
                if((t02 == null ? null : ((s0)t02.peek())) == s00) {
                    Thread thread0 = this.a();
                    if(Thread.currentThread() != thread0) {
                        b b0 = c.access$getTimeSource$p();
                        if(b0 != null) {
                            b0.unpark(thread0);
                            l0 = L.INSTANCE;
                        }
                        if(l0 == null) {
                            LockSupport.unpark(thread0);
                        }
                    }
                }
                break;
            }
            case 1: {
                this.b(v, s00);
                return;
            label_19:
                if(v1 != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                break;
            }
            default: {
                goto label_19;
            }
        }
    }

    @Override  // kotlinx.coroutines.e0
    public void scheduleResumeAfterDelay(long v, r r0) {
        long v1 = x0.delayToNanos(v);
        if(v1 < 0x3FFFFFFFFFFFFFFFL) {
            b b0 = c.access$getTimeSource$p();
            long v2 = b0 == null ? System.nanoTime() : b0.nanoTime();
            q0 q00 = new q0(this, v1 + v2, r0);
            this.schedule(v2, q00);
            u.disposeOnCancellation(r0, q00);
        }
    }

    @Override  // kotlinx.coroutines.p0
    public void shutdown() {
        s1.INSTANCE.resetEventLoop$kotlinx_coroutines_core();
        u0.g.set(this, 1);
    alab1:
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = u0.e;
            Object object0 = atomicReferenceFieldUpdater0.get(this);
            if(object0 == null) {
                N n0 = x0.access$getCLOSED_EMPTY$p();
                while(true) {
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, null, n0)) {
                        break alab1;
                    }
                    if(atomicReferenceFieldUpdater0.get(this) == null) {
                        continue;
                    }
                    continue alab1;
                }
            }
            if(object0 instanceof B) {
                ((B)object0).close();
            }
            else if(object0 != x0.access$getCLOSED_EMPTY$p()) {
                B b0 = new B(8, true);
                A.checkNotNull(object0, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                b0.addLast(((Runnable)object0));
            label_16:
                if(!atomicReferenceFieldUpdater0.compareAndSet(this, object0, b0)) {
                    if(atomicReferenceFieldUpdater0.get(this) != object0) {
                        continue;
                    }
                    if(false) {
                        break;
                    }
                    goto label_16;
                }
            }
            break;
        }
        while(this.processNextEvent() <= 0L) {
        }
        b b1 = c.access$getTimeSource$p();
        long v = b1 == null ? System.nanoTime() : b1.nanoTime();
        t0 t00;
        while((t00 = (t0)u0.f.get(this)) != null) {
            s0 s00 = (s0)t00.removeFirstOrNull();
            if(s00 == null) {
                break;
            }
            this.b(v, s00);
        }
    }
}

