package io.reactivex.internal.operators.flowable;

import C7.l;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;

final class FlowablePublish.PublishSubscriber extends AtomicInteger implements b, o {
    static final FlowablePublish.InnerSubscriber[] EMPTY = null;
    static final FlowablePublish.InnerSubscriber[] TERMINATED = null;
    final int bufferSize;
    final AtomicReference current;
    volatile C7.o queue;
    private static final long serialVersionUID = 0xFD3139E75B872482L;
    final AtomicBoolean shouldConnect;
    int sourceMode;
    final AtomicReference subscribers;
    volatile Object terminalEvent;
    final AtomicReference upstream;

    static {
        FlowablePublish.PublishSubscriber.EMPTY = new FlowablePublish.InnerSubscriber[0];
        FlowablePublish.PublishSubscriber.TERMINATED = new FlowablePublish.InnerSubscriber[0];
    }

    public FlowablePublish.PublishSubscriber(AtomicReference atomicReference0, int v) {
        super();
        this.upstream = new AtomicReference();
        this.subscribers = new AtomicReference(FlowablePublish.PublishSubscriber.EMPTY);
        this.current = atomicReference0;
        this.shouldConnect = new AtomicBoolean();
        this.bufferSize = v;
    }

    public boolean add(FlowablePublish.InnerSubscriber flowablePublish$InnerSubscriber0) {
        while(true) {
            FlowablePublish.InnerSubscriber[] arr_flowablePublish$InnerSubscriber = (FlowablePublish.InnerSubscriber[])this.subscribers.get();
            if(arr_flowablePublish$InnerSubscriber == FlowablePublish.PublishSubscriber.TERMINATED) {
                return false;
            }
            FlowablePublish.InnerSubscriber[] arr_flowablePublish$InnerSubscriber1 = new FlowablePublish.InnerSubscriber[arr_flowablePublish$InnerSubscriber.length + 1];
            System.arraycopy(arr_flowablePublish$InnerSubscriber, 0, arr_flowablePublish$InnerSubscriber1, 0, arr_flowablePublish$InnerSubscriber.length);
            arr_flowablePublish$InnerSubscriber1[arr_flowablePublish$InnerSubscriber.length] = flowablePublish$InnerSubscriber0;
            AtomicReference atomicReference0 = this.subscribers;
            do {
                if(atomicReference0.compareAndSet(arr_flowablePublish$InnerSubscriber, arr_flowablePublish$InnerSubscriber1)) {
                    return true;
                }
            }
            while(atomicReference0.get() == arr_flowablePublish$InnerSubscriber);
        }
    }

    public boolean checkTerminated(Object object0, boolean z) {
        int v = 0;
        if(object0 != null) {
            if(!NotificationLite.isComplete(object0)) {
                Throwable throwable0 = NotificationLite.getError(object0);
                AtomicReference atomicReference1 = this.current;
                while(!atomicReference1.compareAndSet(this, null) && atomicReference1.get() == this) {
                }
                FlowablePublish.InnerSubscriber[] arr_flowablePublish$InnerSubscriber1 = (FlowablePublish.InnerSubscriber[])this.subscribers.getAndSet(FlowablePublish.PublishSubscriber.TERMINATED);
                if(arr_flowablePublish$InnerSubscriber1.length != 0) {
                    while(v < arr_flowablePublish$InnerSubscriber1.length) {
                        arr_flowablePublish$InnerSubscriber1[v].child.onError(throwable0);
                        ++v;
                    }
                    return true;
                }
                a.onError(throwable0);
                return true;
            }
            else if(z) {
                AtomicReference atomicReference0 = this.current;
                while(!atomicReference0.compareAndSet(this, null) && atomicReference0.get() == this) {
                }
                FlowablePublish.InnerSubscriber[] arr_flowablePublish$InnerSubscriber = (FlowablePublish.InnerSubscriber[])this.subscribers.getAndSet(FlowablePublish.PublishSubscriber.TERMINATED);
                while(v < arr_flowablePublish$InnerSubscriber.length) {
                    arr_flowablePublish$InnerSubscriber[v].child.onComplete();
                    ++v;
                }
                return true;
            }
        }
        return false;
    }

    public void dispatch() {
        C7.o o1;
        Object object4;
        Object object3;
        Object object2;
        Object object1;
        if(this.getAndIncrement() != 0) {
            return;
        }
        AtomicReference atomicReference0 = this.subscribers;
        FlowablePublish.InnerSubscriber[] arr_flowablePublish$InnerSubscriber = (FlowablePublish.InnerSubscriber[])atomicReference0.get();
        int v = 1;
    alab1:
        while(true) {
            Object object0 = this.terminalEvent;
            C7.o o0 = this.queue;
            boolean z = o0 == null || o0.isEmpty();
            if(this.checkTerminated(object0, z)) {
                return;
            }
            if(z) {
            label_87:
                v = this.addAndGet(-v);
                if(v == 0) {
                    return;
                }
                arr_flowablePublish$InnerSubscriber = (FlowablePublish.InnerSubscriber[])atomicReference0.get();
            }
            else {
                int v1 = arr_flowablePublish$InnerSubscriber.length;
                int v3 = 0;
                long v4 = 0x7FFFFFFFFFFFFFFFL;
                for(int v2 = 0; v2 < v1; ++v2) {
                    FlowablePublish.InnerSubscriber flowablePublish$InnerSubscriber0 = arr_flowablePublish$InnerSubscriber[v2];
                    long v5 = flowablePublish$InnerSubscriber0.get();
                    if(v5 == 0x8000000000000000L) {
                        ++v3;
                    }
                    else {
                        v4 = Math.min(v4, v5 - flowablePublish$InnerSubscriber0.emitted);
                    }
                }
                if(arr_flowablePublish$InnerSubscriber.length == v3) {
                    try {
                        object1 = this.terminalEvent;
                        object2 = o0.poll();
                    }
                    catch(Throwable throwable0) {
                        c.throwIfFatal(throwable0);
                        ((d)this.upstream.get()).cancel();
                        object1 = NotificationLite.error(throwable0);
                        this.terminalEvent = object1;
                        object2 = null;
                    }
                    if(this.checkTerminated(object1, object2 == null)) {
                        return;
                    }
                    if(this.sourceMode == 1) {
                        continue;
                    }
                    ((d)this.upstream.get()).request(1L);
                }
                else {
                    int v6 = 0;
                    while(((long)v6) < v4) {
                        try {
                            object3 = this.terminalEvent;
                            object4 = o0.poll();
                        }
                        catch(Throwable throwable1) {
                            c.throwIfFatal(throwable1);
                            ((d)this.upstream.get()).cancel();
                            object3 = NotificationLite.error(throwable1);
                            this.terminalEvent = object3;
                            object4 = null;
                        }
                        if(this.checkTerminated(object3, object4 == null)) {
                            return;
                        }
                        if(object4 == null) {
                            z = true;
                            break;
                        }
                        Object object5 = object4;
                        int v7 = arr_flowablePublish$InnerSubscriber.length;
                        int v8 = 0;
                        boolean z1 = false;
                        while(v8 < v7) {
                            FlowablePublish.InnerSubscriber flowablePublish$InnerSubscriber1 = arr_flowablePublish$InnerSubscriber[v8];
                            long v9 = flowablePublish$InnerSubscriber1.get();
                            if(v9 == 0x8000000000000000L) {
                                o1 = o0;
                                z1 = true;
                            }
                            else {
                                if(v9 == 0x7FFFFFFFFFFFFFFFL) {
                                    o1 = o0;
                                }
                                else {
                                    o1 = o0;
                                    ++flowablePublish$InnerSubscriber1.emitted;
                                }
                                flowablePublish$InnerSubscriber1.child.onNext(object5);
                            }
                            ++v8;
                            o0 = o1;
                        }
                        ++v6;
                        FlowablePublish.InnerSubscriber[] arr_flowablePublish$InnerSubscriber1 = (FlowablePublish.InnerSubscriber[])atomicReference0.get();
                        if(z1 || arr_flowablePublish$InnerSubscriber1 != arr_flowablePublish$InnerSubscriber) {
                            if(v6 != 0 && this.sourceMode != 1) {
                                ((d)this.upstream.get()).request(((long)v6));
                            }
                            arr_flowablePublish$InnerSubscriber = arr_flowablePublish$InnerSubscriber1;
                            continue alab1;
                        }
                        z = false;
                    }
                    if(v6 != 0 && this.sourceMode != 1) {
                        ((d)this.upstream.get()).request(((long)v6));
                    }
                    if(v4 == 0L || z) {
                        goto label_87;
                    }
                }
            }
        }
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(this.subscribers.get() != FlowablePublish.PublishSubscriber.TERMINATED && ((FlowablePublish.InnerSubscriber[])this.subscribers.getAndSet(FlowablePublish.PublishSubscriber.TERMINATED)) != FlowablePublish.PublishSubscriber.TERMINATED) {
            AtomicReference atomicReference0 = this.current;
            while(!atomicReference0.compareAndSet(this, null) && atomicReference0.get() == this) {
            }
            SubscriptionHelper.cancel(this.upstream);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.subscribers.get() == FlowablePublish.PublishSubscriber.TERMINATED;
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.terminalEvent == null) {
            this.terminalEvent = NotificationLite.complete();
            this.dispatch();
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.terminalEvent == null) {
            this.terminalEvent = NotificationLite.error(throwable0);
            this.dispatch();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.sourceMode == 0 && !this.queue.offer(object0)) {
            this.onError(new MissingBackpressureException("Prefetch queue is full?!"));
            return;
        }
        this.dispatch();
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.setOnce(this.upstream, d0)) {
            if(d0 instanceof l) {
                int v = ((l)d0).requestFusion(7);
                if(v == 1) {
                    this.sourceMode = 1;
                    this.queue = (l)d0;
                    this.terminalEvent = NotificationLite.complete();
                    this.dispatch();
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

    public void remove(FlowablePublish.InnerSubscriber flowablePublish$InnerSubscriber0) {
        FlowablePublish.InnerSubscriber[] arr_flowablePublish$InnerSubscriber1;
        while(true) {
            FlowablePublish.InnerSubscriber[] arr_flowablePublish$InnerSubscriber = (FlowablePublish.InnerSubscriber[])this.subscribers.get();
            int v = arr_flowablePublish$InnerSubscriber.length;
            if(v == 0) {
                break;
            }
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_flowablePublish$InnerSubscriber[v1].equals(flowablePublish$InnerSubscriber0)) {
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
                arr_flowablePublish$InnerSubscriber1 = FlowablePublish.PublishSubscriber.EMPTY;
            }
            else {
                FlowablePublish.InnerSubscriber[] arr_flowablePublish$InnerSubscriber2 = new FlowablePublish.InnerSubscriber[v - 1];
                System.arraycopy(arr_flowablePublish$InnerSubscriber, 0, arr_flowablePublish$InnerSubscriber2, 0, v1);
                System.arraycopy(arr_flowablePublish$InnerSubscriber, v1 + 1, arr_flowablePublish$InnerSubscriber2, v1, v - v1 - 1);
                arr_flowablePublish$InnerSubscriber1 = arr_flowablePublish$InnerSubscriber2;
            }
            AtomicReference atomicReference0 = this.subscribers;
        label_20:
            if(atomicReference0.compareAndSet(arr_flowablePublish$InnerSubscriber, arr_flowablePublish$InnerSubscriber1)) {
                break;
            }
            if(atomicReference0.get() != arr_flowablePublish$InnerSubscriber) {
                continue;
            }
            if(false) {
                break;
            }
            goto label_20;
        }
    }
}

