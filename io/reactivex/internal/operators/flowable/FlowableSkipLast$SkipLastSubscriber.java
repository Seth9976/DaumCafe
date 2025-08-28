package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayDeque;
import oe.c;
import oe.d;
import v7.o;

final class FlowableSkipLast.SkipLastSubscriber extends ArrayDeque implements d, o {
    final c downstream;
    private static final long serialVersionUID = 0xCB291257BC42536BL;
    final int skip;
    d upstream;

    public FlowableSkipLast.SkipLastSubscriber(c c0, int v) {
        super(v);
        this.downstream = c0;
        this.skip = v;
    }

    @Override  // oe.d
    public void cancel() {
        this.upstream.cancel();
    }

    @Override  // v7.o
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.skip == this.size()) {
            Object object1 = this.poll();
            this.downstream.onNext(object1);
        }
        else {
            this.upstream.request(1L);
        }
        this.offer(object0);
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

