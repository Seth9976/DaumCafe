package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.c;
import java.util.concurrent.atomic.AtomicLongArray;
import oe.d;

public final class r implements d {
    public final int b;
    public final int c;
    public final ParallelFromPublisher.ParallelDispatcher d;

    public r(ParallelFromPublisher.ParallelDispatcher parallelFromPublisher$ParallelDispatcher0, int v, int v1) {
        super();
        this.d = parallelFromPublisher$ParallelDispatcher0;
        this.b = v;
        this.c = v1;
    }

    @Override  // oe.d
    public void cancel() {
        ParallelFromPublisher.ParallelDispatcher parallelFromPublisher$ParallelDispatcher0 = this.d;
        int v = this.c;
        if(parallelFromPublisher$ParallelDispatcher0.requests.compareAndSet(this.b + v, 0L, 1L)) {
            parallelFromPublisher$ParallelDispatcher0.cancel(v + v);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            ParallelFromPublisher.ParallelDispatcher parallelFromPublisher$ParallelDispatcher0 = this.d;
            AtomicLongArray atomicLongArray0 = parallelFromPublisher$ParallelDispatcher0.requests;
            do {
                long v1 = atomicLongArray0.get(this.b);
                if(v1 == 0x7FFFFFFFFFFFFFFFL) {
                    return;
                }
            }
            while(!atomicLongArray0.compareAndSet(this.b, v1, c.addCap(v1, v)));
            if(parallelFromPublisher$ParallelDispatcher0.subscriberCount.get() == this.c) {
                parallelFromPublisher$ParallelDispatcher0.drain();
            }
        }
    }
}

