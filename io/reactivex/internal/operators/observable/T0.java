package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EmptyComponent;
import v7.H;

public final class t0 implements b, H {
    public H b;
    public b c;

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        b b0 = this.c;
        this.c = EmptyComponent.INSTANCE;
        this.b = EmptyComponent.asObserver();
        b0.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override  // v7.H
    public void onComplete() {
        H h0 = this.b;
        this.c = EmptyComponent.INSTANCE;
        this.b = EmptyComponent.asObserver();
        h0.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        H h0 = this.b;
        this.c = EmptyComponent.INSTANCE;
        this.b = EmptyComponent.asObserver();
        h0.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.b.onNext(object0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.c, b0)) {
            this.c = b0;
            this.b.onSubscribe(this);
        }
    }
}

