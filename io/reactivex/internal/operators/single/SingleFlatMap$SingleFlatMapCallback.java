package io.reactivex.internal.operators.single;

import A7.o;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import java.util.concurrent.atomic.AtomicReference;
import v7.Q;
import v7.U;

final class SingleFlatMap.SingleFlatMapCallback extends AtomicReference implements b, Q {
    final Q downstream;
    final o mapper;
    private static final long serialVersionUID = 3258103020495908596L;

    public SingleFlatMap.SingleFlatMapCallback(Q q0, o o0) {
        super();
        this.downstream = q0;
        this.mapper = o0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this, b0)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        U u0;
        try {
            u0 = (U)N.requireNonNull(this.mapper.apply(object0), "The single returned by the mapper is null");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.downstream.onError(throwable0);
            return;
        }
        if(!this.isDisposed()) {
            u0.subscribe(new M(this, this.downstream));
        }
    }
}

