package io.reactivex.internal.subscribers;

import C7.l;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;

public final class InnerQueuedSubscriber extends AtomicReference implements d, o {
    volatile boolean done;
    int fusionMode;
    final int limit;
    final g parent;
    final int prefetch;
    long produced;
    volatile C7.o queue;
    private static final long serialVersionUID = 22876611072430776L;

    public InnerQueuedSubscriber(g g0, int v) {
        super();
        this.parent = g0;
        this.prefetch = v;
        this.limit = v - (v >> 2);
    }

    @Override  // oe.d
    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    public boolean isDone() {
        return this.done;
    }

    @Override  // v7.o
    public void onComplete() {
        this.parent.innerComplete(this);
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.parent.innerError(this, throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.fusionMode == 0) {
            this.parent.innerNext(this, object0);
            return;
        }
        this.parent.drain();
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.setOnce(this, d0)) {
            if(d0 instanceof l) {
                int v = ((l)d0).requestFusion(3);
                if(v == 1) {
                    this.fusionMode = 1;
                    this.queue = (l)d0;
                    this.done = true;
                    this.parent.innerComplete(this);
                    return;
                }
                if(v == 2) {
                    this.fusionMode = 2;
                    this.queue = (l)d0;
                    io.reactivex.internal.util.o.request(d0, this.prefetch);
                    return;
                }
            }
            this.queue = io.reactivex.internal.util.o.createQueue(this.prefetch);
            io.reactivex.internal.util.o.request(d0, this.prefetch);
        }
    }

    public C7.o queue() {
        return this.queue;
    }

    @Override  // oe.d
    public void request(long v) {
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

    public void requestOne() {
        if(this.fusionMode != 1) {
            long v = this.produced + 1L;
            if(v == ((long)this.limit)) {
                this.produced = 0L;
                ((d)this.get()).request(v);
                return;
            }
            this.produced = v;
        }
    }

    public void setDone() {
        this.done = true;
    }
}

