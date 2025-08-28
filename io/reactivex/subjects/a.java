package io.reactivex.subjects;

import io.reactivex.disposables.b;
import io.reactivex.internal.functions.N;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

public final class a extends k {
    public final AtomicReference b;
    public Throwable c;
    public Object d;
    public static final AsyncSubject.AsyncDisposable[] e;
    public static final AsyncSubject.AsyncDisposable[] f;

    static {
        a.e = new AsyncSubject.AsyncDisposable[0];
        a.f = new AsyncSubject.AsyncDisposable[0];
    }

    public a() {
        super();
        this.b = new AtomicReference(a.e);
    }

    public static a create() {
        return new a();
    }

    public final void d(AsyncSubject.AsyncDisposable asyncSubject$AsyncDisposable0) {
        AsyncSubject.AsyncDisposable[] arr_asyncSubject$AsyncDisposable1;
        while(true) {
            AtomicReference atomicReference0 = this.b;
            AsyncSubject.AsyncDisposable[] arr_asyncSubject$AsyncDisposable = (AsyncSubject.AsyncDisposable[])atomicReference0.get();
            int v = arr_asyncSubject$AsyncDisposable.length;
            if(v == 0) {
                return;
            }
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_asyncSubject$AsyncDisposable[v1] == asyncSubject$AsyncDisposable0) {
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
                arr_asyncSubject$AsyncDisposable1 = a.e;
            }
            else {
                AsyncSubject.AsyncDisposable[] arr_asyncSubject$AsyncDisposable2 = new AsyncSubject.AsyncDisposable[v - 1];
                System.arraycopy(arr_asyncSubject$AsyncDisposable, 0, arr_asyncSubject$AsyncDisposable2, 0, v1);
                System.arraycopy(arr_asyncSubject$AsyncDisposable, v1 + 1, arr_asyncSubject$AsyncDisposable2, v1, v - v1 - 1);
                arr_asyncSubject$AsyncDisposable1 = arr_asyncSubject$AsyncDisposable2;
            }
            do {
                if(atomicReference0.compareAndSet(arr_asyncSubject$AsyncDisposable, arr_asyncSubject$AsyncDisposable1)) {
                    return;
                }
            }
            while(atomicReference0.get() == arr_asyncSubject$AsyncDisposable);
        }
    }

    @Override  // io.reactivex.subjects.k
    public Throwable getThrowable() {
        return this.b.get() == a.f ? this.c : null;
    }

    public Object getValue() {
        return this.b.get() == a.f ? this.d : null;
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

    @Override  // io.reactivex.subjects.k
    public boolean hasComplete() {
        return this.b.get() == a.f && this.c == null;
    }

    @Override  // io.reactivex.subjects.k
    public boolean hasObservers() {
        return ((AsyncSubject.AsyncDisposable[])this.b.get()).length != 0;
    }

    @Override  // io.reactivex.subjects.k
    public boolean hasThrowable() {
        return this.b.get() == a.f && this.c != null;
    }

    public boolean hasValue() {
        return this.b.get() == a.f && this.d != null;
    }

    @Override  // io.reactivex.subjects.k
    public void onComplete() {
        AtomicReference atomicReference0 = this.b;
        Object object0 = atomicReference0.get();
        AsyncSubject.AsyncDisposable[] arr_asyncSubject$AsyncDisposable = a.f;
        if(object0 == arr_asyncSubject$AsyncDisposable) {
            return;
        }
        Object object1 = this.d;
        AsyncSubject.AsyncDisposable[] arr_asyncSubject$AsyncDisposable1 = (AsyncSubject.AsyncDisposable[])atomicReference0.getAndSet(arr_asyncSubject$AsyncDisposable);
        int v = 0;
        if(object1 == null) {
            while(v < arr_asyncSubject$AsyncDisposable1.length) {
                arr_asyncSubject$AsyncDisposable1[v].onComplete();
                ++v;
            }
            return;
        }
        while(v < arr_asyncSubject$AsyncDisposable1.length) {
            arr_asyncSubject$AsyncDisposable1[v].complete(object1);
            ++v;
        }
    }

    @Override  // io.reactivex.subjects.k
    public void onError(Throwable throwable0) {
        N.requireNonNull(throwable0, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AtomicReference atomicReference0 = this.b;
        Object object0 = atomicReference0.get();
        AsyncSubject.AsyncDisposable[] arr_asyncSubject$AsyncDisposable = a.f;
        if(object0 == arr_asyncSubject$AsyncDisposable) {
            F7.a.onError(throwable0);
            return;
        }
        this.d = null;
        this.c = throwable0;
        AsyncSubject.AsyncDisposable[] arr_asyncSubject$AsyncDisposable1 = (AsyncSubject.AsyncDisposable[])atomicReference0.getAndSet(arr_asyncSubject$AsyncDisposable);
        for(int v = 0; v < arr_asyncSubject$AsyncDisposable1.length; ++v) {
            arr_asyncSubject$AsyncDisposable1[v].onError(throwable0);
        }
    }

    @Override  // io.reactivex.subjects.k
    public void onNext(Object object0) {
        N.requireNonNull(object0, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(this.b.get() == a.f) {
            return;
        }
        this.d = object0;
    }

    @Override  // io.reactivex.subjects.k
    public void onSubscribe(b b0) {
        if(this.b.get() == a.f) {
            b0.dispose();
        }
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        AsyncSubject.AsyncDisposable asyncSubject$AsyncDisposable0 = new AsyncSubject.AsyncDisposable(h0, this);
        h0.onSubscribe(asyncSubject$AsyncDisposable0);
        while(true) {
            AtomicReference atomicReference0 = this.b;
            AsyncSubject.AsyncDisposable[] arr_asyncSubject$AsyncDisposable = (AsyncSubject.AsyncDisposable[])atomicReference0.get();
            if(arr_asyncSubject$AsyncDisposable == a.f) {
                Throwable throwable0 = this.c;
                if(throwable0 != null) {
                    h0.onError(throwable0);
                    return;
                }
                Object object0 = this.d;
                if(object0 != null) {
                    asyncSubject$AsyncDisposable0.complete(object0);
                    return;
                }
                asyncSubject$AsyncDisposable0.onComplete();
                return;
            }
            AsyncSubject.AsyncDisposable[] arr_asyncSubject$AsyncDisposable1 = new AsyncSubject.AsyncDisposable[arr_asyncSubject$AsyncDisposable.length + 1];
            System.arraycopy(arr_asyncSubject$AsyncDisposable, 0, arr_asyncSubject$AsyncDisposable1, 0, arr_asyncSubject$AsyncDisposable.length);
            arr_asyncSubject$AsyncDisposable1[arr_asyncSubject$AsyncDisposable.length] = asyncSubject$AsyncDisposable0;
            do {
                if(atomicReference0.compareAndSet(arr_asyncSubject$AsyncDisposable, arr_asyncSubject$AsyncDisposable1)) {
                    if(asyncSubject$AsyncDisposable0.isDisposed()) {
                        this.d(asyncSubject$AsyncDisposable0);
                    }
                    return;
                }
            }
            while(atomicReference0.get() == arr_asyncSubject$AsyncDisposable);
        }
    }
}

