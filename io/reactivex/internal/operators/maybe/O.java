package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import v7.t;

public final class o implements b, t {
    public final MaybeDelayOtherPublisher.OtherSubscriber b;
    public final oe.b c;
    public b d;

    public o(t t0, oe.b b0) {
        super();
        this.b = new MaybeDelayOtherPublisher.OtherSubscriber(t0);
        this.c = b0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.d.dispose();
        this.d = DisposableHelper.DISPOSED;
        SubscriptionHelper.cancel(this.b);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.b.get() == SubscriptionHelper.CANCELLED;
    }

    @Override  // v7.t
    public void onComplete() {
        this.d = DisposableHelper.DISPOSED;
        this.c.subscribe(this.b);
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        this.d = DisposableHelper.DISPOSED;
        this.b.error = throwable0;
        this.c.subscribe(this.b);
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.d, b0)) {
            this.d = b0;
            this.b.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        this.d = DisposableHelper.DISPOSED;
        this.b.value = object0;
        this.c.subscribe(this.b);
    }
}

