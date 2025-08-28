package okio;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class c {
    public c(s s0) {
        super();
    }

    public static final boolean access$cancelScheduledTimeout(c c0, g g0) {
        c0.getClass();
        ReentrantLock reentrantLock0 = g.Companion.getLock();
        reentrantLock0.lock();
        if(!g0.d) {
            reentrantLock0.unlock();
            return false;
        }
        try {
            g0.d = false;
            g g1 = g.k;
            while(true) {
                if(g1 == null) {
                    goto label_20;
                }
                if(g1.e == g0) {
                    g1.e = g0.e;
                    g0.e = null;
                    break;
                }
                g1 = g1.e;
            }
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
        return false;
    label_20:
        reentrantLock0.unlock();
        return true;
    }

    public static final void access$scheduleTimeout(c c0, g g0, long v, boolean z) {
        c0.getClass();
        ReentrantLock reentrantLock0 = g.Companion.getLock();
        reentrantLock0.lock();
        try {
            if(g0.d) {
                throw new IllegalStateException("Unbalanced enter/exit");
            }
            g0.d = true;
            if(g.k == null) {
                g.k = new g();
                new d().start();
            }
            long v1 = System.nanoTime();
            int v2 = Long.compare(v, 0L);
            if(v2 != 0 && z) {
                g0.f = Math.min(v, g0.deadlineNanoTime() - v1) + v1;
            }
            else if(v2 == 0) {
                if(!z) {
                    throw new AssertionError();
                }
                g0.f = g0.deadlineNanoTime();
            }
            else {
                g0.f = v + v1;
            }
            long v3 = g.access$remainingNanos(g0, v1);
            g g1 = g.k;
            A.checkNotNull(g1);
            while(g1.e != null) {
                g g2 = g1.e;
                A.checkNotNull(g2);
                if(v3 < g.access$remainingNanos(g2, v1)) {
                    break;
                }
                g1 = g1.e;
                A.checkNotNull(g1);
            }
            g0.e = g1.e;
            g1.e = g0;
            if(g1 == g.k) {
                g.Companion.getCondition().signal();
            }
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
    }

    public final g awaitTimeout$okio() {
        g g0 = g.k;
        A.checkNotNull(g0);
        g g1 = g0.e;
        if(g1 == null) {
            this.getCondition().await(g.i, TimeUnit.MILLISECONDS);
            g g2 = g.k;
            A.checkNotNull(g2);
            return g2.e != null || 0L < g.j ? null : g.k;
        }
        long v = g.access$remainingNanos(g1, System.nanoTime());
        if(v > 0L) {
            this.getCondition().await(v, TimeUnit.NANOSECONDS);
            return null;
        }
        g g3 = g.k;
        A.checkNotNull(g3);
        g3.e = g1.e;
        g1.e = null;
        return g1;
    }

    public final Condition getCondition() {
        return g.h;
    }

    public final ReentrantLock getLock() {
        return g.g;
    }
}

