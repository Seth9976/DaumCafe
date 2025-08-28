package io.reactivex.internal.operators.maybe;

import A7.c;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import java.util.concurrent.atomic.AtomicReference;
import v7.t;

final class MaybeFlatMapBiSelector.FlatMapBiMainObserver.InnerObserver extends AtomicReference implements t {
    final t downstream;
    final c resultSelector;
    private static final long serialVersionUID = 0xD7C84EF9C5F129A1L;
    Object value;

    public MaybeFlatMapBiSelector.FlatMapBiMainObserver.InnerObserver(t t0, c c0) {
        super();
        this.downstream = t0;
        this.resultSelector = c0;
    }

    @Override  // v7.t
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        Object object2;
        try {
            Object object1 = this.value;
            this.value = null;
            object2 = N.requireNonNull(this.resultSelector.apply(object1, object0), "The resultSelector returned a null value");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.downstream.onError(throwable0);
            return;
        }
        this.downstream.onSuccess(object2);
    }
}

