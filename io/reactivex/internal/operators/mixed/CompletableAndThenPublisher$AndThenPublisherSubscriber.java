package io.reactivex.internal.operators.mixed;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.b;
import oe.c;
import oe.d;
import v7.o;

final class CompletableAndThenPublisher.AndThenPublisherSubscriber extends AtomicReference implements d, v7.d, o {
    final c downstream;
    b other;
    final AtomicLong requested;
    private static final long serialVersionUID = 0x83D160F5B9057B50L;
    io.reactivex.disposables.b upstream;

    public CompletableAndThenPublisher.AndThenPublisherSubscriber(c c0, b b0) {
        super();
        this.downstream = c0;
        this.other = b0;
        this.requested = new AtomicLong();
    }

    @Override  // oe.d
    public void cancel() {
        this.upstream.dispose();
        SubscriptionHelper.cancel(this);
    }

    @Override  // v7.o, v7.d
    public void onComplete() {
        b b0 = this.other;
        if(b0 == null) {
            this.downstream.onComplete();
            return;
        }
        this.other = null;
        b0.subscribe(this);
    }

    @Override  // v7.o, v7.d
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        this.downstream.onNext(object0);
    }

    @Override  // v7.d
    public void onSubscribe(io.reactivex.disposables.b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        SubscriptionHelper.deferredSetOnce(this, this.requested, d0);
    }

    @Override  // oe.d
    public void request(long v) {
        SubscriptionHelper.deferredRequest(this, this.requested, v);
    }
}

