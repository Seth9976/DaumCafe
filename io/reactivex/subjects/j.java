package io.reactivex.subjects;

import F7.a;
import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import v7.N;
import v7.Q;

public final class j extends N implements Q {
    public final AtomicReference b;
    public final AtomicBoolean c;
    public Object d;
    public Throwable e;
    public static final SingleSubject.SingleDisposable[] f;
    public static final SingleSubject.SingleDisposable[] g;

    static {
        j.f = new SingleSubject.SingleDisposable[0];
        j.g = new SingleSubject.SingleDisposable[0];
    }

    public j() {
        super();
        this.c = new AtomicBoolean();
        this.b = new AtomicReference(j.f);
    }

    public final void c(SingleSubject.SingleDisposable singleSubject$SingleDisposable0) {
        SingleSubject.SingleDisposable[] arr_singleSubject$SingleDisposable1;
        while(true) {
            AtomicReference atomicReference0 = this.b;
            SingleSubject.SingleDisposable[] arr_singleSubject$SingleDisposable = (SingleSubject.SingleDisposable[])atomicReference0.get();
            int v = arr_singleSubject$SingleDisposable.length;
            if(v == 0) {
                return;
            }
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_singleSubject$SingleDisposable[v1] == singleSubject$SingleDisposable0) {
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
                arr_singleSubject$SingleDisposable1 = j.f;
            }
            else {
                SingleSubject.SingleDisposable[] arr_singleSubject$SingleDisposable2 = new SingleSubject.SingleDisposable[v - 1];
                System.arraycopy(arr_singleSubject$SingleDisposable, 0, arr_singleSubject$SingleDisposable2, 0, v1);
                System.arraycopy(arr_singleSubject$SingleDisposable, v1 + 1, arr_singleSubject$SingleDisposable2, v1, v - v1 - 1);
                arr_singleSubject$SingleDisposable1 = arr_singleSubject$SingleDisposable2;
            }
            do {
                if(atomicReference0.compareAndSet(arr_singleSubject$SingleDisposable, arr_singleSubject$SingleDisposable1)) {
                    return;
                }
            }
            while(atomicReference0.get() == arr_singleSubject$SingleDisposable);
        }
    }

    public static j create() {
        return new j();
    }

    public Throwable getThrowable() {
        return this.b.get() == j.g ? this.e : null;
    }

    public Object getValue() {
        return this.b.get() == j.g ? this.d : null;
    }

    public boolean hasObservers() {
        return ((SingleSubject.SingleDisposable[])this.b.get()).length != 0;
    }

    public boolean hasThrowable() {
        return this.b.get() == j.g && this.e != null;
    }

    public boolean hasValue() {
        return this.b.get() == j.g && this.d != null;
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        io.reactivex.internal.functions.N.requireNonNull(throwable0, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(this.c.compareAndSet(false, true)) {
            this.e = throwable0;
            SingleSubject.SingleDisposable[] arr_singleSubject$SingleDisposable = (SingleSubject.SingleDisposable[])this.b.getAndSet(j.g);
            for(int v = 0; v < arr_singleSubject$SingleDisposable.length; ++v) {
                arr_singleSubject$SingleDisposable[v].downstream.onError(throwable0);
            }
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        if(this.b.get() == j.g) {
            b0.dispose();
        }
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        io.reactivex.internal.functions.N.requireNonNull(object0, "onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(this.c.compareAndSet(false, true)) {
            this.d = object0;
            SingleSubject.SingleDisposable[] arr_singleSubject$SingleDisposable = (SingleSubject.SingleDisposable[])this.b.getAndSet(j.g);
            for(int v = 0; v < arr_singleSubject$SingleDisposable.length; ++v) {
                arr_singleSubject$SingleDisposable[v].downstream.onSuccess(object0);
            }
        }
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        SingleSubject.SingleDisposable singleSubject$SingleDisposable0 = new SingleSubject.SingleDisposable(q0, this);
        q0.onSubscribe(singleSubject$SingleDisposable0);
        while(true) {
            AtomicReference atomicReference0 = this.b;
            SingleSubject.SingleDisposable[] arr_singleSubject$SingleDisposable = (SingleSubject.SingleDisposable[])atomicReference0.get();
            if(arr_singleSubject$SingleDisposable == j.g) {
                Throwable throwable0 = this.e;
                if(throwable0 != null) {
                    q0.onError(throwable0);
                    return;
                }
                q0.onSuccess(this.d);
                return;
            }
            SingleSubject.SingleDisposable[] arr_singleSubject$SingleDisposable1 = new SingleSubject.SingleDisposable[arr_singleSubject$SingleDisposable.length + 1];
            System.arraycopy(arr_singleSubject$SingleDisposable, 0, arr_singleSubject$SingleDisposable1, 0, arr_singleSubject$SingleDisposable.length);
            arr_singleSubject$SingleDisposable1[arr_singleSubject$SingleDisposable.length] = singleSubject$SingleDisposable0;
            do {
                if(atomicReference0.compareAndSet(arr_singleSubject$SingleDisposable, arr_singleSubject$SingleDisposable1)) {
                    if(singleSubject$SingleDisposable0.isDisposed()) {
                        this.c(singleSubject$SingleDisposable0);
                    }
                    return;
                }
            }
            while(atomicReference0.get() == arr_singleSubject$SingleDisposable);
        }
    }
}

