package io.reactivex.observers;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.g;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

public abstract class d implements b, H {
    public final AtomicReference b;

    public d() {
        super();
        this.b = new AtomicReference();
    }

    @Override  // io.reactivex.disposables.b
    public final void dispose() {
        DisposableHelper.dispose(this.b);
    }

    @Override  // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.b.get() == DisposableHelper.DISPOSED;
    }

    @Override  // v7.H
    public abstract void onComplete();

    @Override  // v7.H
    public abstract void onError(Throwable arg1);

    @Override  // v7.H
    public abstract void onNext(Object arg1);

    @Override  // v7.H
    public final void onSubscribe(b b0) {
        Class class0 = this.getClass();
        g.setOnce(this.b, b0, class0);
    }
}

