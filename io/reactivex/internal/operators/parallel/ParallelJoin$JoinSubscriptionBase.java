package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;

abstract class ParallelJoin.JoinSubscriptionBase extends AtomicInteger implements d {
    volatile boolean cancelled;
    final AtomicInteger done;
    final c downstream;
    final AtomicThrowable errors;
    final AtomicLong requested;
    private static final long serialVersionUID = 3100232009247827843L;
    final ParallelJoin.JoinInnerSubscriber[] subscribers;

    public ParallelJoin.JoinSubscriptionBase(c c0, int v, int v1) {
        super();
        this.errors = new AtomicThrowable();
        this.requested = new AtomicLong();
        this.done = new AtomicInteger();
        this.downstream = c0;
        ParallelJoin.JoinInnerSubscriber[] arr_parallelJoin$JoinInnerSubscriber = new ParallelJoin.JoinInnerSubscriber[v];
        for(int v2 = 0; v2 < v; ++v2) {
            arr_parallelJoin$JoinInnerSubscriber[v2] = new ParallelJoin.JoinInnerSubscriber(this, v1);
        }
        this.subscribers = arr_parallelJoin$JoinInnerSubscriber;
        this.done.lazySet(v);
    }

    @Override  // oe.d
    public void cancel() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.cancelAll();
            if(this.getAndIncrement() == 0) {
                this.cleanup();
            }
        }
    }

    public void cancelAll() {
        ParallelJoin.JoinInnerSubscriber[] arr_parallelJoin$JoinInnerSubscriber = this.subscribers;
        for(int v = 0; v < arr_parallelJoin$JoinInnerSubscriber.length; ++v) {
            arr_parallelJoin$JoinInnerSubscriber[v].cancel();
        }
    }

    public void cleanup() {
        ParallelJoin.JoinInnerSubscriber[] arr_parallelJoin$JoinInnerSubscriber = this.subscribers;
        for(int v = 0; v < arr_parallelJoin$JoinInnerSubscriber.length; ++v) {
            arr_parallelJoin$JoinInnerSubscriber[v].queue = null;
        }
    }

    public abstract void drain();

    public abstract void onComplete();

    public abstract void onError(Throwable arg1);

    public abstract void onNext(ParallelJoin.JoinInnerSubscriber arg1, Object arg2);

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this.requested, v);
            this.drain();
        }
    }
}

