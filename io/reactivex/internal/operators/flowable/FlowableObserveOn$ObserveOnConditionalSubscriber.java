package io.reactivex.internal.operators.flowable;

import C7.a;
import C7.l;
import C7.o;
import io.reactivex.exceptions.c;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.d;
import v7.L;

final class FlowableObserveOn.ObserveOnConditionalSubscriber extends FlowableObserveOn.BaseObserveOnSubscriber {
    long consumed;
    final a downstream;
    private static final long serialVersionUID = 0x8F22A8B85FEB275L;

    public FlowableObserveOn.ObserveOnConditionalSubscriber(a a0, L l0, boolean z, int v) {
        super(l0, z, v);
        this.downstream = a0;
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            if(d0 instanceof l) {
                int v = ((l)d0).requestFusion(7);
                if(v == 1) {
                    this.sourceMode = 1;
                    this.queue = (l)d0;
                    this.done = true;
                    this.downstream.onSubscribe(this);
                    return;
                }
                if(v == 2) {
                    this.sourceMode = 2;
                    this.queue = (l)d0;
                    this.downstream.onSubscribe(this);
                    d0.request(((long)this.prefetch));
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.prefetch);
            this.downstream.onSubscribe(this);
            d0.request(((long)this.prefetch));
        }
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
    public Object poll() {
        Object object0 = this.queue.poll();
        if(object0 != null && this.sourceMode != 1) {
            long v = this.consumed + 1L;
            if(v == ((long)this.limit)) {
                this.consumed = 0L;
                this.upstream.request(v);
                return object0;
            }
            this.consumed = v;
        }
        return object0;
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
    public void runAsync() {
        a a0 = this.downstream;
        o o0 = this.queue;
        long v = this.produced;
        long v1 = this.consumed;
        int v2 = 1;
        while(true) {
            long v3 = this.requested.get();
            int v4;
            while((v4 = Long.compare(v, v3)) != 0) {
                try {
                    boolean z = this.done;
                    Object object0 = o0.poll();
                }
                catch(Throwable throwable0) {
                    c.throwIfFatal(throwable0);
                    this.cancelled = true;
                    this.upstream.cancel();
                    o0.clear();
                    a0.onError(throwable0);
                    this.worker.dispose();
                    return;
                }
                if(this.checkTerminated(z, object0 == null, a0)) {
                    return;
                }
                if(object0 == null) {
                    break;
                }
                if(a0.tryOnNext(object0)) {
                    ++v;
                }
                ++v1;
                if(v1 == ((long)this.limit)) {
                    this.upstream.request(v1);
                    v1 = 0L;
                }
            }
            if(v4 == 0 && this.checkTerminated(this.done, o0.isEmpty(), a0)) {
                return;
            }
            int v5 = this.get();
            if(v2 == v5) {
                this.produced = v;
                this.consumed = v1;
                v2 = this.addAndGet(-v2);
                if(v2 != 0) {
                    continue;
                }
                return;
            }
            v2 = v5;
        }
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
    public void runBackfused() {
        int v = 1;
        do {
            if(this.cancelled) {
                return;
            }
            boolean z = this.done;
            this.downstream.onNext(null);
            if(z) {
                this.cancelled = true;
                Throwable throwable0 = this.error;
                if(throwable0 == null) {
                    this.downstream.onComplete();
                }
                else {
                    this.downstream.onError(throwable0);
                }
                this.worker.dispose();
                return;
            }
            v = this.addAndGet(-v);
        }
        while(v != 0);
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
    public void runSync() {
        a a0 = this.downstream;
        o o0 = this.queue;
        long v = this.produced;
        int v1 = 1;
        while(true) {
            long v2 = this.requested.get();
            while(v != v2) {
                try {
                    Object object0 = o0.poll();
                }
                catch(Throwable throwable0) {
                    c.throwIfFatal(throwable0);
                    this.cancelled = true;
                    this.upstream.cancel();
                    a0.onError(throwable0);
                    this.worker.dispose();
                    return;
                }
                if(this.cancelled) {
                    return;
                }
                if(object0 == null) {
                    this.cancelled = true;
                    a0.onComplete();
                    this.worker.dispose();
                    return;
                }
                if(a0.tryOnNext(object0)) {
                    ++v;
                }
            }
            if(this.cancelled) {
                return;
            }
            if(o0.isEmpty()) {
                this.cancelled = true;
                a0.onComplete();
                this.worker.dispose();
                return;
            }
            int v3 = this.get();
            if(v1 == v3) {
                this.produced = v;
                v1 = this.addAndGet(-v1);
                if(v1 != 0) {
                    continue;
                }
                return;
            }
            v1 = v3;
        }
    }
}

