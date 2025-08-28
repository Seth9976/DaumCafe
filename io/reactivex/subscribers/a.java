package io.reactivex.subscribers;

import io.reactivex.internal.util.g;
import oe.d;
import v7.o;

public abstract class a implements o {
    public d b;

    public a() {
        super();
    }

    @Override  // v7.o
    public abstract void onComplete();

    @Override  // v7.o
    public abstract void onError(Throwable arg1);

    @Override  // v7.o
    public abstract void onNext(Object arg1);

    @Override  // v7.o
    public final void onSubscribe(d d0) {
        if(g.validate(this.b, d0, this.getClass())) {
            this.b = d0;
            if(d0 != null) {
                d0.request(0x7FFFFFFFFFFFFFFFL);
            }
        }
    }
}

