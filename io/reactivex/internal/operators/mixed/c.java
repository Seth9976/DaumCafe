package io.reactivex.internal.operators.mixed;

import A7.o;
import io.reactivex.internal.util.ErrorMode;
import v7.a;
import v7.d;
import v7.j;

public final class c extends a {
    public final j b;
    public final o c;
    public final ErrorMode d;
    public final int e;

    public c(j j0, o o0, ErrorMode errorMode0, int v) {
        super();
        this.b = j0;
        this.c = o0;
        this.d = errorMode0;
        this.e = v;
    }

    @Override  // v7.a
    public final void subscribeActual(d d0) {
        FlowableConcatMapCompletable.ConcatMapCompletableObserver flowableConcatMapCompletable$ConcatMapCompletableObserver0 = new FlowableConcatMapCompletable.ConcatMapCompletableObserver(d0, this.c, this.d, this.e);
        this.b.subscribe(flowableConcatMapCompletable$ConcatMapCompletableObserver0);
    }
}

