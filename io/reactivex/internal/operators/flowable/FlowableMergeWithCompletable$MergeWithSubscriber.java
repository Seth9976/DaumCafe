package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.i;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.o;

final class FlowableMergeWithCompletable.MergeWithSubscriber extends AtomicInteger implements d, o {
    static final class OtherObserver extends AtomicReference implements v7.d {
        final FlowableMergeWithCompletable.MergeWithSubscriber parent;
        private static final long serialVersionUID = -2935427570954647017L;

        public OtherObserver(FlowableMergeWithCompletable.MergeWithSubscriber flowableMergeWithCompletable$MergeWithSubscriber0) {
            super();
            this.parent = flowableMergeWithCompletable$MergeWithSubscriber0;
        }

        @Override  // v7.d
        public void onComplete() {
            this.parent.otherComplete();
        }

        @Override  // v7.d
        public void onError(Throwable throwable0) {
            this.parent.otherError(throwable0);
        }

        @Override  // v7.d
        public void onSubscribe(b b0) {
            DisposableHelper.setOnce(this, b0);
        }
    }

    final c downstream;
    final AtomicThrowable error;
    volatile boolean mainDone;
    final AtomicReference mainSubscription;
    volatile boolean otherDone;
    final OtherObserver otherObserver;
    final AtomicLong requested;
    private static final long serialVersionUID = 0xC042756724718909L;

    public FlowableMergeWithCompletable.MergeWithSubscriber(c c0) {
        super();
        this.downstream = c0;
        this.mainSubscription = new AtomicReference();
        this.otherObserver = new OtherObserver(this);
        this.error = new AtomicThrowable();
        this.requested = new AtomicLong();
    }

    @Override  // oe.d
    public void cancel() {
        SubscriptionHelper.cancel(this.mainSubscription);
        DisposableHelper.dispose(this.otherObserver);
    }

    @Override  // v7.o
    public void onComplete() {
        this.mainDone = true;
        if(this.otherDone) {
            i.onComplete(this.downstream, this, this.error);
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        DisposableHelper.dispose(this.otherObserver);
        i.onError(this.downstream, throwable0, this, this.error);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        i.onNext(this.downstream, object0, this, this.error);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        SubscriptionHelper.deferredSetOnce(this.mainSubscription, this.requested, d0);
    }

    public void otherComplete() {
        this.otherDone = true;
        if(this.mainDone) {
            i.onComplete(this.downstream, this, this.error);
        }
    }

    public void otherError(Throwable throwable0) {
        SubscriptionHelper.cancel(this.mainSubscription);
        i.onError(this.downstream, throwable0, this, this.error);
    }

    @Override  // oe.d
    public void request(long v) {
        SubscriptionHelper.deferredRequest(this.mainSubscription, this.requested, v);
    }
}

