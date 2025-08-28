package io.reactivex.internal.operators.parallel;

import A7.c;
import A7.q;
import C7.a;
import oe.d;

public abstract class l implements a, d {
    public final q b;
    public final c c;
    public d d;
    public boolean e;

    public l(q q0, c c0) {
        super();
        this.b = q0;
        this.c = c0;
    }

    @Override  // oe.d
    public final void cancel() {
        this.d.cancel();
    }

    @Override  // C7.a
    public abstract void onComplete();

    @Override  // C7.a
    public abstract void onError(Throwable arg1);

    @Override  // C7.a
    public final void onNext(Object object0) {
        if(!this.tryOnNext(object0) && !this.e) {
            this.d.request(1L);
        }
    }

    @Override  // C7.a
    public abstract void onSubscribe(d arg1);

    @Override  // oe.d
    public final void request(long v) {
        this.d.request(v);
    }

    @Override  // C7.a
    public abstract boolean tryOnNext(Object arg1);
}

