package io.reactivex.subjects;

import io.reactivex.disposables.b;
import io.reactivex.internal.functions.N;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import v7.a;

public final class d extends a implements v7.d {
    public final AtomicReference b;
    public final AtomicBoolean c;
    public Throwable d;
    public static final CompletableSubject.CompletableDisposable[] e;
    public static final CompletableSubject.CompletableDisposable[] f;

    static {
        d.e = new CompletableSubject.CompletableDisposable[0];
        d.f = new CompletableSubject.CompletableDisposable[0];
    }

    public d() {
        super();
        this.c = new AtomicBoolean();
        this.b = new AtomicReference(d.e);
    }

    public static d create() {
        return new d();
    }

    public final void d(CompletableSubject.CompletableDisposable completableSubject$CompletableDisposable0) {
        CompletableSubject.CompletableDisposable[] arr_completableSubject$CompletableDisposable1;
        while(true) {
            AtomicReference atomicReference0 = this.b;
            CompletableSubject.CompletableDisposable[] arr_completableSubject$CompletableDisposable = (CompletableSubject.CompletableDisposable[])atomicReference0.get();
            int v = arr_completableSubject$CompletableDisposable.length;
            if(v == 0) {
                return;
            }
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_completableSubject$CompletableDisposable[v1] == completableSubject$CompletableDisposable0) {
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
                arr_completableSubject$CompletableDisposable1 = d.e;
            }
            else {
                CompletableSubject.CompletableDisposable[] arr_completableSubject$CompletableDisposable2 = new CompletableSubject.CompletableDisposable[v - 1];
                System.arraycopy(arr_completableSubject$CompletableDisposable, 0, arr_completableSubject$CompletableDisposable2, 0, v1);
                System.arraycopy(arr_completableSubject$CompletableDisposable, v1 + 1, arr_completableSubject$CompletableDisposable2, v1, v - v1 - 1);
                arr_completableSubject$CompletableDisposable1 = arr_completableSubject$CompletableDisposable2;
            }
            do {
                if(atomicReference0.compareAndSet(arr_completableSubject$CompletableDisposable, arr_completableSubject$CompletableDisposable1)) {
                    return;
                }
            }
            while(atomicReference0.get() == arr_completableSubject$CompletableDisposable);
        }
    }

    public Throwable getThrowable() {
        return this.b.get() == d.f ? this.d : null;
    }

    public boolean hasComplete() {
        return this.b.get() == d.f && this.d == null;
    }

    public boolean hasObservers() {
        return ((CompletableSubject.CompletableDisposable[])this.b.get()).length != 0;
    }

    public boolean hasThrowable() {
        return this.b.get() == d.f && this.d != null;
    }

    @Override  // v7.d
    public void onComplete() {
        if(this.c.compareAndSet(false, true)) {
            CompletableSubject.CompletableDisposable[] arr_completableSubject$CompletableDisposable = (CompletableSubject.CompletableDisposable[])this.b.getAndSet(d.f);
            for(int v = 0; v < arr_completableSubject$CompletableDisposable.length; ++v) {
                arr_completableSubject$CompletableDisposable[v].downstream.onComplete();
            }
        }
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        N.requireNonNull(throwable0, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(this.c.compareAndSet(false, true)) {
            this.d = throwable0;
            CompletableSubject.CompletableDisposable[] arr_completableSubject$CompletableDisposable = (CompletableSubject.CompletableDisposable[])this.b.getAndSet(d.f);
            for(int v = 0; v < arr_completableSubject$CompletableDisposable.length; ++v) {
                arr_completableSubject$CompletableDisposable[v].downstream.onError(throwable0);
            }
            return;
        }
        F7.a.onError(throwable0);
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        if(this.b.get() == d.f) {
            b0.dispose();
        }
    }

    @Override  // v7.a
    public final void subscribeActual(v7.d d0) {
        CompletableSubject.CompletableDisposable completableSubject$CompletableDisposable0 = new CompletableSubject.CompletableDisposable(d0, this);
        d0.onSubscribe(completableSubject$CompletableDisposable0);
        while(true) {
            AtomicReference atomicReference0 = this.b;
            CompletableSubject.CompletableDisposable[] arr_completableSubject$CompletableDisposable = (CompletableSubject.CompletableDisposable[])atomicReference0.get();
            if(arr_completableSubject$CompletableDisposable == d.f) {
                Throwable throwable0 = this.d;
                if(throwable0 != null) {
                    d0.onError(throwable0);
                    return;
                }
                d0.onComplete();
                return;
            }
            CompletableSubject.CompletableDisposable[] arr_completableSubject$CompletableDisposable1 = new CompletableSubject.CompletableDisposable[arr_completableSubject$CompletableDisposable.length + 1];
            System.arraycopy(arr_completableSubject$CompletableDisposable, 0, arr_completableSubject$CompletableDisposable1, 0, arr_completableSubject$CompletableDisposable.length);
            arr_completableSubject$CompletableDisposable1[arr_completableSubject$CompletableDisposable.length] = completableSubject$CompletableDisposable0;
            do {
                if(atomicReference0.compareAndSet(arr_completableSubject$CompletableDisposable, arr_completableSubject$CompletableDisposable1)) {
                    if(completableSubject$CompletableDisposable0.isDisposed()) {
                        this.d(completableSubject$CompletableDisposable0);
                    }
                    return;
                }
            }
            while(atomicReference0.get() == arr_completableSubject$CompletableDisposable);
        }
    }
}

