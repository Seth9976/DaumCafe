package io.reactivex.internal.subscribers;

import B.e;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.i;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.o;

public class StrictSubscriber extends AtomicInteger implements d, o {
    volatile boolean done;
    final c downstream;
    final AtomicThrowable error;
    final AtomicBoolean once;
    final AtomicLong requested;
    private static final long serialVersionUID = 0xBB5FBAB27DF42E38L;
    final AtomicReference upstream;

    public StrictSubscriber(c c0) {
        super();
        this.downstream = c0;
        this.error = new AtomicThrowable();
        this.requested = new AtomicLong();
        this.upstream = new AtomicReference();
        this.once = new AtomicBoolean();
    }

    @Override  // oe.d
    public void cancel() {
        if(!this.done) {
            SubscriptionHelper.cancel(this.upstream);
        }
    }

    @Override  // v7.o
    public void onComplete() {
        this.done = true;
        i.onComplete(this.downstream, this, this.error);
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.done = true;
        i.onError(this.downstream, throwable0, this, this.error);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        i.onNext(this.downstream, object0, this, this.error);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(this.once.compareAndSet(false, true)) {
            this.downstream.onSubscribe(this);
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, d0);
            return;
        }
        d0.cancel();
        this.cancel();
        this.onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
    }

    @Override  // oe.d
    public void request(long v) {
        if(v <= 0L) {
            this.cancel();
            this.onError(new IllegalArgumentException(e.m(v, "§3.9 violated: positive request amount required but it was ")));
            return;
        }
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, v);
    }
}

