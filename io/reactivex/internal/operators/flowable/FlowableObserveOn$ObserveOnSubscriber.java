package io.reactivex.internal.operators.flowable;

import C7.l;
import C7.o;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.c;
import oe.d;
import v7.L;

final class FlowableObserveOn.ObserveOnSubscriber extends FlowableObserveOn.BaseObserveOnSubscriber {
    final c downstream;
    private static final long serialVersionUID = 0xC0E5681707B5CBE6L;

    public FlowableObserveOn.ObserveOnSubscriber(c c0, L l0, boolean z, int v) {
        super(l0, z, v);
        this.downstream = c0;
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
            long v = this.produced + 1L;
            if(v == ((long)this.limit)) {
                this.produced = 0L;
                this.upstream.request(v);
                return object0;
            }
            this.produced = v;
        }
        return object0;
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
    public void runAsync() {
        Object object0;
        c c0 = this.downstream;
        o o0 = this.queue;
        long v = this.produced;
        int v1 = 1;
        while(true) {
            long v2 = this.requested.get();
            int v3;
            while((v3 = Long.compare(v, v2)) != 0) {
                try {
                    boolean z = this.done;
                    object0 = o0.poll();
                }
                catch(Throwable throwable0) {
                    io.reactivex.exceptions.c.throwIfFatal(throwable0);
                    this.cancelled = true;
                    this.upstream.cancel();
                    o0.clear();
                    c0.onError(throwable0);
                    this.worker.dispose();
                    return;
                }
                if(this.checkTerminated(z, object0 == null, c0)) {
                    return;
                }
                if(object0 == null) {
                    break;
                }
                c0.onNext(object0);
                ++v;
                if(v == ((long)this.limit)) {
                    if(v2 != 0x7FFFFFFFFFFFFFFFL) {
                        v2 = this.requested.addAndGet(-v);
                    }
                    this.upstream.request(v);
                    v = 0L;
                }
            }
            if(v3 == 0 && this.checkTerminated(this.done, o0.isEmpty(), c0)) {
                return;
            }
            int v4 = this.get();
            if(v1 == v4) {
                this.produced = v;
                v1 = this.addAndGet(-v1);
                if(v1 != 0) {
                    continue;
                }
                return;
            }
            v1 = v4;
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
        Object object0;
        c c0 = this.downstream;
        o o0 = this.queue;
        long v = this.produced;
        int v1 = 1;
        while(true) {
            long v2 = this.requested.get();
            while(v != v2) {
                try {
                    object0 = o0.poll();
                }
                catch(Throwable throwable0) {
                    io.reactivex.exceptions.c.throwIfFatal(throwable0);
                    this.cancelled = true;
                    this.upstream.cancel();
                    c0.onError(throwable0);
                    this.worker.dispose();
                    return;
                }
                if(this.cancelled) {
                    return;
                }
                if(object0 == null) {
                    this.cancelled = true;
                    c0.onComplete();
                    this.worker.dispose();
                    return;
                }
                c0.onNext(object0);
                ++v;
            }
            if(this.cancelled) {
                return;
            }
            if(o0.isEmpty()) {
                this.cancelled = true;
                c0.onComplete();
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

