package io.reactivex.internal.operators.maybe;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import v7.q;
import v7.t;
import v7.w;

final class MaybeTimeoutMaybe.TimeoutMainMaybeObserver extends AtomicReference implements b, t {
    final t downstream;
    final w fallback;
    final MaybeTimeoutMaybe.TimeoutOtherMaybeObserver other;
    final MaybeTimeoutMaybe.TimeoutFallbackMaybeObserver otherObserver;
    private static final long serialVersionUID = 0xAD5A9003C1146489L;

    public MaybeTimeoutMaybe.TimeoutMainMaybeObserver(t t0, w w0) {
        super();
        this.downstream = t0;
        this.other = new MaybeTimeoutMaybe.TimeoutOtherMaybeObserver(this);
        this.fallback = w0;
        this.otherObserver = w0 == null ? null : new MaybeTimeoutMaybe.TimeoutFallbackMaybeObserver(t0);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
        DisposableHelper.dispose(this.other);
        MaybeTimeoutMaybe.TimeoutFallbackMaybeObserver maybeTimeoutMaybe$TimeoutFallbackMaybeObserver0 = this.otherObserver;
        if(maybeTimeoutMaybe$TimeoutFallbackMaybeObserver0 != null) {
            DisposableHelper.dispose(maybeTimeoutMaybe$TimeoutFallbackMaybeObserver0);
        }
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

