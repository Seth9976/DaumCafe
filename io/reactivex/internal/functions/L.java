package io.reactivex.internal.functions;

import A7.g;
import oe.d;

public final class l implements g {
    public final int b;

    public l(int v) {
        super();
        this.b = v;
    }

    @Override  // A7.g
    public void accept(Object object0) {
        this.accept(((d)object0));
    }

    public void accept(d d0) {
        d0.request(((long)this.b));
    }
}

