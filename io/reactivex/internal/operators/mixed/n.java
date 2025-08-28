package io.reactivex.internal.operators.mixed;

import A7.o;
import com.bumptech.glide.h;
import io.reactivex.internal.util.ErrorMode;
import v7.A;
import v7.H;

public final class n extends A {
    public final A b;
    public final o c;
    public final ErrorMode d;
    public final int e;

    public n(A a0, o o0, ErrorMode errorMode0, int v) {
        super();
        this.b = a0;
        this.c = o0;
        this.d = errorMode0;
        this.e = v;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        A a0 = this.b;
        o o0 = this.c;
        if(!h.e0(a0, o0, h0)) {
            a0.subscribe(new ObservableConcatMapMaybe.ConcatMapMaybeMainObserver(h0, o0, this.e, this.d));
        }
    }
}

