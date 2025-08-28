package io.reactivex.internal.operators.observable;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

final class ObservableBufferBoundary.BufferCloseObserver extends AtomicReference implements b, H {
    final long index;
    final ObservableBufferBoundary.BufferBoundaryObserver parent;
    private static final long serialVersionUID = 0x8A0EBA2505783C5AL;

    public ObservableBufferBoundary.BufferCloseObserver(ObservableBufferBoundary.BufferBoundaryObserver observableBufferBoundary$BufferBoundaryObserver0, long v) {
        super();
        this.parent = observableBufferBoundary$BufferBoundaryObserver0;
        this.index = v;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == DisposableHelper.DISPOSED;
    }

    @Override  // v7.H
    public void onComplete() {
        Object object0 = this.get();
        DisposableHelper disposableHelper0 = DisposableHelper.DISPOSED;
        if(object0 != disposableHelper0) {
            this.lazySet(disposableHelper0);
            this.parent.close(this, this.index);
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        Object object0 = this.get();
        DisposableHelper disposableHelper0 = DisposableHelper.DISPOSED;
        if(object0 != disposableHelper0) {
            this.lazySet(disposableHelper0);
            this.parent.boundaryError(this, throwable0);
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        b b0 = (b)this.get();
        DisposableHelper disposableHelper0 = DisposableHelper.DISPOSED;
        if(b0 != disposableHelper0) {
            this.lazySet(disposableHelper0);
            b0.dispose();
            this.parent.close(this, this.index);
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }
}

