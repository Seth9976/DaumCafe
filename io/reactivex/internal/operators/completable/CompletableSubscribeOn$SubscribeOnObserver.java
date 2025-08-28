package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;
import v7.d;
import v7.g;

final class CompletableSubscribeOn.SubscribeOnObserver extends AtomicReference implements b, Runnable, d {
    final d downstream;
    private static final long serialVersionUID = 7000911171163930287L;
    final g source;
    final SequentialDisposable task;

    public CompletableSubscribeOn.SubscribeOnObserver(d d0, g g0) {
        super();
        this.downstream = d0;
        this.source = g0;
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

    @Override  // v7.d
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }

    @Override
    public void run() {
        this.source.subscribe(this);
    }
}

