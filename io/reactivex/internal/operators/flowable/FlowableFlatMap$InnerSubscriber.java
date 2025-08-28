package io.reactivex.internal.operators.flowable;

import C7.l;
import io.reactivex.disposables.b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;

final class FlowableFlatMap.InnerSubscriber extends AtomicReference implements b, o {
    final int bufferSize;
    volatile boolean done;
    int fusionMode;
    final long id;
    final int limit;
    final FlowableFlatMap.MergeSubscriber parent;
    long produced;
    volatile C7.o queue;
    private static final long serialVersionUID = 0xC01393A8D0182FD9L;

    public FlowableFlatMap.InnerSubscriber(FlowableFlatMap.MergeSubscriber flowableFlatMap$MergeSubscriber0, long v) {
        super();
        this.id = v;
        this.parent = flowableFlatMap$MergeSubscriber0;
        this.bufferSize = flowableFlatMap$MergeSubscriber0.bufferSize;
        this.limit = flowableFlatMap$MergeSubscriber0.bufferSize >> 2;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        SubscriptionHelper.cancel(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == SubscriptionHelper.CANCELLED;
    }

    @Override  // v7.o
    public void onComplete() {
        this.done = true;
        this.parent.drain();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.lazySet(SubscriptionHelper.CANCELLED);
        this.parent.innerError(this, throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.fusionMode != 2) {
            this.parent.tryEmit(object0, this);
            return;
        }
        this.parent.drain();
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.setOnce(this, d0)) {
            if(d0 instanceof l) {
                int v = ((l)d0).requestFusion(7);
                if(v == 1) {
                    this.fusionMode = 1;
                    this.queue = (l)d0;
                    this.done = true;
                    this.parent.drain();
                    return;
                }
                if(v == 2) {
                    this.fusionMode = 2;
                    this.queue = (l)d0;
                }
            }
            d0.request(((long)this.bufferSize));
        }
    }

    public void requestMore(long v) {
        if(this.fusionMode != 1) {
            long v1 = this.produced + v;
            if(v1 >= ((long)this.limit)) {
                this.produced = 0L;
                ((d)this.get()).request(v1);
                return;
            }
            this.produced = v1;
        }
    }
}

