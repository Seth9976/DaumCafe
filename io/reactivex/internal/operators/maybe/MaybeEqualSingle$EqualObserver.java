package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.t;

final class MaybeEqualSingle.EqualObserver extends AtomicReference implements t {
    final MaybeEqualSingle.EqualCoordinator parent;
    private static final long serialVersionUID = -3031974433025990931L;
    Object value;

    public MaybeEqualSingle.EqualObserver(MaybeEqualSingle.EqualCoordinator maybeEqualSingle$EqualCoordinator0) {
        super();
        this.parent = maybeEqualSingle$EqualCoordinator0;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // v7.t
    public void onComplete() {
        this.parent.done();
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        this.parent.error(this, throwable0);
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        this.value = object0;
        this.parent.done();
    }
}

