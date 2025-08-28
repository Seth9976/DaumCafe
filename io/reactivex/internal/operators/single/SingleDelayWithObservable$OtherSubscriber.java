package io.reactivex.internal.operators.single;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.l;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;
import v7.Q;
import v7.U;

final class SingleDelayWithObservable.OtherSubscriber extends AtomicReference implements b, H {
    boolean done;
    final Q downstream;
    private static final long serialVersionUID = 0x892208164F72DE58L;
    final U source;

    public SingleDelayWithObservable.OtherSubscriber(Q q0, U u0) {
        super();
        this.downstream = q0;
        this.source = u0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.H
    public void onComplete() {
        if(this.done) {
            return;
        }
        this.done = true;
        l l0 = new l(this, this.downstream);
        this.source.subscribe(l0);
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.done) {
            a.onError(throwable0);
            return;
        }
        this.done = true;
        this.downstream.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        ((b)this.get()).dispose();
        this.onComplete();
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.set(this, b0)) {
            this.downstream.onSubscribe(this);
        }
    }
}

