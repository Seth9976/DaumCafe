package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.d;

public final class c implements d {
    public final AtomicReference b;
    public final d c;

    public c(AtomicReference atomicReference0, d d0) {
        super();
        this.b = atomicReference0;
        this.c = d0;
    }

    @Override  // v7.d
    public void onComplete() {
        this.c.onComplete();
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        this.c.onError(throwable0);
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        DisposableHelper.replace(this.b, b0);
    }
}

