package io.reactivex.internal.operators.flowable;

import C7.l;
import F7.a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;

final class FlowableSwitchMap.SwitchMapInnerSubscriber extends AtomicReference implements o {
    final int bufferSize;
    volatile boolean done;
    int fusionMode;
    final long index;
    final FlowableSwitchMap.SwitchMapSubscriber parent;
    volatile C7.o queue;
    private static final long serialVersionUID = 0x3540C639803A63B9L;

    public FlowableSwitchMap.SwitchMapInnerSubscriber(FlowableSwitchMap.SwitchMapSubscriber flowableSwitchMap$SwitchMapSubscriber0, long v, int v1) {
        super();
        this.parent = flowableSwitchMap$SwitchMapSubscriber0;
        this.index = v;
        this.bufferSize = v1;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    @Override  // v7.o
    public void onComplete() {
        FlowableSwitchMap.SwitchMapSubscriber flowableSwitchMap$SwitchMapSubscriber0 = this.parent;
        if(this.index == flowableSwitchMap$SwitchMapSubscriber0.unique) {
            this.done = true;
            flowableSwitchMap$SwitchMapSubscriber0.drain();
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        FlowableSwitchMap.SwitchMapSubscriber flowableSwitchMap$SwitchMapSubscriber0 = this.parent;
        if(this.index == flowableSwitchMap$SwitchMapSubscriber0.unique && flowableSwitchMap$SwitchMapSubscriber0.error.addThrowable(throwable0)) {
            if(!flowableSwitchMap$SwitchMapSubscriber0.delayErrors) {
                flowableSwitchMap$SwitchMapSubscriber0.upstream.cancel();
                flowableSwitchMap$SwitchMapSubscriber0.done = true;
            }
            this.done = true;
            flowableSwitchMap$SwitchMapSubscriber0.drain();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        FlowableSwitchMap.SwitchMapSubscriber flowableSwitchMap$SwitchMapSubscriber0 = this.parent;
        if(this.index == flowableSwitchMap$SwitchMapSubscriber0.unique) {
            if(this.fusionMode == 0 && !this.queue.offer(object0)) {
                this.onError(new MissingBackpressureException("Queue full?!"));
                return;
            }
            flowableSwitchMap$SwitchMapSubscriber0.drain();
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.setOnce(this, d0)) {
            if(d0 instanceof l) {
                int v = ((l)d0).requestFusion(7);
                if(v == 1) {
                    this.fusionMode = 1;
                    this.queue = (l)d0;
                    this.done = true;
                    this.parent.drain();
                    return;
                }
                if(v == 2) {
                    this.fusionMode = 2;
                    this.queue = (l)d0;
                    d0.request(((long)this.bufferSize));
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.bufferSize);
            d0.request(((long)this.bufferSize));
        }
    }

    public void request(long v) {
        if(this.fusionMode != 1) {
            ((d)this.get()).request(v);
        }
    }
}

