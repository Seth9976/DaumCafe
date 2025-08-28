package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.Q;

final class SingleZipArray.ZipSingleObserver extends AtomicReference implements Q {
    final int index;
    final SingleZipArray.ZipCoordinator parent;
    private static final long serialVersionUID = 0x2E204F2D0E121106L;

    public SingleZipArray.ZipSingleObserver(SingleZipArray.ZipCoordinator singleZipArray$ZipCoordinator0, int v) {
        super();
        this.parent = singleZipArray$ZipCoordinator0;
        this.index = v;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        this.parent.innerError(throwable0, this.index);
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        this.parent.innerSuccess(object0, this.index);
    }
}

