package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.subjects.f;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

public final class k2 implements H {
    public final f b;
    public final AtomicReference c;

    public k2(f f0, AtomicReference atomicReference0) {
        super();
        this.b = f0;
        this.c = atomicReference0;
    }

    @Override  // v7.H
    public void onComplete() {
        this.b.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.b.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.b.onNext(object0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this.c, b0);
    }
}

