package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import v7.H;
import v7.t;

final class MaybeToObservable.MaybeToObservableObserver extends DeferredScalarDisposable implements t {
    private static final long serialVersionUID = 0x6984808A6F073B2AL;
    b upstream;

    public MaybeToObservable.MaybeToObservableObserver(H h0) {
        super(h0);
    }

    @Override  // io.reactivex.internal.observers.DeferredScalarDisposable
    public void dispose() {
        super.dispose();
        this.upstream.dispose();
    }

    @Override  // v7.t
    public void onComplete() {
        this.complete();
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        this.error(throwable0);
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        this.complete(object0);
    }
}

