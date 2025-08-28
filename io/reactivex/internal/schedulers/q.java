package io.reactivex.internal.schedulers;

import java.util.concurrent.ThreadFactory;
import v7.L;
import v7.M;

public final class q extends M {
    public final ThreadFactory d;
    public static final RxThreadFactory e;

    static {
        q.e = new RxThreadFactory("RxNewThreadScheduler", 5);
    }

    public q() {
        this(q.e);
    }

    public q(ThreadFactory threadFactory0) {
        super();
        this.d = threadFactory0;
    }

    @Override  // v7.M
    public L createWorker() {
        return new r(this.d);
    }
}

