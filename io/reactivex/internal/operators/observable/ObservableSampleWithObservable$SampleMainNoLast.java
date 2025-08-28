package io.reactivex.internal.operators.observable;

import v7.F;
import v7.H;

final class ObservableSampleWithObservable.SampleMainNoLast extends ObservableSampleWithObservable.SampleMainObserver {
    private static final long serialVersionUID = 0xD5F42546ACF217D7L;

    public ObservableSampleWithObservable.SampleMainNoLast(H h0, F f0) {
        super(h0, f0);
    }

    @Override  // io.reactivex.internal.operators.observable.ObservableSampleWithObservable$SampleMainObserver
    public void completion() {
        this.downstream.onComplete();
    }

    @Override  // io.reactivex.internal.operators.observable.ObservableSampleWithObservable$SampleMainObserver
    public void run() {
        this.emit();
    }
}

