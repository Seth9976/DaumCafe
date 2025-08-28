package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import v7.H;

public final class s3 implements b, H {
    public final H b;
    public b c;
    public Object d;

    public s3(H h0) {
        super();
        this.b = h0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.d = null;
        this.c.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override  // v7.H
    public void onComplete() {
        Object object0 = this.d;
        H h0 = this.b;
        if(object0 != null) {
            this.d = null;
            h0.onNext(object0);
        }
        h0.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.d = null;
        this.b.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.d = object0;
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.c, b0)) {
            this.c = b0;
            this.b.onSubscribe(this);
        }
    }
}

