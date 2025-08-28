package io.reactivex.internal.operators.parallel;

import A7.q;
import C7.a;
import oe.d;

public abstract class g implements a, d {
    public final q b;
    public d c;
    public boolean d;

    public g(q q0) {
        super();
        this.b = q0;
    }

    @Override  // oe.d
    public final void cancel() {
        this.c.cancel();
    }

    @Override  // C7.a
    public abstract void onComplete();

    @Override  // C7.a
    public abstract void onError(Throwable arg1);

    @Override  // C7.a
    public final void onNext(Object object0) {
        if(!this.tryOnNext(object0) && !this.d) {
            this.c.request(1L);
        }
    }

    @Override  // C7.a
    public abstract void onSubscribe(d arg1);

    @Override  // oe.d
    public final void request(long v) {
        this.c.request(v);
    }

    @Override  // C7.a
    public abstract boolean tryOnNext(Object arg1);
}

