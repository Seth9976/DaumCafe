package io.reactivex.internal.operators.observable;

import A7.o;
import java.util.concurrent.Callable;
import v7.F;
import v7.H;

public final class y extends a {
    public final Callable c;
    public final F d;
    public final o e;

    public y(F f0, F f1, o o0, Callable callable0) {
        super(f0);
        this.d = f1;
        this.e = o0;
        this.c = callable0;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        ObservableBufferBoundary.BufferBoundaryObserver observableBufferBoundary$BufferBoundaryObserver0 = new ObservableBufferBoundary.BufferBoundaryObserver(h0, this.d, this.e, this.c);
        h0.onSubscribe(observableBufferBoundary$BufferBoundaryObserver0);
        this.b.subscribe(observableBufferBoundary$BufferBoundaryObserver0);
    }
}

