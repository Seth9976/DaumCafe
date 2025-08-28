package io.reactivex.processors;

import io.reactivex.internal.functions.N;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;

public final class a extends c {
    public final AtomicReference c;
    public Throwable d;
    public Object e;
    public static final AsyncProcessor.AsyncSubscription[] f;
    public static final AsyncProcessor.AsyncSubscription[] g;

    static {
        a.f = new AsyncProcessor.AsyncSubscription[0];
        a.g = new AsyncProcessor.AsyncSubscription[0];
    }

    public a() {
        super();
        this.c = new AtomicReference(a.f);
    }

    public static a create() {
        return new a();
    }

    public final void e(AsyncProcessor.AsyncSubscription asyncProcessor$AsyncSubscription0) {
        AsyncProcessor.AsyncSubscription[] arr_asyncProcessor$AsyncSubscription1;
        while(true) {
            AtomicReference atomicReference0 = this.c;
            AsyncProcessor.AsyncSubscription[] arr_asyncProcessor$AsyncSubscription = (AsyncProcessor.AsyncSubscription[])atomicReference0.get();
            int v = arr_asyncProcessor$AsyncSubscription.length;
            if(v == 0) {
                return;
            }
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_asyncProcessor$AsyncSubscription[v1] == asyncProcessor$AsyncSubscription0) {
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
                arr_asyncProcessor$AsyncSubscription1 = a.f;
            }
            else {
                AsyncProcessor.AsyncSubscription[] arr_asyncProcessor$AsyncSubscription2 = new AsyncProcessor.AsyncSubscription[v - 1];
                System.arraycopy(arr_asyncProcessor$AsyncSubscription, 0, arr_asyncProcessor$AsyncSubscription2, 0, v1);
                System.arraycopy(arr_asyncProcessor$AsyncSubscription, v1 + 1, arr_asyncProcessor$AsyncSubscription2, v1, v - v1 - 1);
                arr_asyncProcessor$AsyncSubscription1 = arr_asyncProcessor$AsyncSubscription2;
            }
            do {
                if(atomicReference0.compareAndSet(arr_asyncProcessor$AsyncSubscription, arr_asyncProcessor$AsyncSubscription1)) {
                    return;
                }
            }
            while(atomicReference0.get() == arr_asyncProcessor$AsyncSubscription);
        }
    }

    @Override  // io.reactivex.processors.c
    public Throwable getThrowable() {
        return this.c.get() == a.g ? this.d : null;
    }

    public Object getValue() {
        return this.c.get() == a.g ? this.e : null;
    }

    @Deprecated
    public Object[] getValues() {
        Object object0 = this.getValue();
        return object0 == null ? new Object[0] : new Object[]{object0};
    }

    @Deprecated
    public Object[] getValues(Object[] arr_object) {
        Object object0 = this.getValue();
        if(object0 == null) {
            if(arr_object.length != 0) {
                arr_object[0] = null;
            }
            return arr_object;
        }
        if(arr_object.length == 0) {
            arr_object = Arrays.copyOf(arr_object, 1);
        }
        arr_object[0] = object0;
        if(arr_object.length != 1) {
            arr_object[1] = null;
        }
        return arr_object;
    }

    @Override  // io.reactivex.processors.c
    public boolean hasComplete() {
        return this.c.get() == a.g && this.d == null;
    }

    @Override  // io.reactivex.processors.c
    public boolean hasSubscribers() {
        return ((AsyncProcessor.AsyncSubscription[])this.c.get()).length != 0;
    }

    @Override  // io.reactivex.processors.c
    public boolean hasThrowable() {
        return this.c.get() == a.g && this.d != null;
    }

    public boolean hasValue() {
        return this.c.get() == a.g && this.e != null;
    }

    @Override  // io.reactivex.processors.c
    public void onComplete() {
        AtomicReference atomicReference0 = this.c;
        Object object0 = atomicReference0.get();
        AsyncProcessor.AsyncSubscription[] arr_asyncProcessor$AsyncSubscription = a.g;
        if(object0 == arr_asyncProcessor$AsyncSubscription) {
            return;
        }
        Object object1 = this.e;
        AsyncProcessor.AsyncSubscription[] arr_asyncProcessor$AsyncSubscription1 = (AsyncProcessor.AsyncSubscription[])atomicReference0.getAndSet(arr_asyncProcessor$AsyncSubscription);
        int v = 0;
        if(object1 == null) {
            while(v < arr_asyncProcessor$AsyncSubscription1.length) {
                arr_asyncProcessor$AsyncSubscription1[v].onComplete();
                ++v;
            }
            return;
        }
        while(v < arr_asyncProcessor$AsyncSubscription1.length) {
            arr_asyncProcessor$AsyncSubscription1[v].complete(object1);
            ++v;
        }
    }

    @Override  // io.reactivex.processors.c
    public void onError(Throwable throwable0) {
        N.requireNonNull(throwable0, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AtomicReference atomicReference0 = this.c;
        Object object0 = atomicReference0.get();
        AsyncProcessor.AsyncSubscription[] arr_asyncProcessor$AsyncSubscription = a.g;
        if(object0 == arr_asyncProcessor$AsyncSubscription) {
            F7.a.onError(throwable0);
            return;
        }
        this.e = null;
        this.d = throwable0;
        AsyncProcessor.AsyncSubscription[] arr_asyncProcessor$AsyncSubscription1 = (AsyncProcessor.AsyncSubscription[])atomicReference0.getAndSet(arr_asyncProcessor$AsyncSubscription);
        for(int v = 0; v < arr_asyncProcessor$AsyncSubscription1.length; ++v) {
            arr_asyncProcessor$AsyncSubscription1[v].onError(throwable0);
        }
    }

    @Override  // io.reactivex.processors.c
    public void onNext(Object object0) {
        N.requireNonNull(object0, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(this.c.get() == a.g) {
            return;
        }
        this.e = object0;
    }

    @Override  // io.reactivex.processors.c
    public void onSubscribe(d d0) {
        if(this.c.get() == a.g) {
            d0.cancel();
            return;
        }
        d0.request(0x7FFFFFFFFFFFFFFFL);
    }

    @Override  // v7.j
    public final void subscribeActual(oe.c c0) {
        AsyncProcessor.AsyncSubscription asyncProcessor$AsyncSubscription0 = new AsyncProcessor.AsyncSubscription(c0, this);
        c0.onSubscribe(asyncProcessor$AsyncSubscription0);
        while(true) {
            AtomicReference atomicReference0 = this.c;
            AsyncProcessor.AsyncSubscription[] arr_asyncProcessor$AsyncSubscription = (AsyncProcessor.AsyncSubscription[])atomicReference0.get();
            if(arr_asyncProcessor$AsyncSubscription == a.g) {
                Throwable throwable0 = this.d;
                if(throwable0 != null) {
                    c0.onError(throwable0);
                    return;
                }
                Object object0 = this.e;
                if(object0 != null) {
                    asyncProcessor$AsyncSubscription0.complete(object0);
                    return;
                }
                asyncProcessor$AsyncSubscription0.onComplete();
                return;
            }
            AsyncProcessor.AsyncSubscription[] arr_asyncProcessor$AsyncSubscription1 = new AsyncProcessor.AsyncSubscription[arr_asyncProcessor$AsyncSubscription.length + 1];
            System.arraycopy(arr_asyncProcessor$AsyncSubscription, 0, arr_asyncProcessor$AsyncSubscription1, 0, arr_asyncProcessor$AsyncSubscription.length);
            arr_asyncProcessor$AsyncSubscription1[arr_asyncProcessor$AsyncSubscription.length] = asyncProcessor$AsyncSubscription0;
            do {
                if(atomicReference0.compareAndSet(arr_asyncProcessor$AsyncSubscription, arr_asyncProcessor$AsyncSubscription1)) {
                    if(asyncProcessor$AsyncSubscription0.isCancelled()) {
                        this.e(asyncProcessor$AsyncSubscription0);
                    }
                    return;
                }
            }
            while(atomicReference0.get() == arr_asyncProcessor$AsyncSubscription);
        }
    }
}

