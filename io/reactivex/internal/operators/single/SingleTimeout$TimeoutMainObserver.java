package io.reactivex.internal.operators.single;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.h;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import v7.Q;
import v7.U;

final class SingleTimeout.TimeoutMainObserver extends AtomicReference implements b, Runnable, Q {
    static final class TimeoutFallbackObserver extends AtomicReference implements Q {
        final Q downstream;
        private static final long serialVersionUID = 2071387740092105509L;

        public TimeoutFallbackObserver(Q q0) {
            super();
            this.downstream = q0;
        }

        @Override  // v7.Q
        public void onError(Throwable throwable0) {
            this.downstream.onError(throwable0);
        }

        @Override  // v7.Q
        public void onSubscribe(b b0) {
            DisposableHelper.setOnce(this, b0);
        }

        @Override  // v7.Q
        public void onSuccess(Object object0) {
            this.downstream.onSuccess(object0);
        }
    }

    final Q downstream;
    final TimeoutFallbackObserver fallback;
    U other;
    private static final long serialVersionUID = 0x85380018FF2A7EL;
    final AtomicReference task;
    final long timeout;
    final TimeUnit unit;

    public SingleTimeout.TimeoutMainObserver(Q q0, U u0, long v, TimeUnit timeUnit0) {
        super();
        this.downstream = q0;
        this.other = u0;
        this.timeout = v;
        this.unit = timeUnit0;
        this.task = new AtomicReference();
        if(u0 != null) {
            this.fallback = new TimeoutFallbackObserver(q0);
            return;
        }
        this.fallback = null;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
        DisposableHelper.dispose(this.task);
        TimeoutFallbackObserver singleTimeout$TimeoutMainObserver$TimeoutFallbackObserver0 = this.fallback;
        if(singleTimeout$TimeoutMainObserver$TimeoutFallbackObserver0 != null) {
            DisposableHelper.dispose(singleTimeout$TimeoutMainObserver$TimeoutFallbackObserver0);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        b b0 = (b)this.get();
        if(b0 != DisposableHelper.DISPOSED && this.compareAndSet(b0, DisposableHelper.DISPOSED)) {
            DisposableHelper.dispose(this.task);
            this.downstream.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        b b0 = (b)this.get();
        if(b0 != DisposableHelper.DISPOSED && this.compareAndSet(b0, DisposableHelper.DISPOSED)) {
            DisposableHelper.dispose(this.task);
            this.downstream.onSuccess(object0);
        }
    }

    @Override
    public void run() {
        b b0 = (b)this.get();
        if(b0 != DisposableHelper.DISPOSED && this.compareAndSet(b0, DisposableHelper.DISPOSED)) {
            if(b0 != null) {
                b0.dispose();
            }
            U u0 = this.other;
            if(u0 == null) {
                TimeoutException timeoutException0 = new TimeoutException(h.timeoutMessage(this.timeout, this.unit));
                this.downstream.onError(timeoutException0);
                return;
            }
            this.other = null;
            u0.subscribe(this.fallback);
        }
    }
}

