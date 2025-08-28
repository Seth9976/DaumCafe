package io.reactivex.internal.operators.mixed;

import A7.o;
import com.bumptech.glide.h;
import v7.A;
import v7.H;

public final class s extends A {
    public final A b;
    public final o c;
    public final boolean d;

    public s(A a0, o o0, boolean z) {
        super();
        this.b = a0;
        this.c = o0;
        this.d = z;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        A a0 = this.b;
        o o0 = this.c;
        if(!h.f0(a0, o0, h0)) {
            a0.subscribe(new ObservableSwitchMapSingle.SwitchMapSingleMainObserver(h0, o0, this.d));
        }
    }
}

