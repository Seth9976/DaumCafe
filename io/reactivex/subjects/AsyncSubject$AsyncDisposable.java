package io.reactivex.subjects;

import io.reactivex.internal.observers.DeferredScalarDisposable;
import v7.H;

final class AsyncSubject.AsyncDisposable extends DeferredScalarDisposable {
    final a parent;
    private static final long serialVersionUID = 0x4E215678802BC8D0L;

    public AsyncSubject.AsyncDisposable(H h0, a a0) {
        super(h0);
        this.parent = a0;
    }

    @Override  // io.reactivex.internal.observers.DeferredScalarDisposable
    public void dispose() {
        if(this.tryDispose()) {
            this.parent.d(this);
        }
    }

    public void onComplete() {
        if(!this.isDisposed()) {
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable throwable0) {
        if(this.isDisposed()) {
            F7.a.onError(throwable0);
            return;
        }
        this.downstream.onError(throwable0);
    }
}

