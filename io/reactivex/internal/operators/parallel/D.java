package io.reactivex.internal.operators.parallel;

import A7.c;
import A7.g;
import C7.a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFailureHandling;

public final class d implements a, oe.d {
    public final a b;
    public final g c;
    public final c d;
    public oe.d e;
    public boolean f;

    public d(a a0, g g0, c c0) {
        super();
        this.b = a0;
        this.c = g0;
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
    public void onSubscribe(oe.d d0) {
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
        long v;
        if(this.f) {
            return false;
        }
        try {
            v = 0L;
            this.c.accept(object0);
            return this.b.tryOnNext(object0);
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
            switch(io.reactivex.internal.operators.parallel.c.a[parallelFailureHandling0.ordinal()]) {
                case 1: {
                    try {
                        this.c.accept(object0);
                        return this.b.tryOnNext(object0);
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

