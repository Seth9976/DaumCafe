package io.reactivex.internal.subscribers;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.o;

public final class SubscriberResourceWrapper extends AtomicReference implements b, d, o {
    final c downstream;
    private static final long serialVersionUID = -8612022020200669122L;
    final AtomicReference upstream;

    public SubscriberResourceWrapper(c c0) {
        super();
        this.upstream = new AtomicReference();
        this.downstream = c0;
    }

    @Override  // oe.d
    public void cancel() {
        this.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        SubscriptionHelper.cancel(this.upstream);
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.upstream.get() == SubscriptionHelper.CANCELLED;
    }

    @Override  // v7.o
    public void onComplete() {
        DisposableHelper.dispose(this);
        this.downstream.onComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        DisposableHelper.dispose(this);
        this.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        this.downstream.onNext(object0);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.setOnce(this.upstream, d0)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            ((d)this.upstream.get()).request(v);
        }
    }

    public void setResource(b b0) {
        DisposableHelper.set(this, b0);
    }
}

