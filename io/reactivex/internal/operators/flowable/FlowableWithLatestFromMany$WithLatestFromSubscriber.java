package io.reactivex.internal.operators.flowable;

import A7.o;
import C7.a;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.i;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import oe.b;
import oe.c;
import oe.d;

final class FlowableWithLatestFromMany.WithLatestFromSubscriber extends AtomicInteger implements a, d {
    final o combiner;
    volatile boolean done;
    final c downstream;
    final AtomicThrowable error;
    final AtomicLong requested;
    private static final long serialVersionUID = 0x15E3C5E57E438349L;
    final FlowableWithLatestFromMany.WithLatestInnerSubscriber[] subscribers;
    final AtomicReference upstream;
    final AtomicReferenceArray values;

    public FlowableWithLatestFromMany.WithLatestFromSubscriber(c c0, o o0, int v) {
        super();
        this.downstream = c0;
        this.combiner = o0;
        FlowableWithLatestFromMany.WithLatestInnerSubscriber[] arr_flowableWithLatestFromMany$WithLatestInnerSubscriber = new FlowableWithLatestFromMany.WithLatestInnerSubscriber[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_flowableWithLatestFromMany$WithLatestInnerSubscriber[v1] = new FlowableWithLatestFromMany.WithLatestInnerSubscriber(this, v1);
        }
        this.subscribers = arr_flowableWithLatestFromMany$WithLatestInnerSubscriber;
        this.values = new AtomicReferenceArray(v);
        this.upstream = new AtomicReference();
        this.requested = new AtomicLong();
        this.error = new AtomicThrowable();
    }

    @Override  // oe.d
    public void cancel() {
        SubscriptionHelper.cancel(this.upstream);
        FlowableWithLatestFromMany.WithLatestInnerSubscriber[] arr_flowableWithLatestFromMany$WithLatestInnerSubscriber = this.subscribers;
        for(int v = 0; v < arr_flowableWithLatestFromMany$WithLatestInnerSubscriber.length; ++v) {
            arr_flowableWithLatestFromMany$WithLatestInnerSubscriber[v].dispose();
        }
    }

    public void cancelAllBut(int v) {
        FlowableWithLatestFromMany.WithLatestInnerSubscriber[] arr_flowableWithLatestFromMany$WithLatestInnerSubscriber = this.subscribers;
        for(int v1 = 0; v1 < arr_flowableWithLatestFromMany$WithLatestInnerSubscriber.length; ++v1) {
            if(v1 != v) {
                arr_flowableWithLatestFromMany$WithLatestInnerSubscriber[v1].dispose();
            }
        }
    }

    public void innerComplete(int v, boolean z) {
        if(!z) {
            this.done = true;
            SubscriptionHelper.cancel(this.upstream);
            this.cancelAllBut(v);
            i.onComplete(this.downstream, this, this.error);
        }
    }

    public void innerError(int v, Throwable throwable0) {
        this.done = true;
        SubscriptionHelper.cancel(this.upstream);
        this.cancelAllBut(v);
        i.onError(this.downstream, throwable0, this, this.error);
    }

    public void innerNext(int v, Object object0) {
        this.values.set(v, object0);
    }

    @Override  // C7.a
    public void onComplete() {
        if(!this.done) {
            this.done = true;
            this.cancelAllBut(-1);
            i.onComplete(this.downstream, this, this.error);
        }
    }

    @Override  // C7.a
    public void onError(Throwable throwable0) {
        if(this.done) {
            F7.a.onError(throwable0);
            return;
        }
        this.done = true;
        this.cancelAllBut(-1);
        i.onError(this.downstream, throwable0, this, this.error);
    }

    @Override  // C7.a
    public void onNext(Object object0) {
        if(!this.tryOnNext(object0) && !this.done) {
            ((d)this.upstream.get()).request(1L);
        }
    }

    @Override  // C7.a
    public void onSubscribe(d d0) {
        SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, d0);
    }

    @Override  // oe.d
    public void request(long v) {
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, v);
    }

    public void subscribe(b[] arr_b, int v) {
        FlowableWithLatestFromMany.WithLatestInnerSubscriber[] arr_flowableWithLatestFromMany$WithLatestInnerSubscriber = this.subscribers;
        AtomicReference atomicReference0 = this.upstream;
        for(int v1 = 0; v1 < v && atomicReference0.get() != SubscriptionHelper.CANCELLED; ++v1) {
            arr_b[v1].subscribe(arr_flowableWithLatestFromMany$WithLatestInnerSubscriber[v1]);
        }
    }

    @Override  // C7.a
    public boolean tryOnNext(Object object0) {
        Object object2;
        if(this.done) {
            return false;
        }
        AtomicReferenceArray atomicReferenceArray0 = this.values;
        int v = atomicReferenceArray0.length();
        Object[] arr_object = new Object[v + 1];
        arr_object[0] = object0;
        int v1 = 0;
        while(v1 < v) {
            Object object1 = atomicReferenceArray0.get(v1);
            if(object1 == null) {
                return false;
            }
            ++v1;
            arr_object[v1] = object1;
        }
        try {
            object2 = N.requireNonNull(this.combiner.apply(arr_object), "The combiner returned a null value");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.cancel();
            this.onError(throwable0);
            return false;
        }
        i.onNext(this.downstream, object2, this, this.error);
        return true;
    }
}

