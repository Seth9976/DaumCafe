package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import v7.q;
import v7.t;
import v7.w;

final class FlowableConcatWithMaybe.ConcatWithSubscriber extends SinglePostCompleteSubscriber implements t {
    boolean inMaybe;
    w other;
    final AtomicReference otherDisposable;
    private static final long serialVersionUID = 0x9A0C6557FB0641AFL;

    public FlowableConcatWithMaybe.ConcatWithSubscriber(c c0, w w0) {
        super(c0);
        this.other = w0;
        this.otherDisposable = new AtomicReference();
    }

    @Override  // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
    public void cancel() {
        super.cancel();
        DisposableHelper.dispose(this.otherDisposable);
    }

    @Override  // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, v7.t
    public void onComplete() {
        if(this.inMaybe) {
            this.downstream.onComplete();
            return;
        }
        this.inMaybe = true;
        this.upstream = SubscriptionHelper.CANCELLED;
        w w0 = this.other;
        this.other = null;
        ((q)w0).subscribe(this);
    }

    @Override  // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, v7.t
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
    public void onNext(Object object0) {
        ++this.produced;
        this.downstream.onNext(object0);
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this.otherDisposable, b0);
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        this.complete(object0);
    }
}

