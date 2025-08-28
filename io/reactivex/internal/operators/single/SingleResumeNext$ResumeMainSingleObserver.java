package io.reactivex.internal.operators.single;

import A7.o;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.observers.l;
import java.util.concurrent.atomic.AtomicReference;
import v7.Q;
import v7.U;

final class SingleResumeNext.ResumeMainSingleObserver extends AtomicReference implements b, Q {
    final Q downstream;
    final o nextFunction;
    private static final long serialVersionUID = 0xB63EF761C0022DDBL;

    public SingleResumeNext.ResumeMainSingleObserver(Q q0, o o0) {
        super();
        this.downstream = q0;
        this.nextFunction = o0;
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
        U u0;
        try {
            u0 = (U)N.requireNonNull(this.nextFunction.apply(throwable0), "The nextFunction returned a null SingleSource.");
        }
        catch(Throwable throwable1) {
            c.throwIfFatal(throwable1);
            CompositeException compositeException0 = new CompositeException(new Throwable[]{throwable0, throwable1});
            this.downstream.onError(compositeException0);
            return;
        }
        u0.subscribe(new l(this, this.downstream));
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this, b0)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        this.downstream.onSuccess(object0);
    }
}

