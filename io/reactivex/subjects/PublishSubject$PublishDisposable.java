package io.reactivex.subjects;

import F7.a;
import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicBoolean;
import v7.H;

final class PublishSubject.PublishDisposable extends AtomicBoolean implements b {
    final H downstream;
    final f parent;
    private static final long serialVersionUID = 0x3171D4005EBF93FEL;

    public PublishSubject.PublishDisposable(H h0, f f0) {
        super();
        this.downstream = h0;
        this.parent = f0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(this.compareAndSet(false, true)) {
            this.parent.d(this);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get();
    }

    public void onComplete() {
        if(!this.get()) {
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable throwable0) {
        if(this.get()) {
            a.onError(throwable0);
            return;
        }
        this.downstream.onError(throwable0);
    }

    public void onNext(Object object0) {
        if(!this.get()) {
            this.downstream.onNext(object0);
        }
    }
}

