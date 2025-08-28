package io.reactivex.internal.observers;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import v7.H;

public abstract class DeferredScalarObserver extends DeferredScalarDisposable implements H {
    private static final long serialVersionUID = 0xFC4E48E5F8D30E15L;
    protected b upstream;

    public DeferredScalarObserver(H h0) {
        super(h0);
    }

    @Override  // io.reactivex.internal.observers.DeferredScalarDisposable
    public void dispose() {
        super.dispose();
        this.upstream.dispose();
    }

    @Override  // v7.H
    public void onComplete() {
        Object object0 = this.value;
        if(object0 != null) {
            this.value = null;
            this.complete(object0);
            return;
        }
        this.complete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.value = null;
        this.error(throwable0);
    }

    @Override  // v7.H
    public abstract void onNext(Object arg1);

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }
}

