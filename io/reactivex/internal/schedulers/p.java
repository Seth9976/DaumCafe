package io.reactivex.internal.schedulers;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import v7.L;
import v7.M;

public final class p extends M {
    public static final long KEEP_ALIVE_TIME_DEFAULT = 60L;
    public final ThreadFactory d;
    public final AtomicReference e;
    public static final RxThreadFactory f;
    public static final RxThreadFactory g;
    public static final long h;
    public static final TimeUnit i;
    public static final o j;
    public static final boolean k;
    public static final m l;

    static {
        p.i = TimeUnit.SECONDS;
        p.h = 60L;
        o o0 = new o(new RxThreadFactory("RxCachedThreadSchedulerShutdown"));
        p.j = o0;
        o0.dispose();
        RxThreadFactory rxThreadFactory0 = new RxThreadFactory("RxCachedThreadScheduler", 5);
        p.f = rxThreadFactory0;
        p.g = new RxThreadFactory("RxCachedWorkerPoolEvictor", 5);
        p.k = false;
        m m0 = new m(0L, null, rxThreadFactory0);
        p.l = m0;
        m0.a();
    }

    public p() {
        this(p.f);
    }

    public p(ThreadFactory threadFactory0) {
        super();
        this.d = threadFactory0;
        this.e = new AtomicReference(p.l);
        this.start();
    }

    @Override  // v7.M
    public L createWorker() {
        return new n(((m)this.e.get()));
    }

    @Override  // v7.M
    public void shutdown() {
        while(true) {
            AtomicReference atomicReference0 = this.e;
            m m0 = (m)atomicReference0.get();
            m m1 = p.l;
            if(m0 == m1) {
                return;
            }
            do {
                if(atomicReference0.compareAndSet(m0, m1)) {
                    m0.a();
                    return;
                }
            }
            while(atomicReference0.get() == m0);
        }
    }

    public int size() {
        return ((m)this.e.get()).d.size();
    }

    @Override  // v7.M
    public void start() {
        m m0 = new m(p.h, p.i, this.d);
        AtomicReference atomicReference0 = this.e;
        while(true) {
            m m1 = p.l;
            if(atomicReference0.compareAndSet(m1, m0)) {
                break;
            }
            if(atomicReference0.get() != m1) {
                m0.a();
                return;
            }
        }
    }
}

