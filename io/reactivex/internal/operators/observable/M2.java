package io.reactivex.internal.operators.observable;

import v7.A;
import v7.H;

public final class m2 extends A {
    public final int b;
    public final long c;

    public m2(int v, int v1) {
        super();
        this.b = v;
        this.c = ((long)v) + ((long)v1);
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        ObservableRange.RangeDisposable observableRange$RangeDisposable0 = new ObservableRange.RangeDisposable(h0, ((long)this.b), this.c);
        h0.onSubscribe(observableRange$RangeDisposable0);
        observableRange$RangeDisposable0.run();
    }
}

