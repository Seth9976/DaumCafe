package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.Q;
import v7.o;

final class SingleFlatMapPublisher.SingleFlatMapPublisherObserver extends AtomicLong implements d, Q, o {
    b disposable;
    final c downstream;
    final A7.o mapper;
    final AtomicReference parent;
    private static final long serialVersionUID = 0x6BB011F98CF31A13L;

    public SingleFlatMapPublisher.SingleFlatMapPublisherObserver(c c0, A7.o o0) {
        super();
        this.downstream = c0;
        this.mapper = o0;
        this.parent = new AtomicReference();
    }

    @Override  // oe.d
    public void cancel() {
        this.disposable.dispose();
        SubscriptionHelper.cancel(this.parent);
    }

    @Override  // v7.o
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override  // v7.Q, v7.o
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        this.downstream.onNext(object0);
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        this.disposable = b0;
        this.downstream.onSubscribe(this);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        SubscriptionHelper.deferredSetOnce(this.parent, this, d0);
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        oe.b b0;
        try {
            b0 = (oe.b)N.requireNonNull(this.mapper.apply(object0), "the mapper returned a null Publisher");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.downstream.onError(throwable0);
            return;
        }
        b0.subscribe(this);
    }

    @Override  // oe.d
    public void request(long v) {
        SubscriptionHelper.deferredRequest(this.parent, this, v);
    }
}

