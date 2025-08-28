package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;
import v7.Q;
import v7.U;

final class SingleSubscribeOn.SubscribeOnObserver extends AtomicReference implements b, Runnable, Q {
    final Q downstream;
    private static final long serialVersionUID = 7000911171163930287L;
    final U source;
    final SequentialDisposable task;

    public SingleSubscribeOn.SubscribeOnObserver(Q q0, U u0) {
        super();
        this.downstream = q0;
        this.source = u0;
        this.task = new SequentialDisposable();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
        this.task.dispose();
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
        DisposableHelper.setOnce(this, b0);
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        this.downstream.onSuccess(object0);
    }

    @Override
    public void run() {
        this.source.subscribe(this);
    }
}

