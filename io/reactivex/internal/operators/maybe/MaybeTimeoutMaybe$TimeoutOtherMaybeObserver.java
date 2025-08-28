package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.t;

final class MaybeTimeoutMaybe.TimeoutOtherMaybeObserver extends AtomicReference implements t {
    final MaybeTimeoutMaybe.TimeoutMainMaybeObserver parent;
    private static final long serialVersionUID = 8663801314800248617L;

    public MaybeTimeoutMaybe.TimeoutOtherMaybeObserver(MaybeTimeoutMaybe.TimeoutMainMaybeObserver maybeTimeoutMaybe$TimeoutMainMaybeObserver0) {
        super();
        this.parent = maybeTimeoutMaybe$TimeoutMainMaybeObserver0;
    }

    @Override  // v7.t
    public void onComplete() {
        this.parent.otherComplete();
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        this.parent.otherError(throwable0);
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        this.parent.otherComplete();
    }
}

