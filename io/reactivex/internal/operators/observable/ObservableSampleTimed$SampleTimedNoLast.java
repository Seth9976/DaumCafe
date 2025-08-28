package io.reactivex.internal.operators.observable;

import java.util.concurrent.TimeUnit;
import v7.H;
import v7.M;

final class ObservableSampleTimed.SampleTimedNoLast extends ObservableSampleTimed.SampleTimedObserver {
    private static final long serialVersionUID = 0x9CE9A3CC07000B6DL;

    public ObservableSampleTimed.SampleTimedNoLast(H h0, long v, TimeUnit timeUnit0, M m0) {
        super(h0, v, timeUnit0, m0);
    }

    @Override  // io.reactivex.internal.operators.observable.ObservableSampleTimed$SampleTimedObserver
    public void complete() {
        this.downstream.onComplete();
    }

    @Override
    public void run() {
        this.emit();
    }
}

