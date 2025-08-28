package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.l;
import java.util.concurrent.atomic.AtomicReference;
import v7.Q;
import v7.U;

final class SingleDelayWithSingle.OtherObserver extends AtomicReference implements b, Q {
    final Q downstream;
    private static final long serialVersionUID = 0x892208164F72DE58L;
    final U source;

    public SingleDelayWithSingle.OtherObserver(Q q0, U u0) {
        super();
        this.downstream = q0;
        this.source = u0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this, b0)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        l l0 = new l(this, this.downstream);
        this.source.subscribe(l0);
    }
}

