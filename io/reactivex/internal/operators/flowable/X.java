package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.subscribers.b;

public final class x extends b {
    public final y c;
    public boolean d;

    public x(y y0) {
        super();
        this.c = y0;
    }

    @Override  // io.reactivex.subscribers.b
    public void onComplete() {
        if(this.d) {
            return;
        }
        this.d = true;
        this.c.G();
    }

    @Override  // io.reactivex.subscribers.b
    public void onError(Throwable throwable0) {
        if(this.d) {
            a.onError(throwable0);
            return;
        }
        this.d = true;
        this.c.onError(throwable0);
    }

    @Override  // io.reactivex.subscribers.b
    public void onNext(Object object0) {
        if(this.d) {
            return;
        }
        this.d = true;
        this.dispose();
        this.c.G();
    }
}

