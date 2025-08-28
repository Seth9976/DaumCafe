package io.reactivex.observers;

import io.reactivex.disposables.b;
import io.reactivex.internal.util.g;
import v7.H;

public abstract class c implements H {
    public b b;

    public c() {
        super();
    }

    @Override  // v7.H
    public abstract void onComplete();

    @Override  // v7.H
    public abstract void onError(Throwable arg1);

    @Override  // v7.H
    public abstract void onNext(Object arg1);

    @Override  // v7.H
    public final void onSubscribe(b b0) {
        if(g.validate(this.b, b0, this.getClass())) {
            this.b = b0;
        }
    }
}

