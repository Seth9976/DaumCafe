package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.NoSuchElementException;
import oe.d;
import v7.Q;
import v7.o;

public final class e3 implements b, o {
    public final Q b;
    public final Object c;
    public d d;
    public boolean e;
    public Object f;

    public e3(Q q0, Object object0) {
        super();
        this.b = q0;
        this.c = object0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.d.cancel();
        this.d = SubscriptionHelper.CANCELLED;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.d == SubscriptionHelper.CANCELLED;
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.e) {
            return;
        }
        this.e = true;
        this.d = SubscriptionHelper.CANCELLED;
        Object object0 = this.f;
        this.f = null;
        if(object0 == null) {
            object0 = this.c;
        }
        Q q0 = this.b;
        if(object0 != null) {
            q0.onSuccess(object0);
            return;
        }
        q0.onError(new NoSuchElementException());
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.e) {
            a.onError(throwable0);
            return;
        }
        this.e = true;
        this.d = SubscriptionHelper.CANCELLED;
        this.b.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.e) {
            return;
        }
        if(this.f != null) {
            this.e = true;
            this.d.cancel();
            this.d = SubscriptionHelper.CANCELLED;
            IllegalArgumentException illegalArgumentException0 = new IllegalArgumentException("Sequence contains more than one element!");
            this.b.onError(illegalArgumentException0);
            return;
        }
        this.f = object0;
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.d, d0)) {
            this.d = d0;
            this.b.onSubscribe(this);
            d0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }
}

