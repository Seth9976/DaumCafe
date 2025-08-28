package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.SequentialDisposable;
import v7.F;
import v7.H;

public final class m3 implements H {
    public final H b;
    public final F c;
    public final SequentialDisposable d;
    public boolean e;

    public m3(H h0, F f0) {
        super();
        this.b = h0;
        this.c = f0;
        this.e = true;
        this.d = new SequentialDisposable();
    }

    @Override  // v7.H
    public void onComplete() {
        if(this.e) {
            this.e = false;
            this.c.subscribe(this);
            return;
        }
        this.b.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.b.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(this.e) {
            this.e = false;
        }
        this.b.onNext(object0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        this.d.update(b0);
    }
}

