package io.reactivex.subjects;

import F7.a;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.internal.util.h;
import java.lang.reflect.Array;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import v7.H;

public final class c extends k {
    public final AtomicReference b;
    public final AtomicReference c;
    public final Lock d;
    public final Lock e;
    public final AtomicReference f;
    public long g;
    public static final Object[] h;
    public static final b[] i;
    public static final b[] j;

    static {
        c.h = new Object[0];
        c.i = new b[0];
        c.j = new b[0];
    }

    public c() {
        super();
        ReentrantReadWriteLock reentrantReadWriteLock0 = new ReentrantReadWriteLock();
        this.d = reentrantReadWriteLock0.readLock();
        this.e = reentrantReadWriteLock0.writeLock();
        this.c = new AtomicReference(c.i);
        this.b = new AtomicReference();
        this.f = new AtomicReference();
    }

    public static c create() {
        return new c();
    }

    public static c createDefault(Object object0) {
        c c0 = new c();
        Object object1 = N.requireNonNull(object0, "defaultValue is null");
        c0.b.lazySet(object1);
        return c0;
    }

    public final void d(b b0) {
        b[] arr_b1;
        while(true) {
            AtomicReference atomicReference0 = this.c;
            b[] arr_b = (b[])atomicReference0.get();
            int v = arr_b.length;
            if(v == 0) {
                return;
            }
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_b[v1] == b0) {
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
                arr_b1 = c.i;
            }
            else {
                b[] arr_b2 = new b[v - 1];
                System.arraycopy(arr_b, 0, arr_b2, 0, v1);
                System.arraycopy(arr_b, v1 + 1, arr_b2, v1, v - v1 - 1);
                arr_b1 = arr_b2;
            }
            do {
                if(atomicReference0.compareAndSet(arr_b, arr_b1)) {
                    return;
                }
            }
            while(atomicReference0.get() == arr_b);
        }
    }

    @Override  // io.reactivex.subjects.k
    public Throwable getThrowable() {
        Object object0 = this.b.get();
        return NotificationLite.isError(object0) ? NotificationLite.getError(object0) : null;
    }

    public Object getValue() {
        Object object0 = this.b.get();
        return NotificationLite.isComplete(object0) || NotificationLite.isError(object0) ? null : object0;
    }

    @Deprecated
    public Object[] getValues() {
        Object[] arr_object = this.getValues(c.h);
        return arr_object == c.h ? new Object[0] : arr_object;
    }

    @Deprecated
    public Object[] getValues(Object[] arr_object) {
        Object object0 = this.b.get();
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

    @Override  // io.reactivex.subjects.k
    public boolean hasComplete() {
        return NotificationLite.isComplete(this.b.get());
    }

    @Override  // io.reactivex.subjects.k
    public boolean hasObservers() {
        return ((b[])this.c.get()).length != 0;
    }

    @Override  // io.reactivex.subjects.k
    public boolean hasThrowable() {
        return NotificationLite.isError(this.b.get());
    }

    public boolean hasValue() {
        Object object0 = this.b.get();
        return object0 != null && !NotificationLite.isComplete(object0) && !NotificationLite.isError(object0);
    }

    @Override  // io.reactivex.subjects.k
    public void onComplete() {
        AtomicReference atomicReference0 = this.f;
        Throwable throwable0 = h.TERMINATED;
        do {
            if(atomicReference0.compareAndSet(null, throwable0)) {
                Object object0 = NotificationLite.complete();
                b[] arr_b = (b[])this.c.getAndSet(c.j);
                if(arr_b != c.j) {
                    this.e.lock();
                    ++this.g;
                    this.b.lazySet(object0);
                    this.e.unlock();
                }
                for(int v = 0; v < arr_b.length; ++v) {
                    arr_b[v].a(object0, this.g);
                }
                return;
            }
        }
        while(atomicReference0.get() == null);
    }

    @Override  // io.reactivex.subjects.k
    public void onError(Throwable throwable0) {
        N.requireNonNull(throwable0, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AtomicReference atomicReference0 = this.f;
        do {
            if(atomicReference0.compareAndSet(null, throwable0)) {
                Object object0 = NotificationLite.error(throwable0);
                b[] arr_b = (b[])this.c.getAndSet(c.j);
                if(arr_b != c.j) {
                    this.e.lock();
                    ++this.g;
                    this.b.lazySet(object0);
                    this.e.unlock();
                }
                for(int v = 0; v < arr_b.length; ++v) {
                    arr_b[v].a(object0, this.g);
                }
                return;
            }
        }
        while(atomicReference0.get() == null);
        a.onError(throwable0);
    }

    @Override  // io.reactivex.subjects.k
    public void onNext(Object object0) {
        N.requireNonNull(object0, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(this.f.get() != null) {
            return;
        }
        this.e.lock();
        ++this.g;
        this.b.lazySet(object0);
        this.e.unlock();
        b[] arr_b = (b[])this.c.get();
        for(int v = 0; v < arr_b.length; ++v) {
            arr_b[v].a(object0, this.g);
        }
    }

    @Override  // io.reactivex.subjects.k
    public void onSubscribe(io.reactivex.disposables.b b0) {
        if(this.f.get() != null) {
            b0.dispose();
        }
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        b b0 = new b(h0, this);
        h0.onSubscribe(b0);
        while(true) {
            AtomicReference atomicReference0 = this.c;
            b[] arr_b = (b[])atomicReference0.get();
            if(arr_b == c.j) {
                Throwable throwable0 = (Throwable)this.f.get();
                if(throwable0 == h.TERMINATED) {
                    h0.onComplete();
                    return;
                }
                h0.onError(throwable0);
                return;
            }
            b[] arr_b1 = new b[arr_b.length + 1];
            System.arraycopy(arr_b, 0, arr_b1, 0, arr_b.length);
            arr_b1[arr_b.length] = b0;
            do {
                if(atomicReference0.compareAndSet(arr_b, arr_b1)) {
                    if(b0.h) {
                        this.d(b0);
                        return;
                    }
                    if(!b0.h) {
                        __monitor_enter(b0);
                        if(b0.h) {
                            __monitor_exit(b0);
                            return;
                        }
                        if(b0.d) {
                            __monitor_exit(b0);
                            return;
                        }
                        try {
                            b0.c.d.lock();
                            b0.i = b0.c.g;
                            Object object0 = b0.c.b.get();
                            b0.c.d.unlock();
                            b0.e = object0 != null;
                            b0.d = true;
                        }
                        catch(Throwable throwable1) {
                            __monitor_exit(b0);
                            throw throwable1;
                        }
                        __monitor_exit(b0);
                        if(object0 != null && !b0.test(object0)) {
                            while(!b0.h) {
                                __monitor_enter(b0);
                                io.reactivex.internal.util.b b1 = b0.f;
                                if(b1 == null) {
                                    b0.e = false;
                                    __monitor_exit(b0);
                                    return;
                                }
                                b0.f = null;
                                __monitor_exit(b0);
                                b1.forEachWhile(b0);
                            }
                            return;
                        }
                    }
                    return;
                }
            }
            while(atomicReference0.get() == arr_b);
        }
    }
}

