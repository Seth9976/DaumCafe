package io.reactivex.internal.operators.observable;

import v7.A;
import v7.H;

public final class n2 extends A {
    public final long b;
    public final long c;

    public n2(long v, long v1) {
        super();
        this.b = v;
        this.c = v1;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        ObservableRangeLong.RangeDisposable observableRangeLong$RangeDisposable0 = new ObservableRangeLong.RangeDisposable(h0, this.b, this.b + this.c);
        h0.onSubscribe(observableRangeLong$RangeDisposable0);
        observableRangeLong$RangeDisposable0.run();
    }
}

