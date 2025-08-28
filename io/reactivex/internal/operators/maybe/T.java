package io.reactivex.internal.operators.maybe;

import v7.g;
import v7.q;
import v7.w;

public final class t extends q {
    public final w b;
    public final g c;

    public t(w w0, g g0) {
        super();
        this.b = w0;
        this.c = g0;
    }

    @Override  // v7.q
    public final void subscribeActual(v7.t t0) {
        MaybeDelayWithCompletable.OtherObserver maybeDelayWithCompletable$OtherObserver0 = new MaybeDelayWithCompletable.OtherObserver(t0, this.b);
        this.c.subscribe(maybeDelayWithCompletable$OtherObserver0);
    }
}

