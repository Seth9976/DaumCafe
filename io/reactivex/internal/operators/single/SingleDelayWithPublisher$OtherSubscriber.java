package io.reactivex.internal.operators.single;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.l;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.Q;
import v7.U;
import v7.o;

final class SingleDelayWithPublisher.OtherSubscriber extends AtomicReference implements b, o {
    boolean done;
    final Q downstream;
    private static final long serialVersionUID = 0x892208164F72DE58L;
    final U source;
    d upstream;

    public SingleDelayWithPublisher.OtherSubscriber(Q q0, U u0) {
        super();
        this.downstream = q0;
        this.source = u0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.upstream.cancel();
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.done) {
            return;
        }
        this.done = true;
        l l0 = new l(this, this.downstream);
        this.source.subscribe(l0);
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.done) {
            a.onError(throwable0);
            return;
        }
        this.done = true;
        this.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        this.upstream.cancel();
        this.onComplete();
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
            d0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }
}

