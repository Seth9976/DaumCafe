package io.reactivex.internal.operators.parallel;

import A7.q;
import F7.a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFailureHandling;
import oe.c;
import oe.d;

public final class n extends l {
    public final c f;

    public n(c c0, q q0, A7.c c1) {
        super(q0, c1);
        this.f = c0;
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
            a.onError(throwable0);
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
        if(!this.e) {
            long v = 0L;
            try {
            label_2:
                if(this.b.test(object0)) {
                    goto label_21;
                }
            }
            catch(Throwable throwable0) {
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
                        goto label_2;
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
            }
            return false;
        label_21:
            this.f.onNext(object0);
            return true;
        }
        return false;
    }
}

