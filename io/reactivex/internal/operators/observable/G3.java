package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.g;
import v7.H;

public final class g3 implements H {
    public final g b;
    public final ArrayCompositeDisposable c;
    public b d;
    public volatile boolean e;
    public boolean f;

    public g3(g g0, ArrayCompositeDisposable arrayCompositeDisposable0) {
        super();
        this.b = g0;
        this.c = arrayCompositeDisposable0;
    }

    @Override  // v7.H
    public void onComplete() {
        this.c.dispose();
        this.b.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.c.dispose();
        this.b.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(this.f) {
            this.b.onNext(object0);
            return;
        }
        if(this.e) {
            this.f = true;
            this.b.onNext(object0);
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.d, b0)) {
            this.d = b0;
            this.c.setResource(0, b0);
        }
    }
}

