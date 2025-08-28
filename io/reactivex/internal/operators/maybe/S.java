package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.t;

public final class s implements t {
    public final AtomicReference b;
    public final t c;

    public s(AtomicReference atomicReference0, t t0) {
        super();
        this.b = atomicReference0;
        this.c = t0;
    }

    @Override  // v7.t
    public void onComplete() {
        this.c.onComplete();
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        this.c.onError(throwable0);
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        DisposableHelper.replace(this.b, b0);
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        this.c.onSuccess(object0);
    }
}

