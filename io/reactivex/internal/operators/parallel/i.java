package io.reactivex.internal.operators.parallel;

import A7.q;
import F7.a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.c;
import oe.d;

public final class i extends g {
    public final c e;

    public i(c c0, q q0) {
        super(q0);
        this.e = c0;
    }

    @Override  // io.reactivex.internal.operators.parallel.g
    public void onComplete() {
        if(!this.d) {
            this.d = true;
            this.e.onComplete();
        }
    }

    @Override  // io.reactivex.internal.operators.parallel.g
    public void onError(Throwable throwable0) {
        if(this.d) {
            a.onError(throwable0);
            return;
        }
        this.d = true;
        this.e.onError(throwable0);
    }

    @Override  // io.reactivex.internal.operators.parallel.g
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.c, d0)) {
            this.c = d0;
            this.e.onSubscribe(this);
        }
    }

    @Override  // io.reactivex.internal.operators.parallel.g
    public boolean tryOnNext(Object object0) {
        if(!this.d) {
            try {
                if(this.b.test(object0)) {
                    goto label_8;
                }
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                this.cancel();
                this.onError(throwable0);
            }
            return false;
        label_8:
            this.e.onNext(object0);
            return true;
        }
        return false;
    }
}

