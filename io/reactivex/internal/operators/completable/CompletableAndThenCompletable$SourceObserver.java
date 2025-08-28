package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.d;
import v7.g;

final class CompletableAndThenCompletable.SourceObserver extends AtomicReference implements b, d {
    final d actualObserver;
    final g next;
    private static final long serialVersionUID = -4101678820158072998L;

    public CompletableAndThenCompletable.SourceObserver(d d0, g g0) {
        super();
        this.actualObserver = d0;
        this.next = g0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.d
    public void onComplete() {
        c c0 = new c(this, this.actualObserver);
        this.next.subscribe(c0);
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        this.actualObserver.onError(throwable0);
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this, b0)) {
            this.actualObserver.onSubscribe(this);
        }
    }
}

