package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.c;
import oe.d;
import v7.o;
import v7.y;

public final class p0 implements d, o {
    public final c b;
    public final A7.o c;
    public boolean d;
    public d e;

    public p0(c c0, A7.o o0) {
        super();
        this.b = c0;
        this.c = o0;
    }

    @Override  // oe.d
    public void cancel() {
        this.e.cancel();
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.d) {
            return;
        }
        this.d = true;
        this.b.onComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.d) {
            a.onError(throwable0);
            return;
        }
        this.d = true;
        this.b.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        y y0;
        if(this.d) {
            if(object0 instanceof y && ((y)object0).isOnError()) {
                a.onError(((y)object0).getError());
            }
            return;
        }
        try {
            y0 = (y)N.requireNonNull(this.c.apply(object0), "The selector returned a null Notification");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.e.cancel();
            this.onError(throwable0);
            return;
        }
        if(y0.isOnError()) {
            this.e.cancel();
            this.onError(y0.getError());
            return;
        }
        if(y0.isOnComplete()) {
            this.e.cancel();
            this.onComplete();
            return;
        }
        Object object1 = y0.getValue();
        this.b.onNext(object1);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.e, d0)) {
            this.e = d0;
            this.b.onSubscribe(this);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        this.e.request(v);
    }
}

