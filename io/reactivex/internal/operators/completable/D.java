package io.reactivex.internal.operators.completable;

import v7.a;
import v7.g;

public final class d extends a {
    public final g b;
    public final g c;

    public d(g g0, g g1) {
        super();
        this.b = g0;
        this.c = g1;
    }

    @Override  // v7.a
    public final void subscribeActual(v7.d d0) {
        CompletableAndThenCompletable.SourceObserver completableAndThenCompletable$SourceObserver0 = new CompletableAndThenCompletable.SourceObserver(d0, this.c);
        this.b.subscribe(completableAndThenCompletable$SourceObserver0);
    }
}

