package io.reactivex.internal.operators.observable;

import A7.e;
import io.reactivex.internal.disposables.SequentialDisposable;
import v7.A;
import v7.H;

public final class v2 extends a {
    public final e c;

    public v2(A a0, e e0) {
        super(a0);
        this.c = e0;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        SequentialDisposable sequentialDisposable0 = new SequentialDisposable();
        h0.onSubscribe(sequentialDisposable0);
        new ObservableRepeatUntil.RepeatUntilObserver(h0, this.c, sequentialDisposable0, this.b).subscribeNext();
    }
}

