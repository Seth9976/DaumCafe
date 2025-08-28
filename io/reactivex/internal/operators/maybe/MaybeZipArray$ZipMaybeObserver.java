package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.t;

final class MaybeZipArray.ZipMaybeObserver extends AtomicReference implements t {
    final int index;
    final MaybeZipArray.ZipCoordinator parent;
    private static final long serialVersionUID = 0x2E204F2D0E121106L;

    public MaybeZipArray.ZipMaybeObserver(MaybeZipArray.ZipCoordinator maybeZipArray$ZipCoordinator0, int v) {
        super();
        this.parent = maybeZipArray$ZipCoordinator0;
        this.index = v;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // v7.t
    public void onComplete() {
        this.parent.innerComplete(this.index);
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        this.parent.innerError(throwable0, this.index);
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        this.parent.innerSuccess(object0, this.index);
    }
}

