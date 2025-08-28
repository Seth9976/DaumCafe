package io.reactivex.internal.operators.flowable;

import C7.l;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.j;
import v7.o;

public final class o2 extends j implements b, o {
    public final AtomicInteger c;
    public final AtomicReference d;
    public final int e;
    public final int f;
    public final boolean g;
    public final AtomicReference h;
    public volatile C7.o i;
    public int j;
    public volatile boolean k;
    public Throwable l;
    public int m;
    public static final FlowablePublishMulticast.MulticastSubscription[] n;
    public static final FlowablePublishMulticast.MulticastSubscription[] o;

    static {
        o2.n = new FlowablePublishMulticast.MulticastSubscription[0];
        o2.o = new FlowablePublishMulticast.MulticastSubscription[0];
    }

    public o2(int v, boolean z) {
        super();
        this.e = v;
        this.f = v - (v >> 2);
        this.g = z;
        this.c = new AtomicInteger();
        this.h = new AtomicReference();
        this.d = new AtomicReference(o2.n);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        SubscriptionHelper.cancel(this.h);
        if(this.c.getAndIncrement() == 0) {
            C7.o o0 = this.i;
            if(o0 != null) {
                o0.clear();
            }
        }
    }

    public final void e() {
        FlowablePublishMulticast.MulticastSubscription[] arr_flowablePublishMulticast$MulticastSubscription = (FlowablePublishMulticast.MulticastSubscription[])this.d.getAndSet(o2.o);
        for(int v = 0; v < arr_flowablePublishMulticast$MulticastSubscription.length; ++v) {
            FlowablePublishMulticast.MulticastSubscription flowablePublishMulticast$MulticastSubscription0 = arr_flowablePublishMulticast$MulticastSubscription[v];
            if(flowablePublishMulticast$MulticastSubscription0.get() != 0x8000000000000000L) {
                flowablePublishMulticast$MulticastSubscription0.downstream.onComplete();
            }
        }
    }

    public final void f() {
        FlowablePublishMulticast.MulticastSubscription[] arr_flowablePublishMulticast$MulticastSubscription1;
        Object object0;
        AtomicReference atomicReference1;
        if(this.c.getAndIncrement() != 0) {
            return;
        }
        C7.o o0 = this.i;
        int v = this.m;
        int v1 = this.f;
        boolean z = this.j != 1;
        AtomicReference atomicReference0 = this.d;
        FlowablePublishMulticast.MulticastSubscription[] arr_flowablePublishMulticast$MulticastSubscription = (FlowablePublishMulticast.MulticastSubscription[])atomicReference0.get();
        int v2 = 1;
        while(true) {
            int v3 = arr_flowablePublishMulticast$MulticastSubscription.length;
            if(o0 == null || v3 == 0) {
                atomicReference1 = atomicReference0;
            }
            else {
                int v4 = arr_flowablePublishMulticast$MulticastSubscription.length;
                long v5 = 0x7FFFFFFFFFFFFFFFL;
                for(int v6 = 0; v6 < v4; ++v6) {
                    FlowablePublishMulticast.MulticastSubscription flowablePublishMulticast$MulticastSubscription0 = arr_flowablePublishMulticast$MulticastSubscription[v6];
                    long v7 = flowablePublishMulticast$MulticastSubscription0.get() - flowablePublishMulticast$MulticastSubscription0.emitted;
                    if(v7 == 0x8000000000000000L) {
                        --v3;
                    }
                    else if(v5 > v7) {
                        v5 = v7;
                    }
                }
                atomicReference1 = atomicReference0;
                if(v3 == 0) {
                    v5 = 0L;
                }
                do {
                    int v8 = Long.compare(v5, 0L);
                    if(v8 == 0) {
                        goto label_78;
                    }
                    if(this.isDisposed()) {
                        o0.clear();
                        return;
                    }
                    boolean z1 = this.k;
                    if(z1 && !this.g) {
                        Throwable throwable0 = this.l;
                        if(throwable0 != null) {
                            this.g(throwable0);
                            return;
                        }
                    }
                    try {
                        object0 = o0.poll();
                    }
                    catch(Throwable throwable1) {
                        c.throwIfFatal(throwable1);
                        SubscriptionHelper.cancel(this.h);
                        this.g(throwable1);
                        return;
                    }
                    if(z1 && object0 == null) {
                        Throwable throwable2 = this.l;
                        if(throwable2 != null) {
                            this.g(throwable2);
                            return;
                        }
                        this.e();
                        return;
                    }
                    if(object0 == null) {
                        goto label_78;
                    }
                    int v9 = arr_flowablePublishMulticast$MulticastSubscription.length;
                    boolean z2 = false;
                    for(int v10 = 0; v10 < v9; ++v10) {
                        FlowablePublishMulticast.MulticastSubscription flowablePublishMulticast$MulticastSubscription1 = arr_flowablePublishMulticast$MulticastSubscription[v10];
                        long v11 = flowablePublishMulticast$MulticastSubscription1.get();
                        if(v11 == 0x8000000000000000L) {
                            z2 = true;
                        }
                        else {
                            if(v11 != 0x7FFFFFFFFFFFFFFFL) {
                                ++flowablePublishMulticast$MulticastSubscription1.emitted;
                            }
                            flowablePublishMulticast$MulticastSubscription1.downstream.onNext(object0);
                        }
                    }
                    --v5;
                    if(z) {
                        if(v + 1 == v1) {
                            ((d)this.h.get()).request(((long)v1));
                            v = 0;
                        }
                        else {
                            ++v;
                        }
                    }
                    arr_flowablePublishMulticast$MulticastSubscription1 = (FlowablePublishMulticast.MulticastSubscription[])atomicReference1.get();
                }
                while(!z2 && arr_flowablePublishMulticast$MulticastSubscription1 == arr_flowablePublishMulticast$MulticastSubscription);
                arr_flowablePublishMulticast$MulticastSubscription = arr_flowablePublishMulticast$MulticastSubscription1;
                goto label_103;
            label_78:
                if(v8 == 0) {
                    if(this.isDisposed()) {
                        o0.clear();
                        return;
                    }
                    boolean z3 = this.k;
                    if(z3 && !this.g) {
                        Throwable throwable3 = this.l;
                        if(throwable3 != null) {
                            this.g(throwable3);
                            return;
                        }
                    }
                    if(z3 && o0.isEmpty()) {
                        Throwable throwable4 = this.l;
                        if(throwable4 != null) {
                            this.g(throwable4);
                            return;
                        }
                        this.e();
                        return;
                    }
                }
            }
            this.m = v;
            v2 = this.c.addAndGet(-v2);
            if(v2 == 0) {
                return;
            }
            if(o0 == null) {
                o0 = this.i;
            }
            arr_flowablePublishMulticast$MulticastSubscription = (FlowablePublishMulticast.MulticastSubscription[])atomicReference1.get();
        label_103:
            atomicReference0 = atomicReference1;
        }
    }

    public final void g(Throwable throwable0) {
        FlowablePublishMulticast.MulticastSubscription[] arr_flowablePublishMulticast$MulticastSubscription = (FlowablePublishMulticast.MulticastSubscription[])this.d.getAndSet(o2.o);
        for(int v = 0; v < arr_flowablePublishMulticast$MulticastSubscription.length; ++v) {
            FlowablePublishMulticast.MulticastSubscription flowablePublishMulticast$MulticastSubscription0 = arr_flowablePublishMulticast$MulticastSubscription[v];
            if(flowablePublishMulticast$MulticastSubscription0.get() != 0x8000000000000000L) {
                flowablePublishMulticast$MulticastSubscription0.downstream.onError(throwable0);
            }
        }
    }

    public final void h(FlowablePublishMulticast.MulticastSubscription flowablePublishMulticast$MulticastSubscription0) {
        FlowablePublishMulticast.MulticastSubscription[] arr_flowablePublishMulticast$MulticastSubscription1;
        while(true) {
            AtomicReference atomicReference0 = this.d;
            FlowablePublishMulticast.MulticastSubscription[] arr_flowablePublishMulticast$MulticastSubscription = (FlowablePublishMulticast.MulticastSubscription[])atomicReference0.get();
            int v = arr_flowablePublishMulticast$MulticastSubscription.length;
            if(v == 0) {
                return;
            }
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_flowablePublishMulticast$MulticastSubscription[v1] == flowablePublishMulticast$MulticastSubscription0) {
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
                arr_flowablePublishMulticast$MulticastSubscription1 = o2.n;
            }
            else {
                FlowablePublishMulticast.MulticastSubscription[] arr_flowablePublishMulticast$MulticastSubscription2 = new FlowablePublishMulticast.MulticastSubscription[v - 1];
                System.arraycopy(arr_flowablePublishMulticast$MulticastSubscription, 0, arr_flowablePublishMulticast$MulticastSubscription2, 0, v1);
                System.arraycopy(arr_flowablePublishMulticast$MulticastSubscription, v1 + 1, arr_flowablePublishMulticast$MulticastSubscription2, v1, v - v1 - 1);
                arr_flowablePublishMulticast$MulticastSubscription1 = arr_flowablePublishMulticast$MulticastSubscription2;
            }
            do {
                if(atomicReference0.compareAndSet(arr_flowablePublishMulticast$MulticastSubscription, arr_flowablePublishMulticast$MulticastSubscription1)) {
                    return;
                }
            }
            while(atomicReference0.get() == arr_flowablePublishMulticast$MulticastSubscription);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.h.get() == SubscriptionHelper.CANCELLED;
    }

    @Override  // v7.o
    public void onComplete() {
        if(!this.k) {
            this.k = true;
            this.f();
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.k) {
            a.onError(throwable0);
            return;
        }
        this.l = throwable0;
        this.k = true;
        this.f();
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.k) {
            return;
        }
        if(this.j == 0 && !this.i.offer(object0)) {
            ((d)this.h.get()).cancel();
            this.onError(new MissingBackpressureException());
            return;
        }
        this.f();
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.setOnce(this.h, d0)) {
            if(d0 instanceof l) {
                int v = ((l)d0).requestFusion(3);
                if(v == 1) {
                    this.j = 1;
                    this.i = (l)d0;
                    this.k = true;
                    this.f();
                    return;
                }
                if(v == 2) {
                    this.j = 2;
                    this.i = (l)d0;
                    io.reactivex.internal.util.o.request(d0, this.e);
                    return;
                }
            }
            this.i = io.reactivex.internal.util.o.createQueue(this.e);
            io.reactivex.internal.util.o.request(d0, this.e);
        }
    }

    @Override  // v7.j
    public final void subscribeActual(oe.c c0) {
        FlowablePublishMulticast.MulticastSubscription flowablePublishMulticast$MulticastSubscription0 = new FlowablePublishMulticast.MulticastSubscription(c0, this);
        c0.onSubscribe(flowablePublishMulticast$MulticastSubscription0);
        while(true) {
            AtomicReference atomicReference0 = this.d;
            FlowablePublishMulticast.MulticastSubscription[] arr_flowablePublishMulticast$MulticastSubscription = (FlowablePublishMulticast.MulticastSubscription[])atomicReference0.get();
            if(arr_flowablePublishMulticast$MulticastSubscription == o2.o) {
                Throwable throwable0 = this.l;
                if(throwable0 != null) {
                    c0.onError(throwable0);
                    return;
                }
                c0.onComplete();
                return;
            }
            FlowablePublishMulticast.MulticastSubscription[] arr_flowablePublishMulticast$MulticastSubscription1 = new FlowablePublishMulticast.MulticastSubscription[arr_flowablePublishMulticast$MulticastSubscription.length + 1];
            System.arraycopy(arr_flowablePublishMulticast$MulticastSubscription, 0, arr_flowablePublishMulticast$MulticastSubscription1, 0, arr_flowablePublishMulticast$MulticastSubscription.length);
            arr_flowablePublishMulticast$MulticastSubscription1[arr_flowablePublishMulticast$MulticastSubscription.length] = flowablePublishMulticast$MulticastSubscription0;
            do {
                if(atomicReference0.compareAndSet(arr_flowablePublishMulticast$MulticastSubscription, arr_flowablePublishMulticast$MulticastSubscription1)) {
                    if(flowablePublishMulticast$MulticastSubscription0.isCancelled()) {
                        this.h(flowablePublishMulticast$MulticastSubscription0);
                        return;
                    }
                    this.f();
                    return;
                }
            }
            while(atomicReference0.get() == arr_flowablePublishMulticast$MulticastSubscription);
        }
    }
}

