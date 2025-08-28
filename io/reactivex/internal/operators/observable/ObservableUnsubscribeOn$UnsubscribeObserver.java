package io.reactivex.internal.operators.observable;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import v7.H;
import v7.M;

final class ObservableUnsubscribeOn.UnsubscribeObserver extends AtomicBoolean implements b, H {
    final H downstream;
    final M scheduler;
    private static final long serialVersionUID = 0xE16DFCDDD56A9F0L;
    b upstream;

    public ObservableUnsubscribeOn.UnsubscribeObserver(H h0, M m0) {
        super();
        this.downstream = h0;
        this.scheduler = m0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(this.compareAndSet(false, true)) {
            P3 p30 = new P3(this);
            this.scheduler.scheduleDirect(p30);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get();
    }

    @Override  // v7.H
    public void onComplete() {
        if(!this.get()) {
            this.downstream.onComplete();
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.get()) {
            a.onError(throwable0);
            return;
        }
        this.downstream.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(!this.get()) {
            this.downstream.onNext(object0);
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }
}

