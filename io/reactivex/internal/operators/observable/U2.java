package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.SequentialDisposable;
import v7.A;
import v7.H;

public final class u2 extends a {
    public final long c;

    public u2(A a0, long v) {
        super(a0);
        this.c = v;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        SequentialDisposable sequentialDisposable0 = new SequentialDisposable();
        h0.onSubscribe(sequentialDisposable0);
        new ObservableRepeat.RepeatObserver(h0, (this.c == 0x7FFFFFFFFFFFFFFFL ? 0x7FFFFFFFFFFFFFFFL : this.c - 1L), sequentialDisposable0, this.b).subscribeNext();
    }
}

