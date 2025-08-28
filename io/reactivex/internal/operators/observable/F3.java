package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.g;
import v7.H;

public final class f3 implements H {
    public final ArrayCompositeDisposable b;
    public final g3 c;
    public final g d;
    public b e;

    public f3(ArrayCompositeDisposable arrayCompositeDisposable0, g3 g30, g g0) {
        super();
        this.b = arrayCompositeDisposable0;
        this.c = g30;
        this.d = g0;
    }

    @Override  // v7.H
    public void onComplete() {
        this.c.e = true;
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.b.dispose();
        this.d.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.e.dispose();
        this.c.e = true;
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.e, b0)) {
            this.e = b0;
            this.b.setResource(1, b0);
        }
    }
}

