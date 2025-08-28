package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import v7.Q;
import v7.U;

final class FlowableConcatWithSingle.ConcatWithSubscriber extends SinglePostCompleteSubscriber implements Q {
    U other;
    final AtomicReference otherDisposable;
    private static final long serialVersionUID = 0x9A0C6557FB0641AFL;

    public FlowableConcatWithSingle.ConcatWithSubscriber(c c0, U u0) {
        super(c0);
        this.other = u0;
        this.otherDisposable = new AtomicReference();
    }

    @Override  // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
    public void cancel() {
        super.cancel();
        DisposableHelper.dispose(this.otherDisposable);
    }

    @Override  // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
    public void onComplete() {
        this.upstream = SubscriptionHelper.CANCELLED;
        U u0 = this.other;
        this.other = null;
        u0.subscribe(this);
    }

    @Override  // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, v7.Q
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
    public void onNext(Object object0) {
        ++this.produced;
        this.downstream.onNext(object0);
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this.otherDisposable, b0);
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        this.complete(object0);
    }
}

