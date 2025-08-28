package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

final class ObservableCombineLatest.CombinerObserver extends AtomicReference implements H {
    final int index;
    final ObservableCombineLatest.LatestCoordinator parent;
    private static final long serialVersionUID = 0xBD0EB6F2C0FA37ABL;

    public ObservableCombineLatest.CombinerObserver(ObservableCombineLatest.LatestCoordinator observableCombineLatest$LatestCoordinator0, int v) {
        super();
        this.parent = observableCombineLatest$LatestCoordinator0;
        this.index = v;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // v7.H
    public void onComplete() {
        this.parent.innerComplete(this.index);
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.parent.innerError(this.index, throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.parent.innerNext(this.index, object0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }
}

