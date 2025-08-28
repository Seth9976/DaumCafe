package io.reactivex.internal.operators.flowable;

import A7.q;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.c;
import oe.d;
import v7.o;

public final class l3 implements d, o {
    public final c b;
    public final q c;
    public d d;
    public boolean e;

    public l3(c c0, q q0) {
        super();
        this.b = c0;
        this.c = q0;
    }

    @Override  // oe.d
    public void cancel() {
        this.d.cancel();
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
        c c0 = this.b;
        if(this.e) {
            c0.onNext(object0);
            return;
        }
        try {
            if(this.c.test(object0)) {
                goto label_11;
            }
            goto label_13;
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.d.cancel();
            c0.onError(throwable0);
            return;
        }
    label_11:
        this.d.request(1L);
        return;
    label_13:
        this.e = true;
        c0.onNext(object0);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.d, d0)) {
            this.d = d0;
            this.b.onSubscribe(this);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        this.d.request(v);
    }
}

