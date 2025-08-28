package io.reactivex.processors;

import F7.a;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.internal.util.h;
import java.lang.reflect.Array;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import oe.d;

public final class b extends c {
    public final AtomicReference c;
    public final Lock d;
    public final Lock e;
    public final AtomicReference f;
    public final AtomicReference g;
    public long h;
    public static final Object[] i;
    public static final BehaviorProcessor.BehaviorSubscription[] j;
    public static final BehaviorProcessor.BehaviorSubscription[] k;

    static {
        b.i = new Object[0];
        b.j = new BehaviorProcessor.BehaviorSubscription[0];
        b.k = new BehaviorProcessor.BehaviorSubscription[0];
    }

    public b() {
        super();
        this.f = new AtomicReference();
        ReentrantReadWriteLock reentrantReadWriteLock0 = new ReentrantReadWriteLock();
        this.d = reentrantReadWriteLock0.readLock();
        this.e = reentrantReadWriteLock0.writeLock();
        this.c = new AtomicReference(b.j);
        this.g = new AtomicReference();
    }

    public static b create() {
        return new b();
    }

    public static b createDefault(Object object0) {
        N.requireNonNull(object0, "defaultValue is null");
        b b0 = new b();
        Object object1 = N.requireNonNull(object0, "defaultValue is null");
        b0.f.lazySet(object1);
        return b0;
    }

    public final void e(BehaviorProcessor.BehaviorSubscription behaviorProcessor$BehaviorSubscription0) {
        BehaviorProcessor.BehaviorSubscription[] arr_behaviorProcessor$BehaviorSubscription1;
        while(true) {
            AtomicReference atomicReference0 = this.c;
            BehaviorProcessor.BehaviorSubscription[] arr_behaviorProcessor$BehaviorSubscription = (BehaviorProcessor.BehaviorSubscription[])atomicReference0.get();
            int v = arr_behaviorProcessor$BehaviorSubscription.length;
            if(v == 0) {
                return;
            }
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_behaviorProcessor$BehaviorSubscription[v1] == behaviorProcessor$BehaviorSubscription0) {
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
                arr_behaviorProcessor$BehaviorSubscription1 = b.j;
            }
            else {
                BehaviorProcessor.BehaviorSubscription[] arr_behaviorProcessor$BehaviorSubscription2 = new BehaviorProcessor.BehaviorSubscription[v - 1];
                System.arraycopy(arr_behaviorProcessor$BehaviorSubscription, 0, arr_behaviorProcessor$BehaviorSubscription2, 0, v1);
                System.arraycopy(arr_behaviorProcessor$BehaviorSubscription, v1 + 1, arr_behaviorProcessor$BehaviorSubscription2, v1, v - v1 - 1);
                arr_behaviorProcessor$BehaviorSubscription1 = arr_behaviorProcessor$BehaviorSubscription2;
            }
            do {
                if(atomicReference0.compareAndSet(arr_behaviorProcessor$BehaviorSubscription, arr_behaviorProcessor$BehaviorSubscription1)) {
                    return;
                }
            }
            while(atomicReference0.get() == arr_behaviorProcessor$BehaviorSubscription);
        }
    }

    public final void f(Object object0) {
        this.e.lock();
        ++this.h;
        this.f.lazySet(object0);
        this.e.unlock();
    }

    @Override  // io.reactivex.processors.c
    public Throwable getThrowable() {
        Object object0 = this.f.get();
        return NotificationLite.isError(object0) ? NotificationLite.getError(object0) : null;
    }

    public Object getValue() {
        Object object0 = this.f.get();
        return NotificationLite.isComplete(object0) || NotificationLite.isError(object0) ? null : object0;
    }

    @Deprecated
    public Object[] getValues() {
        Object[] arr_object = this.getValues(b.i);
        return arr_object == b.i ? new Object[0] : arr_object;
    }

    @Deprecated
    public Object[] getValues(Object[] arr_object) {
        Object object0 = this.f.get();
        if(object0 != null && !NotificationLite.isComplete(object0) && !NotificationLite.isError(object0)) {
            if(arr_object.length == 0) {
                arr_object = (Object[])Array.newInstance(arr_object.getClass().getComponentType(), 1);
                arr_object[0] = object0;
            }
            else {
                arr_object[0] = object0;
                if(arr_object.length != 1) {
                    arr_object[1] = null;
                    return arr_object;
                }
            }
            return arr_object;
        }
        if(arr_object.length != 0) {
            arr_object[0] = null;
        }
        return arr_object;
    }

    @Override  // io.reactivex.processors.c
    public boolean hasComplete() {
        return NotificationLite.isComplete(this.f.get());
    }

    @Override  // io.reactivex.processors.c
    public boolean hasSubscribers() {
        return ((BehaviorProcessor.BehaviorSubscription[])this.c.get()).length != 0;
    }

    @Override  // io.reactivex.processors.c
    public boolean hasThrowable() {
        return NotificationLite.isError(this.f.get());
    }

    public boolean hasValue() {
        Object object0 = this.f.get();
        return object0 != null && !NotificationLite.isComplete(object0) && !NotificationLite.isError(object0);
    }

    public boolean offer(Object object0) {
        if(object0 == null) {
            this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return true;
        }
        BehaviorProcessor.BehaviorSubscription[] arr_behaviorProcessor$BehaviorSubscription = (BehaviorProcessor.BehaviorSubscription[])this.c.get();
        for(int v1 = 0; v1 < arr_behaviorProcessor$BehaviorSubscription.length; ++v1) {
            if(arr_behaviorProcessor$BehaviorSubscription[v1].isFull()) {
                return false;
            }
        }
        this.f(object0);
        for(int v = 0; v < arr_behaviorProcessor$BehaviorSubscription.length; ++v) {
            arr_behaviorProcessor$BehaviorSubscription[v].emitNext(object0, this.h);
        }
        return true;
    }

    @Override  // io.reactivex.processors.c
    public void onComplete() {
        AtomicReference atomicReference0 = this.g;
        Throwable throwable0 = h.TERMINATED;
        do {
            if(atomicReference0.compareAndSet(null, throwable0)) {
                Object object0 = NotificationLite.complete();
                AtomicReference atomicReference1 = this.c;
                BehaviorProcessor.BehaviorSubscription[] arr_behaviorProcessor$BehaviorSubscription = (BehaviorProcessor.BehaviorSubscription[])atomicReference1.get();
                BehaviorProcessor.BehaviorSubscription[] arr_behaviorProcessor$BehaviorSubscription1 = b.k;
                if(arr_behaviorProcessor$BehaviorSubscription != arr_behaviorProcessor$BehaviorSubscription1) {
                    arr_behaviorProcessor$BehaviorSubscription = (BehaviorProcessor.BehaviorSubscription[])atomicReference1.getAndSet(arr_behaviorProcessor$BehaviorSubscription1);
                    if(arr_behaviorProcessor$BehaviorSubscription != arr_behaviorProcessor$BehaviorSubscription1) {
                        this.f(object0);
                    }
                }
                for(int v = 0; v < arr_behaviorProcessor$BehaviorSubscription.length; ++v) {
                    arr_behaviorProcessor$BehaviorSubscription[v].emitNext(object0, this.h);
                }
                return;
            }
        }
        while(atomicReference0.get() == null);
    }

    @Override  // io.reactivex.processors.c
    public void onError(Throwable throwable0) {
        N.requireNonNull(throwable0, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AtomicReference atomicReference0 = this.g;
        do {
            if(atomicReference0.compareAndSet(null, throwable0)) {
                Object object0 = NotificationLite.error(throwable0);
                AtomicReference atomicReference1 = this.c;
                BehaviorProcessor.BehaviorSubscription[] arr_behaviorProcessor$BehaviorSubscription = (BehaviorProcessor.BehaviorSubscription[])atomicReference1.get();
                BehaviorProcessor.BehaviorSubscription[] arr_behaviorProcessor$BehaviorSubscription1 = b.k;
                if(arr_behaviorProcessor$BehaviorSubscription != arr_behaviorProcessor$BehaviorSubscription1) {
                    arr_behaviorProcessor$BehaviorSubscription = (BehaviorProcessor.BehaviorSubscription[])atomicReference1.getAndSet(arr_behaviorProcessor$BehaviorSubscription1);
                    if(arr_behaviorProcessor$BehaviorSubscription != arr_behaviorProcessor$BehaviorSubscription1) {
                        this.f(object0);
                    }
                }
                for(int v = 0; v < arr_behaviorProcessor$BehaviorSubscription.length; ++v) {
                    arr_behaviorProcessor$BehaviorSubscription[v].emitNext(object0, this.h);
                }
                return;
            }
        }
        while(atomicReference0.get() == null);
        a.onError(throwable0);
    }

    @Override  // io.reactivex.processors.c
    public void onNext(Object object0) {
        N.requireNonNull(object0, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(this.g.get() != null) {
            return;
        }
        this.f(object0);
        BehaviorProcessor.BehaviorSubscription[] arr_behaviorProcessor$BehaviorSubscription = (BehaviorProcessor.BehaviorSubscription[])this.c.get();
        for(int v = 0; v < arr_behaviorProcessor$BehaviorSubscription.length; ++v) {
            arr_behaviorProcessor$BehaviorSubscription[v].emitNext(object0, this.h);
        }
    }

    @Override  // io.reactivex.processors.c
    public void onSubscribe(d d0) {
        if(this.g.get() != null) {
            d0.cancel();
            return;
        }
        d0.request(0x7FFFFFFFFFFFFFFFL);
    }

    @Override  // v7.j
    public final void subscribeActual(oe.c c0) {
        BehaviorProcessor.BehaviorSubscription behaviorProcessor$BehaviorSubscription0 = new BehaviorProcessor.BehaviorSubscription(c0, this);
        c0.onSubscribe(behaviorProcessor$BehaviorSubscription0);
        while(true) {
            AtomicReference atomicReference0 = this.c;
            BehaviorProcessor.BehaviorSubscription[] arr_behaviorProcessor$BehaviorSubscription = (BehaviorProcessor.BehaviorSubscription[])atomicReference0.get();
            if(arr_behaviorProcessor$BehaviorSubscription == b.k) {
                Throwable throwable0 = (Throwable)this.g.get();
                if(throwable0 == h.TERMINATED) {
                    c0.onComplete();
                    return;
                }
                c0.onError(throwable0);
                return;
            }
            BehaviorProcessor.BehaviorSubscription[] arr_behaviorProcessor$BehaviorSubscription1 = new BehaviorProcessor.BehaviorSubscription[arr_behaviorProcessor$BehaviorSubscription.length + 1];
            System.arraycopy(arr_behaviorProcessor$BehaviorSubscription, 0, arr_behaviorProcessor$BehaviorSubscription1, 0, arr_behaviorProcessor$BehaviorSubscription.length);
            arr_behaviorProcessor$BehaviorSubscription1[arr_behaviorProcessor$BehaviorSubscription.length] = behaviorProcessor$BehaviorSubscription0;
            do {
                if(atomicReference0.compareAndSet(arr_behaviorProcessor$BehaviorSubscription, arr_behaviorProcessor$BehaviorSubscription1)) {
                    if(behaviorProcessor$BehaviorSubscription0.cancelled) {
                        this.e(behaviorProcessor$BehaviorSubscription0);
                        return;
                    }
                    behaviorProcessor$BehaviorSubscription0.emitFirst();
                    return;
                }
            }
            while(atomicReference0.get() == arr_behaviorProcessor$BehaviorSubscription);
        }
    }
}

