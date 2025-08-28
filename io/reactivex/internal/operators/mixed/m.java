package io.reactivex.internal.operators.mixed;

import A7.o;
import com.bumptech.glide.h;
import io.reactivex.internal.util.ErrorMode;
import v7.A;
import v7.a;
import v7.d;

public final class m extends a {
    public final A b;
    public final o c;
    public final ErrorMode d;
    public final int e;

    public m(A a0, o o0, ErrorMode errorMode0, int v) {
        super();
        this.b = a0;
        this.c = o0;
        this.d = errorMode0;
        this.e = v;
    }

    @Override  // v7.a
    public final void subscribeActual(d d0) {
        A a0 = this.b;
        o o0 = this.c;
        if(!h.d0(a0, o0, d0)) {
            a0.subscribe(new ObservableConcatMapCompletable.ConcatMapCompletableObserver(d0, o0, this.d, this.e));
        }
    }
}

