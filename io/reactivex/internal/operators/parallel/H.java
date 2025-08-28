package io.reactivex.internal.operators.parallel;

import A7.q;
import C7.a;
import io.reactivex.exceptions.c;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.d;

public final class h extends g {
    public final a e;

    public h(a a0, q q0) {
        super(q0);
        this.e = a0;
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
            F7.a.onError(throwable0);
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
                    return this.e.tryOnNext(object0);
                }
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                this.cancel();
                this.onError(throwable0);
            }
            return false;
        }
        return false;
    }
}

