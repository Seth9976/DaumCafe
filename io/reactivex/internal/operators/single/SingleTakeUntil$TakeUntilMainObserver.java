package io.reactivex.internal.operators.single;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.Q;

final class SingleTakeUntil.TakeUntilMainObserver extends AtomicReference implements b, Q {
    final Q downstream;
    final SingleTakeUntil.TakeUntilOtherSubscriber other;
    private static final long serialVersionUID = -622603812305745221L;

    public SingleTakeUntil.TakeUntilMainObserver(Q q0) {
        super();
        this.downstream = q0;
        this.other = new SingleTakeUntil.TakeUntilOtherSubscriber(this);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
        this.other.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        this.other.dispose();
        if(((b)this.get()) != DisposableHelper.DISPOSED && ((b)this.getAndSet(DisposableHelper.DISPOSED)) != DisposableHelper.DISPOSED) {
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
        this.other.dispose();
        if(((b)this.getAndSet(DisposableHelper.DISPOSED)) != DisposableHelper.DISPOSED) {
            this.downstream.onSuccess(object0);
        }
    }

    public void otherError(Throwable throwable0) {
        b b0 = (b)this.get();
        DisposableHelper disposableHelper0 = DisposableHelper.DISPOSED;
        if(b0 != disposableHelper0) {
            b b1 = (b)this.getAndSet(disposableHelper0);
            if(b1 != disposableHelper0) {
                if(b1 != null) {
                    b1.dispose();
                }
                this.downstream.onError(throwable0);
                return;
            }
        }
        a.onError(throwable0);
    }
}

