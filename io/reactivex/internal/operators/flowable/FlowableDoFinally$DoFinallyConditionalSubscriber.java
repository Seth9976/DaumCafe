package io.reactivex.internal.operators.flowable;

import C7.a;
import C7.l;
import io.reactivex.exceptions.c;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.d;

final class FlowableDoFinally.DoFinallyConditionalSubscriber extends BasicIntQueueSubscription implements a {
    final a downstream;
    final A7.a onFinally;
    l qs;
    private static final long serialVersionUID = 0x3907BA0B13897E3DL;
    boolean syncFused;
    d upstream;

    public FlowableDoFinally.DoFinallyConditionalSubscriber(a a0, A7.a a1) {
        super();
        this.downstream = a0;
        this.onFinally = a1;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void cancel() {
        this.upstream.cancel();
        this.runFinally();
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void clear() {
        this.qs.clear();
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public boolean isEmpty() {
        return this.qs.isEmpty();
    }

    @Override  // C7.a
    public void onComplete() {
        this.downstream.onComplete();
        this.runFinally();
    }

    @Override  // C7.a
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
        this.runFinally();
    }

    @Override  // C7.a
    public void onNext(Object object0) {
        this.downstream.onNext(object0);
    }

    @Override  // C7.a
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            if(d0 instanceof l) {
                this.qs = (l)d0;
            }
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public Object poll() {
        Object object0 = this.qs.poll();
        if(object0 == null && this.syncFused) {
            this.runFinally();
        }
        return object0;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void request(long v) {
        this.upstream.request(v);
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public int requestFusion(int v) {
        l l0 = this.qs;
        boolean z = false;
        if(l0 != null && (v & 4) == 0) {
            int v1 = l0.requestFusion(v);
            if(v1 != 0) {
                if(v1 == 1) {
                    z = true;
                }
                this.syncFused = z;
            }
            return v1;
        }
        return 0;
    }

    public void runFinally() {
        if(this.compareAndSet(0, 1)) {
            try {
                this.onFinally.run();
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                F7.a.onError(throwable0);
            }
        }
    }

    @Override  // C7.a
    public boolean tryOnNext(Object object0) {
        return this.downstream.tryOnNext(object0);
    }
}

