package io.reactivex.internal.operators.maybe;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import v7.q;
import v7.t;
import v7.w;

final class MaybeTimeoutPublisher.TimeoutMainMaybeObserver extends AtomicReference implements b, t {
    final t downstream;
    final w fallback;
    final MaybeTimeoutPublisher.TimeoutOtherMaybeObserver other;
    final MaybeTimeoutPublisher.TimeoutFallbackMaybeObserver otherObserver;
    private static final long serialVersionUID = 0xAD5A9003C1146489L;

    public MaybeTimeoutPublisher.TimeoutMainMaybeObserver(t t0, w w0) {
        super();
        this.downstream = t0;
        this.other = new MaybeTimeoutPublisher.TimeoutOtherMaybeObserver(this);
        this.fallback = w0;
        this.otherObserver = w0 == null ? null : new MaybeTimeoutPublisher.TimeoutFallbackMaybeObserver(t0);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
        SubscriptionHelper.cancel(this.other);
        MaybeTimeoutPublisher.TimeoutFallbackMaybeObserver maybeTimeoutPublisher$TimeoutFallbackMaybeObserver0 = this.otherObserver;
        if(maybeTimeoutPublisher$TimeoutFallbackMaybeObserver0 != null) {
            DisposableHelper.dispose(maybeTimeoutPublisher$TimeoutFallbackMaybeObserver0);
        }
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
            w w0 = this.fallback;
            if(w0 == null) {
                TimeoutException timeoutException0 = new TimeoutException();
                this.downstream.onError(timeoutException0);
                return;
            }
            ((q)w0).subscribe(this.otherObserver);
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

