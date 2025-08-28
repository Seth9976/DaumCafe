package io.reactivex.internal.operators.parallel;

import A7.c;
import A7.o;
import C7.a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFailureHandling;
import oe.d;

public final class y implements a, d {
    public final a b;
    public final o c;
    public final c d;
    public d e;
    public boolean f;

    public y(a a0, o o0, c c0) {
        super();
        this.b = a0;
        this.c = o0;
        this.d = c0;
    }

    @Override  // oe.d
    public void cancel() {
        this.e.cancel();
    }

    @Override  // C7.a
    public void onComplete() {
        if(this.f) {
            return;
        }
        this.f = true;
        this.b.onComplete();
    }

    @Override  // C7.a
    public void onError(Throwable throwable0) {
        if(this.f) {
            F7.a.onError(throwable0);
            return;
        }
        this.f = true;
        this.b.onError(throwable0);
    }

    @Override  // C7.a
    public void onNext(Object object0) {
        if(!this.tryOnNext(object0) && !this.f) {
            this.e.request(1L);
        }
    }

    @Override  // C7.a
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

    @Override  // C7.a
    public boolean tryOnNext(Object object0) {
        Object object1;
        long v;
        if(this.f) {
            return false;
        }
        try {
            v = 0L;
            object1 = N.requireNonNull(this.c.apply(object0), "The mapper returned a null value");
            return this.b.tryOnNext(object1);
        }
        catch(Throwable throwable0) {
        label_6:
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            try {
                ++v;
                ParallelFailureHandling parallelFailureHandling0 = (ParallelFailureHandling)N.requireNonNull(this.d.apply(v, throwable0), "The errorHandler returned a null item");
            }
            catch(Throwable throwable1) {
                io.reactivex.exceptions.c.throwIfFatal(throwable1);
                this.cancel();
                this.onError(new CompositeException(new Throwable[]{throwable0, throwable1}));
                return false;
            }
            switch(x.a[parallelFailureHandling0.ordinal()]) {
                case 1: {
                    try {
                        object1 = N.requireNonNull(this.c.apply(object0), "The mapper returned a null value");
                        return this.b.tryOnNext(object1);
                    }
                    catch(Throwable throwable0) {
                        goto label_6;
                    }
                }
                case 2: {
                    break;
                }
                case 3: {
                    this.cancel();
                    this.onComplete();
                    break;
                }
                default: {
                    this.cancel();
                    this.onError(throwable0);
                    return false;
                }
            }
            return false;
        }
    }
}

