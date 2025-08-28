package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Collection;
import java.util.concurrent.Callable;
import oe.c;
import oe.d;
import v7.o;

public final class u implements d, o {
    public final c b;
    public final Callable c;
    public final int d;
    public Collection e;
    public d f;
    public boolean g;
    public int h;

    public u(c c0, int v, Callable callable0) {
        super();
        this.b = c0;
        this.d = v;
        this.c = callable0;
    }

    @Override  // oe.d
    public void cancel() {
        this.f.cancel();
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.g) {
            return;
        }
        this.g = true;
        Collection collection0 = this.e;
        c c0 = this.b;
        if(collection0 != null && !collection0.isEmpty()) {
            c0.onNext(collection0);
        }
        c0.onComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.g) {
            a.onError(throwable0);
            return;
        }
        this.g = true;
        this.b.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.g) {
            return;
        }
        Collection collection0 = this.e;
        if(collection0 == null) {
            try {
                collection0 = (Collection)N.requireNonNull(this.c.call(), "The bufferSupplier returned a null buffer");
                this.e = collection0;
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                this.cancel();
                this.onError(throwable0);
                return;
            }
        }
        collection0.add(object0);
        int v = this.h + 1;
        if(v == this.d) {
            this.h = 0;
            this.e = null;
            this.b.onNext(collection0);
            return;
        }
        this.h = v;
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.f, d0)) {
            this.f = d0;
            this.b.onSubscribe(this);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            this.f.request(io.reactivex.internal.util.c.multiplyCap(v, this.d));
        }
    }
}

