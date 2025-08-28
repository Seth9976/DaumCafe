package io.reactivex.internal.operators.observable;

import A7.o;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import v7.H;
import v7.y;

public final class r0 implements b, H {
    public final H b;
    public final o c;
    public boolean d;
    public b e;

    public r0(H h0, o o0) {
        super();
        this.b = h0;
        this.c = o0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.e.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.e.isDisposed();
    }

    @Override  // v7.H
    public void onComplete() {
        if(this.d) {
            return;
        }
        this.d = true;
        this.b.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.d) {
            a.onError(throwable0);
            return;
        }
        this.d = true;
        this.b.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        y y0;
        if(this.d) {
            if(object0 instanceof y && ((y)object0).isOnError()) {
                a.onError(((y)object0).getError());
            }
            return;
        }
        try {
            y0 = (y)N.requireNonNull(this.c.apply(object0), "The selector returned a null Notification");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.e.dispose();
            this.onError(throwable0);
            return;
        }
        if(y0.isOnError()) {
            this.e.dispose();
            this.onError(y0.getError());
            return;
        }
        if(y0.isOnComplete()) {
            this.e.dispose();
            this.onComplete();
            return;
        }
        Object object1 = y0.getValue();
        this.b.onNext(object1);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.e, b0)) {
            this.e = b0;
            this.b.onSubscribe(this);
        }
    }
}

