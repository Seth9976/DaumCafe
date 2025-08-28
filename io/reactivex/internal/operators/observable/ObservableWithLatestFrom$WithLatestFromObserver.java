package io.reactivex.internal.operators.observable;

import A7.c;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

final class ObservableWithLatestFrom.WithLatestFromObserver extends AtomicReference implements b, H {
    final c combiner;
    final H downstream;
    final AtomicReference other;
    private static final long serialVersionUID = -312246233408980075L;
    final AtomicReference upstream;

    public ObservableWithLatestFrom.WithLatestFromObserver(H h0, c c0) {
        super();
        this.upstream = new AtomicReference();
        this.other = new AtomicReference();
        this.downstream = h0;
        this.combiner = c0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this.other);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.upstream.get()));
    }

    @Override  // v7.H
    public void onComplete() {
        DisposableHelper.dispose(this.other);
        this.downstream.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        DisposableHelper.dispose(this.other);
        this.downstream.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        Object object2;
        Object object1 = this.get();
        if(object1 != null) {
            try {
                object2 = N.requireNonNull(this.combiner.apply(object0, object1), "The combiner returned a null value");
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                this.dispose();
                this.downstream.onError(throwable0);
                return;
            }
            this.downstream.onNext(object2);
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this.upstream, b0);
    }

    public void otherError(Throwable throwable0) {
        DisposableHelper.dispose(this.upstream);
        this.downstream.onError(throwable0);
    }

    public boolean setOther(b b0) {
        return DisposableHelper.setOnce(this.other, b0);
    }
}

