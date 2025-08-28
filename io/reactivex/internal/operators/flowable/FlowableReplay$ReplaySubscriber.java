package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;

final class FlowableReplay.ReplaySubscriber extends AtomicReference implements b, o {
    static final FlowableReplay.InnerSubscription[] EMPTY = null;
    static final FlowableReplay.InnerSubscription[] TERMINATED = null;
    final H2 buffer;
    boolean done;
    final AtomicInteger management;
    long maxChildRequested;
    long maxUpstreamRequested;
    private static final long serialVersionUID = 7224554242710036740L;
    final AtomicBoolean shouldConnect;
    final AtomicReference subscribers;

    static {
        FlowableReplay.ReplaySubscriber.EMPTY = new FlowableReplay.InnerSubscription[0];
        FlowableReplay.ReplaySubscriber.TERMINATED = new FlowableReplay.InnerSubscription[0];
    }

    public FlowableReplay.ReplaySubscriber(H2 h20) {
        super();
        this.buffer = h20;
        this.management = new AtomicInteger();
        this.subscribers = new AtomicReference(FlowableReplay.ReplaySubscriber.EMPTY);
        this.shouldConnect = new AtomicBoolean();
    }

    public boolean add(FlowableReplay.InnerSubscription flowableReplay$InnerSubscription0) {
        flowableReplay$InnerSubscription0.getClass();
        while(true) {
            FlowableReplay.InnerSubscription[] arr_flowableReplay$InnerSubscription = (FlowableReplay.InnerSubscription[])this.subscribers.get();
            if(arr_flowableReplay$InnerSubscription == FlowableReplay.ReplaySubscriber.TERMINATED) {
                return false;
            }
            FlowableReplay.InnerSubscription[] arr_flowableReplay$InnerSubscription1 = new FlowableReplay.InnerSubscription[arr_flowableReplay$InnerSubscription.length + 1];
            System.arraycopy(arr_flowableReplay$InnerSubscription, 0, arr_flowableReplay$InnerSubscription1, 0, arr_flowableReplay$InnerSubscription.length);
            arr_flowableReplay$InnerSubscription1[arr_flowableReplay$InnerSubscription.length] = flowableReplay$InnerSubscription0;
            AtomicReference atomicReference0 = this.subscribers;
            do {
                if(atomicReference0.compareAndSet(arr_flowableReplay$InnerSubscription, arr_flowableReplay$InnerSubscription1)) {
                    return true;
                }
            }
            while(atomicReference0.get() == arr_flowableReplay$InnerSubscription);
        }
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.subscribers.set(FlowableReplay.ReplaySubscriber.TERMINATED);
        SubscriptionHelper.cancel(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.subscribers.get() == FlowableReplay.ReplaySubscriber.TERMINATED;
    }

    public void manageRequests() {
        if(this.management.getAndIncrement() != 0) {
            return;
        }
        int v = 1;
        do {
            if(this.isDisposed()) {
                return;
            }
            FlowableReplay.InnerSubscription[] arr_flowableReplay$InnerSubscription = (FlowableReplay.InnerSubscription[])this.subscribers.get();
            long v1 = this.maxChildRequested;
            long v3 = v1;
            for(int v2 = 0; v2 < arr_flowableReplay$InnerSubscription.length; ++v2) {
                v3 = Math.max(v3, arr_flowableReplay$InnerSubscription[v2].totalRequested.get());
            }
            long v4 = this.maxUpstreamRequested;
            d d0 = (d)this.get();
            long v5 = v3 - v1;
            if(v5 != 0L) {
                this.maxChildRequested = v3;
                if(d0 == null) {
                    this.maxUpstreamRequested = v4 + v5 >= 0L ? v4 + v5 : 0x7FFFFFFFFFFFFFFFL;
                }
                else if(v4 == 0L) {
                    d0.request(v5);
                }
                else {
                    this.maxUpstreamRequested = 0L;
                    d0.request(v4 + v5);
                }
            }
            else if(v4 != 0L && d0 != null) {
                this.maxUpstreamRequested = 0L;
                d0.request(v4);
            }
            v = this.management.addAndGet(-v);
        }
        while(v != 0);
    }

    @Override  // v7.o
    public void onComplete() {
        if(!this.done) {
            this.done = true;
            this.buffer.complete();
            FlowableReplay.InnerSubscription[] arr_flowableReplay$InnerSubscription = (FlowableReplay.InnerSubscription[])this.subscribers.getAndSet(FlowableReplay.ReplaySubscriber.TERMINATED);
            for(int v = 0; v < arr_flowableReplay$InnerSubscription.length; ++v) {
                this.buffer.replay(arr_flowableReplay$InnerSubscription[v]);
            }
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(!this.done) {
            this.done = true;
            this.buffer.error(throwable0);
            FlowableReplay.InnerSubscription[] arr_flowableReplay$InnerSubscription = (FlowableReplay.InnerSubscription[])this.subscribers.getAndSet(FlowableReplay.ReplaySubscriber.TERMINATED);
            for(int v = 0; v < arr_flowableReplay$InnerSubscription.length; ++v) {
                this.buffer.replay(arr_flowableReplay$InnerSubscription[v]);
            }
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(!this.done) {
            this.buffer.next(object0);
            FlowableReplay.InnerSubscription[] arr_flowableReplay$InnerSubscription = (FlowableReplay.InnerSubscription[])this.subscribers.get();
            for(int v = 0; v < arr_flowableReplay$InnerSubscription.length; ++v) {
                this.buffer.replay(arr_flowableReplay$InnerSubscription[v]);
            }
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.setOnce(this, d0)) {
            this.manageRequests();
            FlowableReplay.InnerSubscription[] arr_flowableReplay$InnerSubscription = (FlowableReplay.InnerSubscription[])this.subscribers.get();
            for(int v = 0; v < arr_flowableReplay$InnerSubscription.length; ++v) {
                this.buffer.replay(arr_flowableReplay$InnerSubscription[v]);
            }
        }
    }

    public void remove(FlowableReplay.InnerSubscription flowableReplay$InnerSubscription0) {
        FlowableReplay.InnerSubscription[] arr_flowableReplay$InnerSubscription1;
        while(true) {
            FlowableReplay.InnerSubscription[] arr_flowableReplay$InnerSubscription = (FlowableReplay.InnerSubscription[])this.subscribers.get();
            int v = arr_flowableReplay$InnerSubscription.length;
            if(v == 0) {
                return;
            }
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_flowableReplay$InnerSubscription[v1].equals(flowableReplay$InnerSubscription0)) {
                        break;
                    }
                    else {
                        ++v1;
                        continue;
                    }
                }
                v1 = -1;
                break;
            }
            if(v1 < 0) {
                return;
            }
            if(v == 1) {
                arr_flowableReplay$InnerSubscription1 = FlowableReplay.ReplaySubscriber.EMPTY;
            }
            else {
                FlowableReplay.InnerSubscription[] arr_flowableReplay$InnerSubscription2 = new FlowableReplay.InnerSubscription[v - 1];
                System.arraycopy(arr_flowableReplay$InnerSubscription, 0, arr_flowableReplay$InnerSubscription2, 0, v1);
                System.arraycopy(arr_flowableReplay$InnerSubscription, v1 + 1, arr_flowableReplay$InnerSubscription2, v1, v - v1 - 1);
                arr_flowableReplay$InnerSubscription1 = arr_flowableReplay$InnerSubscription2;
            }
            AtomicReference atomicReference0 = this.subscribers;
            do {
                if(atomicReference0.compareAndSet(arr_flowableReplay$InnerSubscription, arr_flowableReplay$InnerSubscription1)) {
                    return;
                }
            }
            while(atomicReference0.get() == arr_flowableReplay$InnerSubscription);
        }
    }
}

