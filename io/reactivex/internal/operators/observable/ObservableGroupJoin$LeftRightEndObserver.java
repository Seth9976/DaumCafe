package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

final class ObservableGroupJoin.LeftRightEndObserver extends AtomicReference implements b, H {
    final int index;
    final boolean isLeft;
    final j1 parent;
    private static final long serialVersionUID = 0x1A24EC53E2780A15L;

    public ObservableGroupJoin.LeftRightEndObserver(j1 j10, boolean z, int v) {
        super();
        this.parent = j10;
        this.isLeft = z;
        this.index = v;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.H
    public void onComplete() {
        this.parent.innerClose(this.isLeft, this);
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.parent.innerCloseError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(DisposableHelper.dispose(this)) {
            this.parent.innerClose(this.isLeft, this);
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }
}

