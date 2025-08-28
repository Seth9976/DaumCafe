package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import v7.d;

public final class q implements d {
    public final d b;
    public final r c;

    public q(r r0, d d0) {
        super();
        this.c = r0;
        this.b = d0;
    }

    @Override  // v7.d
    public void onComplete() {
        d d0;
        try {
            d0 = this.b;
            this.c.c.accept(null);
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            d0.onError(throwable0);
            return;
        }
        d0.onComplete();
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        try {
            this.c.c.accept(throwable0);
        }
        catch(Throwable throwable1) {
            c.throwIfFatal(throwable1);
            throwable0 = new CompositeException(new Throwable[]{throwable0, throwable1});
        }
        this.b.onError(throwable0);
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        this.b.onSubscribe(b0);
    }
}

