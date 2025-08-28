package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import v7.H;
import v7.Q;

final class SingleToObservable.SingleToObservableObserver extends DeferredScalarDisposable implements Q {
    private static final long serialVersionUID = 0x348C813E921C2851L;
    b upstream;

    public SingleToObservable.SingleToObservableObserver(H h0) {
        super(h0);
    }

    @Override  // io.reactivex.internal.observers.DeferredScalarDisposable
    public void dispose() {
        super.dispose();
        this.upstream.dispose();
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        this.error(throwable0);
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        this.complete(object0);
    }
}

