package io.reactivex.internal.operators.observable;

import java.util.concurrent.Callable;
import v7.F;
import v7.H;

public final class x extends a {
    public final int c;
    public final int d;
    public final Callable e;

    public x(F f0, int v, int v1, Callable callable0) {
        super(f0);
        this.c = v;
        this.d = v1;
        this.e = callable0;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        F f0 = this.b;
        Callable callable0 = this.e;
        int v = this.d;
        int v1 = this.c;
        if(v == v1) {
            w w0 = new w(h0, v1, callable0);
            if(w0.a()) {
                f0.subscribe(w0);
            }
        }
        else {
            f0.subscribe(new ObservableBuffer.BufferSkipObserver(h0, v1, v, callable0));
        }
    }
}

