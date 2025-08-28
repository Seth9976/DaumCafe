package io.reactivex.internal.operators.parallel;

import A7.c;
import F7.a;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;

final class ParallelReduceFull.ParallelReduceFullInnerSubscriber extends AtomicReference implements o {
    boolean done;
    final ParallelReduceFull.ParallelReduceFullMainSubscriber parent;
    final c reducer;
    private static final long serialVersionUID = 0x919C231384E0BE23L;
    Object value;

    public ParallelReduceFull.ParallelReduceFullInnerSubscriber(ParallelReduceFull.ParallelReduceFullMainSubscriber parallelReduceFull$ParallelReduceFullMainSubscriber0, c c0) {
        super();
        this.parent = parallelReduceFull$ParallelReduceFullMainSubscriber0;
        this.reducer = c0;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    @Override  // v7.o
    public void onComplete() {
        if(!this.done) {
            this.done = true;
            this.parent.innerComplete(this.value);
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.done) {
            a.onError(throwable0);
            return;
        }
        this.done = true;
        this.parent.innerError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(!this.done) {
            try {
                Object object1 = this.value;
                if(object1 == null) {
                    this.value = object0;
                    return;
                }
                this.value = N.requireNonNull(this.reducer.apply(object1, object0), "The reducer returned a null value");
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                ((d)this.get()).cancel();
                this.onError(throwable0);
            }
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        SubscriptionHelper.setOnce(this, d0, 0x7FFFFFFFFFFFFFFFL);
    }
}

