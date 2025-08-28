package io.reactivex.subjects;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.functions.N;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import v7.q;
import v7.t;

public final class e extends q implements t {
    public final AtomicReference b;
    public final AtomicBoolean c;
    public Object d;
    public Throwable e;
    public static final MaybeSubject.MaybeDisposable[] f;
    public static final MaybeSubject.MaybeDisposable[] g;

    static {
        e.f = new MaybeSubject.MaybeDisposable[0];
        e.g = new MaybeSubject.MaybeDisposable[0];
    }

    public e() {
        super();
        this.c = new AtomicBoolean();
        this.b = new AtomicReference(e.f);
    }

    public final void a(MaybeSubject.MaybeDisposable maybeSubject$MaybeDisposable0) {
        MaybeSubject.MaybeDisposable[] arr_maybeSubject$MaybeDisposable1;
        while(true) {
            AtomicReference atomicReference0 = this.b;
            MaybeSubject.MaybeDisposable[] arr_maybeSubject$MaybeDisposable = (MaybeSubject.MaybeDisposable[])atomicReference0.get();
            int v = arr_maybeSubject$MaybeDisposable.length;
            if(v == 0) {
                return;
            }
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_maybeSubject$MaybeDisposable[v1] == maybeSubject$MaybeDisposable0) {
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
                arr_maybeSubject$MaybeDisposable1 = e.f;
            }
            else {
                MaybeSubject.MaybeDisposable[] arr_maybeSubject$MaybeDisposable2 = new MaybeSubject.MaybeDisposable[v - 1];
                System.arraycopy(arr_maybeSubject$MaybeDisposable, 0, arr_maybeSubject$MaybeDisposable2, 0, v1);
                System.arraycopy(arr_maybeSubject$MaybeDisposable, v1 + 1, arr_maybeSubject$MaybeDisposable2, v1, v - v1 - 1);
                arr_maybeSubject$MaybeDisposable1 = arr_maybeSubject$MaybeDisposable2;
            }
            do {
                if(atomicReference0.compareAndSet(arr_maybeSubject$MaybeDisposable, arr_maybeSubject$MaybeDisposable1)) {
                    return;
                }
            }
            while(atomicReference0.get() == arr_maybeSubject$MaybeDisposable);
        }
    }

    public static e create() {
        return new e();
    }

    public Throwable getThrowable() {
        return this.b.get() == e.g ? this.e : null;
    }

    public Object getValue() {
        return this.b.get() == e.g ? this.d : null;
    }

    public boolean hasComplete() {
        return this.b.get() == e.g && this.d == null && this.e == null;
    }

    public boolean hasObservers() {
        return ((MaybeSubject.MaybeDisposable[])this.b.get()).length != 0;
    }

    public boolean hasThrowable() {
        return this.b.get() == e.g && this.e != null;
    }

    public boolean hasValue() {
        return this.b.get() == e.g && this.d != null;
    }

    @Override  // v7.t
    public void onComplete() {
        if(this.c.compareAndSet(false, true)) {
            MaybeSubject.MaybeDisposable[] arr_maybeSubject$MaybeDisposable = (MaybeSubject.MaybeDisposable[])this.b.getAndSet(e.g);
            for(int v = 0; v < arr_maybeSubject$MaybeDisposable.length; ++v) {
                arr_maybeSubject$MaybeDisposable[v].downstream.onComplete();
            }
        }
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        N.requireNonNull(throwable0, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(this.c.compareAndSet(false, true)) {
            this.e = throwable0;
            MaybeSubject.MaybeDisposable[] arr_maybeSubject$MaybeDisposable = (MaybeSubject.MaybeDisposable[])this.b.getAndSet(e.g);
            for(int v = 0; v < arr_maybeSubject$MaybeDisposable.length; ++v) {
                arr_maybeSubject$MaybeDisposable[v].downstream.onError(throwable0);
            }
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        if(this.b.get() == e.g) {
            b0.dispose();
        }
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        N.requireNonNull(object0, "onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(this.c.compareAndSet(false, true)) {
            this.d = object0;
            MaybeSubject.MaybeDisposable[] arr_maybeSubject$MaybeDisposable = (MaybeSubject.MaybeDisposable[])this.b.getAndSet(e.g);
            for(int v = 0; v < arr_maybeSubject$MaybeDisposable.length; ++v) {
                arr_maybeSubject$MaybeDisposable[v].downstream.onSuccess(object0);
            }
        }
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        MaybeSubject.MaybeDisposable maybeSubject$MaybeDisposable0 = new MaybeSubject.MaybeDisposable(t0, this);
        t0.onSubscribe(maybeSubject$MaybeDisposable0);
        while(true) {
            AtomicReference atomicReference0 = this.b;
            MaybeSubject.MaybeDisposable[] arr_maybeSubject$MaybeDisposable = (MaybeSubject.MaybeDisposable[])atomicReference0.get();
            if(arr_maybeSubject$MaybeDisposable == e.g) {
                Throwable throwable0 = this.e;
                if(throwable0 != null) {
                    t0.onError(throwable0);
                    return;
                }
                Object object0 = this.d;
                if(object0 == null) {
                    t0.onComplete();
                    return;
                }
                t0.onSuccess(object0);
                return;
            }
            MaybeSubject.MaybeDisposable[] arr_maybeSubject$MaybeDisposable1 = new MaybeSubject.MaybeDisposable[arr_maybeSubject$MaybeDisposable.length + 1];
            System.arraycopy(arr_maybeSubject$MaybeDisposable, 0, arr_maybeSubject$MaybeDisposable1, 0, arr_maybeSubject$MaybeDisposable.length);
            arr_maybeSubject$MaybeDisposable1[arr_maybeSubject$MaybeDisposable.length] = maybeSubject$MaybeDisposable0;
            do {
                if(atomicReference0.compareAndSet(arr_maybeSubject$MaybeDisposable, arr_maybeSubject$MaybeDisposable1)) {
                    if(maybeSubject$MaybeDisposable0.isDisposed()) {
                        this.a(maybeSubject$MaybeDisposable0);
                    }
                    return;
                }
            }
            while(atomicReference0.get() == arr_maybeSubject$MaybeDisposable);
        }
    }
}

