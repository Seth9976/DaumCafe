package io.reactivex.internal.operators.parallel;

import A7.c;
import F7.a;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

final class ParallelReduceFull.ParallelReduceFullMainSubscriber extends DeferredScalarSubscription {
    final AtomicReference current;
    final AtomicReference error;
    final c reducer;
    final AtomicInteger remaining;
    private static final long serialVersionUID = -5370107872170712765L;
    final ParallelReduceFull.ParallelReduceFullInnerSubscriber[] subscribers;

    public ParallelReduceFull.ParallelReduceFullMainSubscriber(oe.c c0, int v, c c1) {
        super(c0);
        this.current = new AtomicReference();
        this.remaining = new AtomicInteger();
        this.error = new AtomicReference();
        ParallelReduceFull.ParallelReduceFullInnerSubscriber[] arr_parallelReduceFull$ParallelReduceFullInnerSubscriber = new ParallelReduceFull.ParallelReduceFullInnerSubscriber[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_parallelReduceFull$ParallelReduceFullInnerSubscriber[v1] = new ParallelReduceFull.ParallelReduceFullInnerSubscriber(this, c1);
        }
        this.subscribers = arr_parallelReduceFull$ParallelReduceFullInnerSubscriber;
        this.reducer = c1;
        this.remaining.lazySet(v);
    }

    public ParallelReduceFull.SlotPair addValue(Object object0) {
        ParallelReduceFull.SlotPair parallelReduceFull$SlotPair0;
        while(true) {
            while(true) {
                parallelReduceFull$SlotPair0 = (ParallelReduceFull.SlotPair)this.current.get();
                if(parallelReduceFull$SlotPair0 != null) {
                    break;
                }
                ParallelReduceFull.SlotPair parallelReduceFull$SlotPair1 = new ParallelReduceFull.SlotPair();
                AtomicReference atomicReference0 = this.current;
            label_4:
                if(atomicReference0.compareAndSet(null, parallelReduceFull$SlotPair1)) {
                    parallelReduceFull$SlotPair0 = parallelReduceFull$SlotPair1;
                    break;
                }
                if(atomicReference0.get() != null) {
                    continue;
                }
                if(false) {
                    break;
                }
                goto label_4;
            }
            int v = parallelReduceFull$SlotPair0.tryAcquireSlot();
            if(v >= 0) {
                break;
            }
            AtomicReference atomicReference1 = this.current;
            while(!atomicReference1.compareAndSet(parallelReduceFull$SlotPair0, null) && atomicReference1.get() == parallelReduceFull$SlotPair0) {
            }
        }
        if(v == 0) {
            parallelReduceFull$SlotPair0.first = object0;
        }
        else {
            parallelReduceFull$SlotPair0.second = object0;
        }
        if(parallelReduceFull$SlotPair0.releaseSlot()) {
            AtomicReference atomicReference2 = this.current;
            while(!atomicReference2.compareAndSet(parallelReduceFull$SlotPair0, null) && atomicReference2.get() == parallelReduceFull$SlotPair0) {
            }
            return parallelReduceFull$SlotPair0;
        }
        return null;
    }

    @Override  // io.reactivex.internal.subscriptions.DeferredScalarSubscription
    public void cancel() {
        ParallelReduceFull.ParallelReduceFullInnerSubscriber[] arr_parallelReduceFull$ParallelReduceFullInnerSubscriber = this.subscribers;
        for(int v = 0; v < arr_parallelReduceFull$ParallelReduceFullInnerSubscriber.length; ++v) {
            arr_parallelReduceFull$ParallelReduceFullInnerSubscriber[v].cancel();
        }
    }

    public void innerComplete(Object object0) {
        if(object0 != null) {
            ParallelReduceFull.SlotPair parallelReduceFull$SlotPair0;
            while((parallelReduceFull$SlotPair0 = this.addValue(object0)) != null) {
                try {
                    object0 = N.requireNonNull(this.reducer.apply(parallelReduceFull$SlotPair0.first, parallelReduceFull$SlotPair0.second), "The reducer returned a null value");
                }
                catch(Throwable throwable0) {
                    io.reactivex.exceptions.c.throwIfFatal(throwable0);
                    this.innerError(throwable0);
                    return;
                }
            }
        }
        if(this.remaining.decrementAndGet() == 0) {
            ParallelReduceFull.SlotPair parallelReduceFull$SlotPair1 = (ParallelReduceFull.SlotPair)this.current.get();
            this.current.lazySet(null);
            if(parallelReduceFull$SlotPair1 != null) {
                this.complete(parallelReduceFull$SlotPair1.first);
                return;
            }
            this.downstream.onComplete();
        }
    }

    public void innerError(Throwable throwable0) {
        AtomicReference atomicReference0 = this.error;
        do {
            if(atomicReference0.compareAndSet(null, throwable0)) {
                this.cancel();
                this.downstream.onError(throwable0);
                return;
            }
        }
        while(atomicReference0.get() == null);
        if(throwable0 != this.error.get()) {
            a.onError(throwable0);
        }
    }
}

