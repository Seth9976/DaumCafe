package io.reactivex.internal.operators.flowable;

import C7.l;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.c;
import oe.d;
import v7.o;

public final class n1 implements l, o {
    public final c b;
    public d c;

    public n1(c c0) {
        super();
        this.b = c0;
    }

    @Override  // C7.l
    public void cancel() {
        this.c.cancel();
    }

    @Override  // C7.l
    public void clear() {
    }

    @Override  // C7.l
    public boolean isEmpty() {
        return true;
    }

    @Override  // C7.l
    public boolean offer(Object object0) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override  // C7.l
    public boolean offer(Object object0, Object object1) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override  // v7.o
    public void onComplete() {
        this.b.onComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.b.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.c, d0)) {
            this.c = d0;
            this.b.onSubscribe(this);
            d0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }

    @Override  // C7.l
    public Object poll() {
        return null;
    }

    @Override  // C7.l
    public void request(long v) {
    }

    @Override  // C7.l
    public int requestFusion(int v) {
        return v & 2;
    }
}

