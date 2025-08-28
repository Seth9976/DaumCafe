package io.reactivex.internal.operators.observable;

import F7.a;
import io.reactivex.observers.d;

public final class z extends d {
    public final A c;
    public boolean d;

    public z(A a0) {
        super();
        this.c = a0;
    }

    @Override  // io.reactivex.observers.d
    public void onComplete() {
        if(this.d) {
            return;
        }
        this.d = true;
        this.c.G();
    }

    @Override  // io.reactivex.observers.d
    public void onError(Throwable throwable0) {
        if(this.d) {
            a.onError(throwable0);
            return;
        }
        this.d = true;
        this.c.onError(throwable0);
    }

    @Override  // io.reactivex.observers.d
    public void onNext(Object object0) {
        if(this.d) {
            return;
        }
        this.d = true;
        this.dispose();
        this.c.G();
    }
}

