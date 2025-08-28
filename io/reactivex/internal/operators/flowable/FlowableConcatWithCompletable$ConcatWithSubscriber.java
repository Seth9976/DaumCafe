package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.g;
import v7.o;

final class FlowableConcatWithCompletable.ConcatWithSubscriber extends AtomicReference implements d, v7.d, o {
    final c downstream;
    boolean inCompletable;
    g other;
    private static final long serialVersionUID = 0x9A0C6557FB0641AFL;
    d upstream;

    public FlowableConcatWithCompletable.ConcatWithSubscriber(c c0, g g0) {
        super();
        this.downstream = c0;
        this.other = g0;
    }

    @Override  // oe.d
    public void cancel() {
        this.upstream.cancel();
        DisposableHelper.dispose(this);
    }

    @Override  // v7.o, v7.d
    public void onComplete() {
        if(this.inCompletable) {
            this.downstream.onComplete();
            return;
        }
        this.inCompletable = true;
        this.upstream = SubscriptionHelper.CANCELLED;
        g g0 = this.other;
        this.other = null;
        g0.subscribe(this);
    }

    @Override  // v7.o, v7.d
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        this.downstream.onNext(object0);
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        this.upstream.request(v);
    }
}

