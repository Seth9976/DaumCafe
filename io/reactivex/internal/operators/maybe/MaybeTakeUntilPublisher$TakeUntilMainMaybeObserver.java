package io.reactivex.internal.operators.maybe;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;
import v7.t;

final class MaybeTakeUntilPublisher.TakeUntilMainMaybeObserver extends AtomicReference implements b, t {
    static final class TakeUntilOtherMaybeObserver extends AtomicReference implements o {
        final MaybeTakeUntilPublisher.TakeUntilMainMaybeObserver parent;
        private static final long serialVersionUID = 0xEE6E1E214F1C3D15L;

        public TakeUntilOtherMaybeObserver(MaybeTakeUntilPublisher.TakeUntilMainMaybeObserver maybeTakeUntilPublisher$TakeUntilMainMaybeObserver0) {
            super();
            this.parent = maybeTakeUntilPublisher$TakeUntilMainMaybeObserver0;
        }

        @Override  // v7.o
        public void onComplete() {
            this.parent.otherComplete();
        }

        @Override  // v7.o
        public void onError(Throwable throwable0) {
            this.parent.otherError(throwable0);
        }

        @Override  // v7.o
        public void onNext(Object object0) {
            SubscriptionHelper.cancel(this);
            this.parent.otherComplete();
        }

        @Override  // v7.o
        public void onSubscribe(d d0) {
            SubscriptionHelper.setOnce(this, d0, 0x7FFFFFFFFFFFFFFFL);
        }
    }

    final t downstream;
    final TakeUntilOtherMaybeObserver other;
    private static final long serialVersionUID = 0xE1A4B77FFCDB68EFL;

    public MaybeTakeUntilPublisher.TakeUntilMainMaybeObserver(t t0) {
        super();
        this.downstream = t0;
        this.other = new TakeUntilOtherMaybeObserver(this);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
        SubscriptionHelper.cancel(this.other);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.t
    public void onComplete() {
        SubscriptionHelper.cancel(this.other);
        if(this.getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
            this.downstream.onComplete();
        }
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        SubscriptionHelper.cancel(this.other);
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
        SubscriptionHelper.cancel(this.other);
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

