package io.reactivex.internal.operators.parallel;

import C7.a;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.d;
import v7.L;

final class ParallelRunOn.RunOnConditionalSubscriber extends ParallelRunOn.BaseRunOnSubscriber {
    final a downstream;
    private static final long serialVersionUID = 0xEEB976B788F368AL;

    public ParallelRunOn.RunOnConditionalSubscriber(a a0, int v, SpscArrayQueue spscArrayQueue0, L l0) {
        super(v, spscArrayQueue0, l0);
        this.downstream = a0;
    }

    @Override  // io.reactivex.internal.operators.parallel.ParallelRunOn$BaseRunOnSubscriber
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
            d0.request(((long)this.prefetch));
        }
    }

    @Override
    public void run() {
        int v = this.consumed;
        SpscArrayQueue spscArrayQueue0 = this.queue;
        a a0 = this.downstream;
        int v1 = this.limit;
        int v2 = 1;
        while(true) {
            long v3 = this.requested.get();
            long v4 = 0L;
            int v5;
            while((v5 = Long.compare(v4, v3)) != 0) {
                if(this.cancelled) {
                    spscArrayQueue0.clear();
                    return;
                }
                boolean z = this.done;
                if(z) {
                    Throwable throwable0 = this.error;
                    if(throwable0 != null) {
                        spscArrayQueue0.clear();
                        a0.onError(throwable0);
                        this.worker.dispose();
                        return;
                    }
                }
                Object object0 = spscArrayQueue0.poll();
                if(z && object0 == null) {
                    a0.onComplete();
                    this.worker.dispose();
                    return;
                }
                if(object0 == null) {
                    break;
                }
                if(a0.tryOnNext(object0)) {
                    ++v4;
                }
                ++v;
                if(v == v1) {
                    this.upstream.request(((long)v));
                    v = 0;
                }
            }
            if(v5 == 0) {
                if(this.cancelled) {
                    spscArrayQueue0.clear();
                    return;
                }
                if(this.done) {
                    Throwable throwable1 = this.error;
                    if(throwable1 != null) {
                        spscArrayQueue0.clear();
                        a0.onError(throwable1);
                        this.worker.dispose();
                        return;
                    }
                    if(spscArrayQueue0.isEmpty()) {
                        a0.onComplete();
                        this.worker.dispose();
                        return;
                    }
                }
            }
            if(v4 != 0L && v3 != 0x7FFFFFFFFFFFFFFFL) {
                this.requested.addAndGet(-v4);
            }
            int v6 = this.get();
            if(v6 == v2) {
                this.consumed = v;
                v2 = this.addAndGet(-v2);
                if(v2 != 0) {
                    continue;
                }
                return;
            }
            v2 = v6;
        }
    }
}

