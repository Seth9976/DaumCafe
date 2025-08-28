package io.reactivex.internal.operators.maybe;

import oe.c;
import v7.j;
import v7.w;

public final class e extends j {
    public final w[] c;

    public e(w[] arr_w) {
        super();
        this.c = arr_w;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        MaybeConcatArray.ConcatMaybeObserver maybeConcatArray$ConcatMaybeObserver0 = new MaybeConcatArray.ConcatMaybeObserver(c0, this.c);
        c0.onSubscribe(maybeConcatArray$ConcatMaybeObserver0);
        maybeConcatArray$ConcatMaybeObserver0.drain();
    }
}

