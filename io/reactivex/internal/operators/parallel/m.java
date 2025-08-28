package io.reactivex.internal.operators.parallel;

import A7.c;
import A7.q;
import C7.a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFailureHandling;
import oe.d;

public final class m extends l {
    public final a f;

    public m(a a0, q q0, c c0) {
        super(q0, c0);
        this.f = a0;
    }

    @Override  // io.reactivex.internal.operators.parallel.l
    public void onComplete() {
        if(!this.e) {
            this.e = true;
            this.f.onComplete();
        }
    }

    @Override  // io.reactivex.internal.operators.parallel.l
    public void onError(Throwable throwable0) {
        if(this.e) {
            F7.a.onError(throwable0);
            return;
        }
        this.e = true;
        this.f.onError(throwable0);
    }

    @Override  // io.reactivex.internal.operators.parallel.l
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.d, d0)) {
            this.d = d0;
            this.f.onSubscribe(this);
        }
    }

    @Override  // io.reactivex.internal.operators.parallel.l
    public boolean tryOnNext(Object object0) {
        long v;
        if(!this.e) {
            try {
                v = 0L;
                return this.b.test(object0) && this.f.tryOnNext(object0);
            }
            catch(Throwable throwable0) {
            label_4:
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                try {
                    ++v;
                    ParallelFailureHandling parallelFailureHandling0 = (ParallelFailureHandling)N.requireNonNull(this.c.apply(v, throwable0), "The errorHandler returned a null item");
                }
                catch(Throwable throwable1) {
                    io.reactivex.exceptions.c.throwIfFatal(throwable1);
                    this.cancel();
                    this.onError(new CompositeException(new Throwable[]{throwable0, throwable1}));
                    return false;
                }
                switch(k.a[parallelFailureHandling0.ordinal()]) {
                    case 1: {
                        try {
                            return this.b.test(object0) && this.f.tryOnNext(object0);
                        }
                        catch(Throwable throwable0) {
                            goto label_4;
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
        return false;
    }
}

