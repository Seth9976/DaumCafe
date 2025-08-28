package io.reactivex.internal.operators.maybe;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.t;

final class MaybeTakeUntilMaybe.TakeUntilMainMaybeObserver extends AtomicReference implements b, t {
    static final class TakeUntilOtherMaybeObserver extends AtomicReference implements t {
        final MaybeTakeUntilMaybe.TakeUntilMainMaybeObserver parent;
        private static final long serialVersionUID = 0xEE6E1E214F1C3D15L;

        public TakeUntilOtherMaybeObserver(MaybeTakeUntilMaybe.TakeUntilMainMaybeObserver maybeTakeUntilMaybe$TakeUntilMainMaybeObserver0) {
            super();
            this.parent = maybeTakeUntilMaybe$TakeUntilMainMaybeObserver0;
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

    final t downstream;
    final TakeUntilOtherMaybeObserver other;
    private static final long serialVersionUID = 0xE1A4B77FFCDB68EFL;

    public MaybeTakeUntilMaybe.TakeUntilMainMaybeObserver(t t0) {
        super();
        this.downstream = t0;
        this.other = new TakeUntilOtherMaybeObserver(this);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
        DisposableHelper.dispose(this.other);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.t
    public void onComplete() {
        DisposableHelper.dispose(this.other);
        if(this.getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
            this.downstream.onComplete();
        }
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        DisposableHelper.dispose(this.other);
        if(this.getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
            this.downstream.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        DisposableHelper.dispose(this.other);
        if(this.getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
            this.downstream.onSuccess(object0);
        }
    }

    public void otherComplete() {
        if(DisposableHelper.dispose(this)) {
            this.downstream.onComplete();
        }
    }

    public void otherError(Throwable throwable0) {
        if(DisposableHelper.dispose(this)) {
            this.downstream.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }
}

