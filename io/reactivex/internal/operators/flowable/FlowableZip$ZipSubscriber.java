package io.reactivex.internal.operators.flowable;

import C7.l;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;

final class FlowableZip.ZipSubscriber extends AtomicReference implements d, o {
    volatile boolean done;
    final int limit;
    final FlowableZip.ZipCoordinator parent;
    final int prefetch;
    long produced;
    C7.o queue;
    private static final long serialVersionUID = -4627193790118206028L;
    int sourceMode;

    public FlowableZip.ZipSubscriber(FlowableZip.ZipCoordinator flowableZip$ZipCoordinator0, int v) {
        super();
        this.parent = flowableZip$ZipCoordinator0;
        this.prefetch = v;
        this.limit = v - (v >> 2);
    }

    @Override  // oe.d
    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    @Override  // v7.o
    public void onComplete() {
        this.done = true;
        this.parent.drain();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.parent.error(this, throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.sourceMode != 2) {
            this.queue.offer(object0);
        }
        this.parent.drain();
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.setOnce(this, d0)) {
            if(d0 instanceof l) {
                int v = ((l)d0).requestFusion(7);
                if(v == 1) {
                    this.sourceMode = 1;
                    this.queue = (l)d0;
                    this.done = true;
                    this.parent.drain();
                    return;
                }
                if(v == 2) {
                    this.sourceMode = 2;
                    this.queue = (l)d0;
                    d0.request(((long)this.prefetch));
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.prefetch);
            d0.request(((long)this.prefetch));
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(this.sourceMode != 1) {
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

