package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.o;

final class FlowableAmb.AmbInnerSubscriber extends AtomicReference implements d, o {
    final c downstream;
    final int index;
    final AtomicLong missedRequested;
    final n parent;
    private static final long serialVersionUID = 0xEF8A929D55EBD234L;
    boolean won;

    public FlowableAmb.AmbInnerSubscriber(n n0, int v, c c0) {
        super();
        this.missedRequested = new AtomicLong();
        this.parent = n0;
        this.index = v;
        this.downstream = c0;
    }

    @Override  // oe.d
    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.won) {
            this.downstream.onComplete();
            return;
        }
        if(this.parent.win(this.index)) {
            this.won = true;
            this.downstream.onComplete();
            return;
        }
        ((d)this.get()).cancel();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.won) {
            this.downstream.onError(throwable0);
            return;
        }
        if(this.parent.win(this.index)) {
            this.won = true;
            this.downstream.onError(throwable0);
            return;
        }
        ((d)this.get()).cancel();
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.won) {
            this.downstream.onNext(object0);
            return;
        }
        if(this.parent.win(this.index)) {
            this.won = true;
            this.downstream.onNext(object0);
            return;
        }
        ((d)this.get()).cancel();
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        SubscriptionHelper.deferredSetOnce(this, this.missedRequested, d0);
    }

    @Override  // oe.d
    public void request(long v) {
        SubscriptionHelper.deferredRequest(this, this.missedRequested, v);
    }
}

