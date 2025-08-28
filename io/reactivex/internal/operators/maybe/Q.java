package io.reactivex.internal.operators.maybe;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.d;
import v7.o;
import v7.t;
import v7.w;

public final class q implements b, o {
    public final MaybeDelaySubscriptionOtherPublisher.DelayMaybeObserver b;
    public w c;
    public d d;

    public q(t t0, w w0) {
        super();
        this.b = new MaybeDelaySubscriptionOtherPublisher.DelayMaybeObserver(t0);
        this.c = w0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.d.cancel();
        this.d = SubscriptionHelper.CANCELLED;
        DisposableHelper.dispose(this.b);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.b.get()));
    }

    @Override  // v7.o
    public void onComplete() {
        SubscriptionHelper subscriptionHelper0 = SubscriptionHelper.CANCELLED;
        if(this.d != subscriptionHelper0) {
            this.d = subscriptionHelper0;
            w w0 = this.c;
            this.c = null;
            ((v7.q)w0).subscribe(this.b);
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        SubscriptionHelper subscriptionHelper0 = SubscriptionHelper.CANCELLED;
        if(this.d != subscriptionHelper0) {
            this.d = subscriptionHelper0;
            this.b.downstream.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        d d0 = this.d;
        SubscriptionHelper subscriptionHelper0 = SubscriptionHelper.CANCELLED;
        if(d0 != subscriptionHelper0) {
            d0.cancel();
            this.d = subscriptionHelper0;
            w w0 = this.c;
            this.c = null;
            ((v7.q)w0).subscribe(this.b);
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.d, d0)) {
            this.d = d0;
            this.b.downstream.onSubscribe(this);
            d0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }
}

