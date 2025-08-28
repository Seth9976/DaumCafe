package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.Q;
import v7.U;
import v7.t;

final class MaybeSwitchIfEmptySingle.SwitchIfEmptyMaybeObserver extends AtomicReference implements b, t {
    final Q downstream;
    final U other;
    private static final long serialVersionUID = 0x3FE4688D997527B3L;

    public MaybeSwitchIfEmptySingle.SwitchIfEmptyMaybeObserver(Q q0, U u0) {
        super();
        this.downstream = q0;
        this.other = u0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.t
    public void onComplete() {
        b b0 = (b)this.get();
        if(b0 != DisposableHelper.DISPOSED && this.compareAndSet(b0, null)) {
            N0 n00 = new N0(this, this.downstream);
            this.other.subscribe(n00);
        }
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this, b0)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        this.downstream.onSuccess(object0);
    }
}

