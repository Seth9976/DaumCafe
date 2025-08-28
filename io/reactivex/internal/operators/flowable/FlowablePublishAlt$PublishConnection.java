package io.reactivex.internal.operators.flowable;

import C7.l;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;

final class FlowablePublishAlt.PublishConnection extends AtomicInteger implements b, o {
    static final FlowablePublishAlt.InnerSubscription[] EMPTY = null;
    static final FlowablePublishAlt.InnerSubscription[] TERMINATED = null;
    final int bufferSize;
    final AtomicBoolean connect;
    int consumed;
    final AtomicReference current;
    volatile boolean done;
    Throwable error;
    volatile C7.o queue;
    private static final long serialVersionUID = -1672047311619175801L;
    int sourceMode;
    final AtomicReference subscribers;
    final AtomicReference upstream;

    static {
        FlowablePublishAlt.PublishConnection.EMPTY = new FlowablePublishAlt.InnerSubscription[0];
        FlowablePublishAlt.PublishConnection.TERMINATED = new FlowablePublishAlt.InnerSubscription[0];
    }

    public FlowablePublishAlt.PublishConnection(AtomicReference atomicReference0, int v) {
        super();
        this.current = atomicReference0;
        this.upstream = new AtomicReference();
        this.connect = new AtomicBoolean();
        this.bufferSize = v;
        this.subscribers = new AtomicReference(FlowablePublishAlt.PublishConnection.EMPTY);
    }

    public boolean add(FlowablePublishAlt.InnerSubscription flowablePublishAlt$InnerSubscription0) {
        while(true) {
            FlowablePublishAlt.InnerSubscription[] arr_flowablePublishAlt$InnerSubscription = (FlowablePublishAlt.InnerSubscription[])this.subscribers.get();
            if(arr_flowablePublishAlt$InnerSubscription == FlowablePublishAlt.PublishConnection.TERMINATED) {
                return false;
            }
            FlowablePublishAlt.InnerSubscription[] arr_flowablePublishAlt$InnerSubscription1 = new FlowablePublishAlt.InnerSubscription[arr_flowablePublishAlt$InnerSubscription.length + 1];
            System.arraycopy(arr_flowablePublishAlt$InnerSubscription, 0, arr_flowablePublishAlt$InnerSubscription1, 0, arr_flowablePublishAlt$InnerSubscription.length);
            arr_flowablePublishAlt$InnerSubscription1[arr_flowablePublishAlt$InnerSubscription.length] = flowablePublishAlt$InnerSubscription0;
            AtomicReference atomicReference0 = this.subscribers;
            do {
                if(atomicReference0.compareAndSet(arr_flowablePublishAlt$InnerSubscription, arr_flowablePublishAlt$InnerSubscription1)) {
                    return true;
                }
            }
            while(atomicReference0.get() == arr_flowablePublishAlt$InnerSubscription);
        }
    }

    public boolean checkTerminated(boolean z, boolean z1) {
        if(z && z1) {
            Throwable throwable0 = this.error;
            if(throwable0 != null) {
                this.signalError(throwable0);
                return true;
            }
            FlowablePublishAlt.InnerSubscription[] arr_flowablePublishAlt$InnerSubscription = (FlowablePublishAlt.InnerSubscription[])this.subscribers.getAndSet(FlowablePublishAlt.PublishConnection.TERMINATED);
            for(int v = 0; v < arr_flowablePublishAlt$InnerSubscription.length; ++v) {
                FlowablePublishAlt.InnerSubscription flowablePublishAlt$InnerSubscription0 = arr_flowablePublishAlt$InnerSubscription[v];
                if(!flowablePublishAlt$InnerSubscription0.isCancelled()) {
                    flowablePublishAlt$InnerSubscription0.downstream.onComplete();
                }
            }
            return true;
        }
        return false;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.subscribers.getAndSet(FlowablePublishAlt.PublishConnection.TERMINATED);
        AtomicReference atomicReference0 = this.current;
        while(!atomicReference0.compareAndSet(this, null) && atomicReference0.get() == this) {
        }
        SubscriptionHelper.cancel(this.upstream);
    }

    public void drain() {
        Object object0;
        if(this.getAndIncrement() != 0) {
            return;
        }
        int v = this.bufferSize - (this.bufferSize >> 2);
        boolean z = this.sourceMode != 1;
        int v1 = 1;
        C7.o o0 = this.queue;
        int v2 = this.consumed;
    alab1:
        while(true) {
            if(o0 != null) {
                FlowablePublishAlt.InnerSubscription[] arr_flowablePublishAlt$InnerSubscription = (FlowablePublishAlt.InnerSubscription[])this.subscribers.get();
                long v3 = 0x7FFFFFFFFFFFFFFFL;
                boolean z1 = false;
                for(int v4 = 0; v4 < arr_flowablePublishAlt$InnerSubscription.length; ++v4) {
                    FlowablePublishAlt.InnerSubscription flowablePublishAlt$InnerSubscription0 = arr_flowablePublishAlt$InnerSubscription[v4];
                    long v5 = flowablePublishAlt$InnerSubscription0.get();
                    if(v5 != 0x8000000000000000L) {
                        v3 = Math.min(v5 - flowablePublishAlt$InnerSubscription0.emitted, v3);
                        z1 = true;
                    }
                }
                if(!z1) {
                    v3 = 0L;
                }
                while(v3 != 0L) {
                    try {
                        boolean z2 = this.done;
                        object0 = o0.poll();
                    }
                    catch(Throwable throwable0) {
                        c.throwIfFatal(throwable0);
                        ((d)this.upstream.get()).cancel();
                        o0.clear();
                        this.done = true;
                        this.signalError(throwable0);
                        return;
                    }
                    if(this.checkTerminated(z2, object0 == null)) {
                        return;
                    }
                    if(object0 == null) {
                        break;
                    }
                    int v6 = arr_flowablePublishAlt$InnerSubscription.length;
                    for(int v7 = 0; v7 < v6; ++v7) {
                        FlowablePublishAlt.InnerSubscription flowablePublishAlt$InnerSubscription1 = arr_flowablePublishAlt$InnerSubscription[v7];
                        if(!flowablePublishAlt$InnerSubscription1.isCancelled()) {
                            flowablePublishAlt$InnerSubscription1.downstream.onNext(object0);
                            ++flowablePublishAlt$InnerSubscription1.emitted;
                        }
                    }
                    if(z) {
                        if(v2 + 1 == v) {
                            ((d)this.upstream.get()).request(((long)v));
                            v2 = 0;
                        }
                        else {
                            ++v2;
                        }
                    }
                    --v3;
                    if(arr_flowablePublishAlt$InnerSubscription != this.subscribers.get()) {
                        continue alab1;
                    }
                }
                if(this.checkTerminated(this.done, o0.isEmpty())) {
                    return;
                }
            }
            this.consumed = v2;
            v1 = this.addAndGet(-v1);
            if(v1 == 0) {
                return;
            }
            if(o0 == null) {
                o0 = this.queue;
            }
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.subscribers.get() == FlowablePublishAlt.PublishConnection.TERMINATED;
    }

    @Override  // v7.o
    public void onComplete() {
        this.done = true;
        this.drain();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.done) {
            a.onError(throwable0);
            return;
        }
        this.error = throwable0;
        this.done = true;
        this.drain();
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.sourceMode == 0 && !this.queue.offer(object0)) {
            this.onError(new MissingBackpressureException("Prefetch queue is full?!"));
            return;
        }
        this.drain();
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.setOnce(this.upstream, d0)) {
            if(d0 instanceof l) {
                int v = ((l)d0).requestFusion(7);
                if(v == 1) {
                    this.sourceMode = 1;
                    this.queue = (l)d0;
                    this.done = true;
                    this.drain();
                    return;
                }
                if(v == 2) {
                    this.sourceMode = 2;
                    this.queue = (l)d0;
                    d0.request(((long)this.bufferSize));
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.bufferSize);
            d0.request(((long)this.bufferSize));
        }
    }

    public void remove(FlowablePublishAlt.InnerSubscription flowablePublishAlt$InnerSubscription0) {
        FlowablePublishAlt.InnerSubscription[] arr_flowablePublishAlt$InnerSubscription1;
        while(true) {
            FlowablePublishAlt.InnerSubscription[] arr_flowablePublishAlt$InnerSubscription = (FlowablePublishAlt.InnerSubscription[])this.subscribers.get();
            int v = arr_flowablePublishAlt$InnerSubscription.length;
            if(v == 0) {
                break;
            }
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_flowablePublishAlt$InnerSubscription[v1] == flowablePublishAlt$InnerSubscription0) {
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
                arr_flowablePublishAlt$InnerSubscription1 = FlowablePublishAlt.PublishConnection.EMPTY;
            }
            else {
                FlowablePublishAlt.InnerSubscription[] arr_flowablePublishAlt$InnerSubscription2 = new FlowablePublishAlt.InnerSubscription[v - 1];
                System.arraycopy(arr_flowablePublishAlt$InnerSubscription, 0, arr_flowablePublishAlt$InnerSubscription2, 0, v1);
                System.arraycopy(arr_flowablePublishAlt$InnerSubscription, v1 + 1, arr_flowablePublishAlt$InnerSubscription2, v1, v - v1 - 1);
                arr_flowablePublishAlt$InnerSubscription1 = arr_flowablePublishAlt$InnerSubscription2;
            }
            AtomicReference atomicReference0 = this.subscribers;
        label_20:
            if(atomicReference0.compareAndSet(arr_flowablePublishAlt$InnerSubscription, arr_flowablePublishAlt$InnerSubscription1)) {
                break;
            }
            if(atomicReference0.get() != arr_flowablePublishAlt$InnerSubscription) {
                continue;
            }
            if(false) {
                break;
            }
            goto label_20;
        }
    }

    public void signalError(Throwable throwable0) {
        FlowablePublishAlt.InnerSubscription[] arr_flowablePublishAlt$InnerSubscription = (FlowablePublishAlt.InnerSubscription[])this.subscribers.getAndSet(FlowablePublishAlt.PublishConnection.TERMINATED);
        for(int v = 0; v < arr_flowablePublishAlt$InnerSubscription.length; ++v) {
            FlowablePublishAlt.InnerSubscription flowablePublishAlt$InnerSubscription0 = arr_flowablePublishAlt$InnerSubscription[v];
            if(!flowablePublishAlt$InnerSubscription0.isCancelled()) {
                flowablePublishAlt$InnerSubscription0.downstream.onError(throwable0);
            }
        }
    }
}

