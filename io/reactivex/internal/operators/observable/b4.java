package io.reactivex.internal.operators.observable;

import java.util.concurrent.Callable;
import v7.F;
import v7.H;

public final class b4 extends a {
    public final Callable c;
    public final int d;

    public b4(F f0, Callable callable0, int v) {
        super(f0);
        this.c = callable0;
        this.d = v;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        ObservableWindowBoundarySupplier.WindowBoundaryMainObserver observableWindowBoundarySupplier$WindowBoundaryMainObserver0 = new ObservableWindowBoundarySupplier.WindowBoundaryMainObserver(h0, this.d, this.c);
        this.b.subscribe(observableWindowBoundarySupplier$WindowBoundaryMainObserver0);
    }
}

