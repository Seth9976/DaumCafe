package io.reactivex.internal.subscriptions;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;

public final class AsyncSubscription extends AtomicLong implements b, d {
    final AtomicReference actual;
    final AtomicReference resource;
    private static final long serialVersionUID = 7028635084060361255L;

    public AsyncSubscription() {
        super();
        this.resource = new AtomicReference();
        this.actual = new AtomicReference();
    }

    public AsyncSubscription(b b0) {
        this();
        this.resource.lazySet(b0);
    }

    @Override  // oe.d
    public void cancel() {
        this.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        SubscriptionHelper.cancel(this.actual);
        DisposableHelper.dispose(this.resource);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.actual.get() == SubscriptionHelper.CANCELLED;
    }

    public boolean replaceResource(b b0) {
        return DisposableHelper.replace(this.resource, b0);
    }

    @Override  // oe.d
    public void request(long v) {
        SubscriptionHelper.deferredRequest(this.actual, this, v);
    }

    public boolean setResource(b b0) {
        return DisposableHelper.set(this.resource, b0);
    }

    public void setSubscription(d d0) {
        SubscriptionHelper.deferredSetOnce(this.actual, this, d0);
    }
}

