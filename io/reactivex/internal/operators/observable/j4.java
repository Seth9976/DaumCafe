package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import v7.H;

public final class j4 implements H {
    public final ObservableWithLatestFrom.WithLatestFromObserver b;

    public j4(ObservableWithLatestFrom.WithLatestFromObserver observableWithLatestFrom$WithLatestFromObserver0) {
        super();
        this.b = observableWithLatestFrom$WithLatestFromObserver0;
    }

    @Override  // v7.H
    public void onComplete() {
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.b.otherError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.b.lazySet(object0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        this.b.setOther(b0);
    }
}

