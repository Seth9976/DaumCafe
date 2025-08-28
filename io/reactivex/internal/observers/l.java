package io.reactivex.internal.observers;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.Q;

public final class l implements Q {
    public final AtomicReference b;
    public final Q c;

    public l(AtomicReference atomicReference0, Q q0) {
        super();
        this.b = atomicReference0;
        this.c = q0;
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        this.c.onError(throwable0);
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        DisposableHelper.replace(this.b, b0);
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        this.c.onSuccess(object0);
    }
}

