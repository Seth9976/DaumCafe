package io.reactivex.internal.operators.maybe;

import oe.c;
import v7.j;
import v7.w;

public final class f extends j {
    public final w[] c;

    public f(w[] arr_w) {
        super();
        this.c = arr_w;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        MaybeConcatArrayDelayError.ConcatMaybeObserver maybeConcatArrayDelayError$ConcatMaybeObserver0 = new MaybeConcatArrayDelayError.ConcatMaybeObserver(c0, this.c);
        c0.onSubscribe(maybeConcatArrayDelayError$ConcatMaybeObserver0);
        maybeConcatArrayDelayError$ConcatMaybeObserver0.drain();
    }
}

