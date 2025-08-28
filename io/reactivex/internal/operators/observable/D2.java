package io.reactivex.internal.operators.observable;

import A7.o;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import v7.H;

public final class d2 implements b, H {
    public final H b;
    public final o c;
    public b d;

    public d2(H h0, o o0) {
        super();
        this.b = h0;
        this.c = o0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.d.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.d.isDisposed();
    }

    @Override  // v7.H
    public void onComplete() {
        this.b.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        Object object0;
        H h0;
        try {
            h0 = this.b;
            object0 = this.c.apply(throwable0);
        }
        catch(Throwable throwable1) {
            c.throwIfFatal(throwable1);
            h0.onError(new CompositeException(new Throwable[]{throwable0, throwable1}));
            return;
        }
        if(object0 == null) {
            NullPointerException nullPointerException0 = new NullPointerException("The supplied value is null");
            nullPointerException0.initCause(throwable0);
            h0.onError(nullPointerException0);
            return;
        }
        h0.onNext(object0);
        h0.onComplete();
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.b.onNext(object0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.d, b0)) {
            this.d = b0;
            this.b.onSubscribe(this);
        }
    }
}

