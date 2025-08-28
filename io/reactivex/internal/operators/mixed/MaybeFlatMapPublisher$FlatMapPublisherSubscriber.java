package io.reactivex.internal.operators.mixed;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.o;
import v7.t;

final class MaybeFlatMapPublisher.FlatMapPublisherSubscriber extends AtomicReference implements d, o, t {
    final c downstream;
    final A7.o mapper;
    final AtomicLong requested;
    private static final long serialVersionUID = 0x83D160F5B9057B50L;
    b upstream;

    public MaybeFlatMapPublisher.FlatMapPublisherSubscriber(c c0, A7.o o0) {
        super();
        this.downstream = c0;
        this.mapper = o0;
        this.requested = new AtomicLong();
    }

    @Override  // oe.d
    public void cancel() {
        this.upstream.dispose();
        SubscriptionHelper.cancel(this);
    }

    @Override  // v7.o, v7.t
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override  // v7.o, v7.t
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        this.downstream.onNext(object0);
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        SubscriptionHelper.deferredSetOnce(this, this.requested, d0);
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        oe.b b0;
        try {
            b0 = (oe.b)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null Publisher");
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
        SubscriptionHelper.deferredRequest(this, this.requested, v);
    }
}

