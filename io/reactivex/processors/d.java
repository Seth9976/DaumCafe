package io.reactivex.processors;

import C7.l;
import C7.o;
import F7.a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.b;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.j;

public final class d extends c {
    public final AtomicInteger c;
    public final AtomicReference d;
    public final AtomicReference e;
    public final AtomicBoolean f;
    public final int g;
    public final int h;
    public final boolean i;
    public volatile o j;
    public volatile boolean k;
    public volatile Throwable l;
    public int m;
    public int n;
    public static final MulticastProcessor.MulticastSubscription[] o;
    public static final MulticastProcessor.MulticastSubscription[] p;

    static {
        d.o = new MulticastProcessor.MulticastSubscription[0];
        d.p = new MulticastProcessor.MulticastSubscription[0];
    }

    public d(int v, boolean z) {
        super();
        N.verifyPositive(v, "bufferSize");
        this.g = v;
        this.h = v - (v >> 2);
        this.c = new AtomicInteger();
        this.e = new AtomicReference(d.o);
        this.d = new AtomicReference();
        this.i = z;
        this.f = new AtomicBoolean();
    }

    public static d create() {
        return new d(j.bufferSize(), false);
    }

    public static d create(int v) {
        return new d(v, false);
    }

    public static d create(int v, boolean z) {
        return new d(v, z);
    }

    public static d create(boolean z) {
        return new d(j.bufferSize(), z);
    }

    public final void e() {
        Object object0;
        boolean z;
        MulticastProcessor.MulticastSubscription[] arr_multicastProcessor$MulticastSubscription1;
        if(this.c.getAndIncrement() != 0) {
            return;
        }
        AtomicReference atomicReference0 = this.e;
        int v = this.m;
        int v1 = this.h;
        int v2 = this.n;
        int v3 = 1;
    alab1:
        while(true) {
            o o0 = this.j;
            if(o0 != null) {
                MulticastProcessor.MulticastSubscription[] arr_multicastProcessor$MulticastSubscription = (MulticastProcessor.MulticastSubscription[])atomicReference0.get();
                if(arr_multicastProcessor$MulticastSubscription.length != 0) {
                    int v4 = arr_multicastProcessor$MulticastSubscription.length;
                    long v5 = -1L;
                    for(int v6 = 0; v6 < v4; ++v6) {
                        MulticastProcessor.MulticastSubscription multicastProcessor$MulticastSubscription0 = arr_multicastProcessor$MulticastSubscription[v6];
                        long v7 = multicastProcessor$MulticastSubscription0.get();
                        if(v7 >= 0L) {
                            v5 = v5 == -1L ? v7 - multicastProcessor$MulticastSubscription0.emitted : Math.min(v5, v7 - multicastProcessor$MulticastSubscription0.emitted);
                        }
                    }
                    int v8 = v;
                    while(true) {
                        int v9 = Long.compare(v5, 0L);
                        arr_multicastProcessor$MulticastSubscription1 = d.p;
                        if(v9 <= 0) {
                            break;
                        }
                        MulticastProcessor.MulticastSubscription[] arr_multicastProcessor$MulticastSubscription2 = (MulticastProcessor.MulticastSubscription[])atomicReference0.get();
                        if(arr_multicastProcessor$MulticastSubscription2 == arr_multicastProcessor$MulticastSubscription1) {
                            o0.clear();
                            return;
                        }
                        if(arr_multicastProcessor$MulticastSubscription != arr_multicastProcessor$MulticastSubscription2) {
                            v = v8;
                            continue alab1;
                        }
                        try {
                            z = this.k;
                            object0 = o0.poll();
                        }
                        catch(Throwable throwable0) {
                            io.reactivex.exceptions.c.throwIfFatal(throwable0);
                            SubscriptionHelper.cancel(this.d);
                            this.l = throwable0;
                            this.k = true;
                            object0 = null;
                            z = true;
                        }
                        if(z && object0 == null) {
                            Throwable throwable1 = this.l;
                            if(throwable1 != null) {
                                MulticastProcessor.MulticastSubscription[] arr_multicastProcessor$MulticastSubscription3 = (MulticastProcessor.MulticastSubscription[])atomicReference0.getAndSet(arr_multicastProcessor$MulticastSubscription1);
                                for(int v10 = 0; v10 < arr_multicastProcessor$MulticastSubscription3.length; ++v10) {
                                    arr_multicastProcessor$MulticastSubscription3[v10].onError(throwable1);
                                }
                                return;
                            }
                            MulticastProcessor.MulticastSubscription[] arr_multicastProcessor$MulticastSubscription4 = (MulticastProcessor.MulticastSubscription[])atomicReference0.getAndSet(arr_multicastProcessor$MulticastSubscription1);
                            for(int v11 = 0; v11 < arr_multicastProcessor$MulticastSubscription4.length; ++v11) {
                                arr_multicastProcessor$MulticastSubscription4[v11].onComplete();
                            }
                            return;
                        }
                        if(object0 == null) {
                            break;
                        }
                        int v12 = arr_multicastProcessor$MulticastSubscription.length;
                        for(int v13 = 0; v13 < v12; ++v13) {
                            arr_multicastProcessor$MulticastSubscription[v13].onNext(object0);
                        }
                        --v5;
                        if(v2 == 1) {
                        }
                        else if(v8 + 1 == v1) {
                            ((oe.d)this.d.get()).request(((long)v1));
                            v8 = 0;
                        }
                        else {
                            ++v8;
                        }
                    }
                    if(v9 == 0) {
                        MulticastProcessor.MulticastSubscription[] arr_multicastProcessor$MulticastSubscription5 = (MulticastProcessor.MulticastSubscription[])atomicReference0.get();
                        if(arr_multicastProcessor$MulticastSubscription5 == arr_multicastProcessor$MulticastSubscription1) {
                            o0.clear();
                            return;
                        }
                        if(arr_multicastProcessor$MulticastSubscription != arr_multicastProcessor$MulticastSubscription5) {
                            v = v8;
                            continue;
                        }
                        else if(this.k && o0.isEmpty()) {
                            Throwable throwable2 = this.l;
                            if(throwable2 != null) {
                                MulticastProcessor.MulticastSubscription[] arr_multicastProcessor$MulticastSubscription6 = (MulticastProcessor.MulticastSubscription[])atomicReference0.getAndSet(arr_multicastProcessor$MulticastSubscription1);
                                for(int v14 = 0; v14 < arr_multicastProcessor$MulticastSubscription6.length; ++v14) {
                                    arr_multicastProcessor$MulticastSubscription6[v14].onError(throwable2);
                                }
                                return;
                            }
                            MulticastProcessor.MulticastSubscription[] arr_multicastProcessor$MulticastSubscription7 = (MulticastProcessor.MulticastSubscription[])atomicReference0.getAndSet(arr_multicastProcessor$MulticastSubscription1);
                            for(int v15 = 0; v15 < arr_multicastProcessor$MulticastSubscription7.length; ++v15) {
                                arr_multicastProcessor$MulticastSubscription7[v15].onComplete();
                            }
                            return;
                        }
                    }
                    v = v8;
                }
            }
            this.m = v;
            v3 = this.c.addAndGet(-v3);
            if(v3 == 0) {
                break;
            }
        }
    }

    public final void f(MulticastProcessor.MulticastSubscription multicastProcessor$MulticastSubscription0) {
    alab1:
        while(true) {
            AtomicReference atomicReference0 = this.e;
            MulticastProcessor.MulticastSubscription[] arr_multicastProcessor$MulticastSubscription = (MulticastProcessor.MulticastSubscription[])atomicReference0.get();
            int v = arr_multicastProcessor$MulticastSubscription.length;
            if(v == 0) {
                return;
            }
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_multicastProcessor$MulticastSubscription[v1] == multicastProcessor$MulticastSubscription0) {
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
            if(v1 >= 0) {
                if(v == 1) {
                    if(this.i) {
                        MulticastProcessor.MulticastSubscription[] arr_multicastProcessor$MulticastSubscription1 = d.p;
                        do {
                            if(atomicReference0.compareAndSet(arr_multicastProcessor$MulticastSubscription, arr_multicastProcessor$MulticastSubscription1)) {
                                SubscriptionHelper.cancel(this.d);
                                this.f.set(true);
                                return;
                            }
                        }
                        while(atomicReference0.get() == arr_multicastProcessor$MulticastSubscription);
                        continue;
                    }
                    else {
                        MulticastProcessor.MulticastSubscription[] arr_multicastProcessor$MulticastSubscription2 = d.o;
                        while(true) {
                            if(atomicReference0.compareAndSet(arr_multicastProcessor$MulticastSubscription, arr_multicastProcessor$MulticastSubscription2)) {
                                break alab1;
                            }
                            if(atomicReference0.get() == arr_multicastProcessor$MulticastSubscription) {
                                continue;
                            }
                            continue alab1;
                        }
                    }
                    goto label_26;
                }
                else {
                label_26:
                    MulticastProcessor.MulticastSubscription[] arr_multicastProcessor$MulticastSubscription3 = new MulticastProcessor.MulticastSubscription[v - 1];
                    System.arraycopy(arr_multicastProcessor$MulticastSubscription, 0, arr_multicastProcessor$MulticastSubscription3, 0, v1);
                    System.arraycopy(arr_multicastProcessor$MulticastSubscription, v1 + 1, arr_multicastProcessor$MulticastSubscription3, v1, v - v1 - 1);
                label_29:
                    if(!atomicReference0.compareAndSet(arr_multicastProcessor$MulticastSubscription, arr_multicastProcessor$MulticastSubscription3)) {
                        if(atomicReference0.get() != arr_multicastProcessor$MulticastSubscription) {
                            continue;
                        }
                        if(false) {
                            break;
                        }
                        goto label_29;
                    }
                }
            }
            break;
        }
    }

    // 去混淆评级： 低(20)
    @Override  // io.reactivex.processors.c
    public Throwable getThrowable() {
        return this.f.get() ? this.l : null;
    }

    @Override  // io.reactivex.processors.c
    public boolean hasComplete() {
        return this.f.get() && this.l == null;
    }

    @Override  // io.reactivex.processors.c
    public boolean hasSubscribers() {
        return ((MulticastProcessor.MulticastSubscription[])this.e.get()).length != 0;
    }

    @Override  // io.reactivex.processors.c
    public boolean hasThrowable() {
        return this.f.get() && this.l != null;
    }

    public boolean offer(Object object0) {
        if(this.f.get()) {
            return false;
        }
        N.requireNonNull(object0, "offer called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(this.n == 0 && this.j.offer(object0)) {
            this.e();
            return true;
        }
        return false;
    }

    @Override  // io.reactivex.processors.c
    public void onComplete() {
        if(this.f.compareAndSet(false, true)) {
            this.k = true;
            this.e();
        }
    }

    @Override  // io.reactivex.processors.c
    public void onError(Throwable throwable0) {
        N.requireNonNull(throwable0, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(this.f.compareAndSet(false, true)) {
            this.l = throwable0;
            this.k = true;
            this.e();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // io.reactivex.processors.c
    public void onNext(Object object0) {
        if(this.f.get()) {
            return;
        }
        if(this.n == 0) {
            N.requireNonNull(object0, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            if(!this.j.offer(object0)) {
                SubscriptionHelper.cancel(this.d);
                this.onError(new MissingBackpressureException());
                return;
            }
        }
        this.e();
    }

    @Override  // io.reactivex.processors.c
    public void onSubscribe(oe.d d0) {
        if(SubscriptionHelper.setOnce(this.d, d0)) {
            if(d0 instanceof l) {
                int v = ((l)d0).requestFusion(3);
                if(v == 1) {
                    this.n = 1;
                    this.j = (l)d0;
                    this.k = true;
                    this.e();
                    return;
                }
                if(v == 2) {
                    this.n = 2;
                    this.j = (l)d0;
                    d0.request(((long)this.g));
                    return;
                }
            }
            this.j = new SpscArrayQueue(this.g);
            d0.request(((long)this.g));
        }
    }

    public void start() {
        if(SubscriptionHelper.setOnce(this.d, EmptySubscription.INSTANCE)) {
            this.j = new SpscArrayQueue(this.g);
        }
    }

    public void startUnbounded() {
        if(SubscriptionHelper.setOnce(this.d, EmptySubscription.INSTANCE)) {
            this.j = new b(this.g);
        }
    }

    @Override  // v7.j
    public final void subscribeActual(oe.c c0) {
        MulticastProcessor.MulticastSubscription multicastProcessor$MulticastSubscription0 = new MulticastProcessor.MulticastSubscription(c0, this);
        c0.onSubscribe(multicastProcessor$MulticastSubscription0);
        while(true) {
            AtomicReference atomicReference0 = this.e;
            MulticastProcessor.MulticastSubscription[] arr_multicastProcessor$MulticastSubscription = (MulticastProcessor.MulticastSubscription[])atomicReference0.get();
            if(arr_multicastProcessor$MulticastSubscription == d.p) {
                if(this.f.get() || !this.i) {
                    Throwable throwable0 = this.l;
                    if(throwable0 != null) {
                        c0.onError(throwable0);
                        return;
                    }
                }
                c0.onComplete();
                return;
            }
            MulticastProcessor.MulticastSubscription[] arr_multicastProcessor$MulticastSubscription1 = new MulticastProcessor.MulticastSubscription[arr_multicastProcessor$MulticastSubscription.length + 1];
            System.arraycopy(arr_multicastProcessor$MulticastSubscription, 0, arr_multicastProcessor$MulticastSubscription1, 0, arr_multicastProcessor$MulticastSubscription.length);
            arr_multicastProcessor$MulticastSubscription1[arr_multicastProcessor$MulticastSubscription.length] = multicastProcessor$MulticastSubscription0;
            do {
                if(atomicReference0.compareAndSet(arr_multicastProcessor$MulticastSubscription, arr_multicastProcessor$MulticastSubscription1)) {
                    if(multicastProcessor$MulticastSubscription0.get() == 0x8000000000000000L) {
                        this.f(multicastProcessor$MulticastSubscription0);
                        return;
                    }
                    this.e();
                    return;
                }
            }
            while(atomicReference0.get() == arr_multicastProcessor$MulticastSubscription);
        }
    }
}

