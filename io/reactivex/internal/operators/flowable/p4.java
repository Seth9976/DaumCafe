package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Iterator;
import oe.c;
import oe.d;
import v7.o;

public final class p4 implements d, o {
    public final c b;
    public final Iterator c;
    public final A7.c d;
    public d e;
    public boolean f;

    public p4(c c0, Iterator iterator0, A7.c c1) {
        super();
        this.b = c0;
        this.c = iterator0;
        this.d = c1;
    }

    public final void a(Throwable throwable0) {
        io.reactivex.exceptions.c.throwIfFatal(throwable0);
        this.f = true;
        this.e.cancel();
        this.b.onError(throwable0);
    }

    @Override  // oe.d
    public void cancel() {
        this.e.cancel();
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.f) {
            return;
        }
        this.f = true;
        this.b.onComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.f) {
            a.onError(throwable0);
            return;
        }
        this.f = true;
        this.b.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        Object object3;
        Object object2;
        Iterator iterator0 = this.c;
        if(this.f) {
            return;
        }
        try {
            Object object1 = iterator0.next();
            object2 = N.requireNonNull(object1, "The iterator returned a null value");
        }
        catch(Throwable throwable0) {
            this.a(throwable0);
            return;
        }
        try {
            object3 = N.requireNonNull(this.d.apply(object0, object2), "The zipper function returned a null value");
        }
        catch(Throwable throwable1) {
            this.a(throwable1);
            return;
        }
        c c0 = this.b;
        c0.onNext(object3);
        try {
            if(!iterator0.hasNext()) {
                goto label_21;
            }
        }
        catch(Throwable throwable2) {
            this.a(throwable2);
        }
        return;
    label_21:
        this.f = true;
        this.e.cancel();
        c0.onComplete();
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

