package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicReference;
import v7.q;
import v7.t;
import v7.w;

public final class d extends q implements t {
    public final AtomicReference b;
    public final AtomicReference c;
    public Object d;
    public Throwable e;
    public static final MaybeCache.CacheDisposable[] f;
    public static final MaybeCache.CacheDisposable[] g;

    static {
        d.f = new MaybeCache.CacheDisposable[0];
        d.g = new MaybeCache.CacheDisposable[0];
    }

    public d(w w0) {
        super();
        this.b = new AtomicReference(w0);
        this.c = new AtomicReference(d.f);
    }

    public final void a(MaybeCache.CacheDisposable maybeCache$CacheDisposable0) {
        MaybeCache.CacheDisposable[] arr_maybeCache$CacheDisposable1;
        while(true) {
            AtomicReference atomicReference0 = this.c;
            MaybeCache.CacheDisposable[] arr_maybeCache$CacheDisposable = (MaybeCache.CacheDisposable[])atomicReference0.get();
            int v = arr_maybeCache$CacheDisposable.length;
            if(v == 0) {
                return;
            }
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_maybeCache$CacheDisposable[v1] == maybeCache$CacheDisposable0) {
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
                arr_maybeCache$CacheDisposable1 = d.f;
            }
            else {
                MaybeCache.CacheDisposable[] arr_maybeCache$CacheDisposable2 = new MaybeCache.CacheDisposable[v - 1];
                System.arraycopy(arr_maybeCache$CacheDisposable, 0, arr_maybeCache$CacheDisposable2, 0, v1);
                System.arraycopy(arr_maybeCache$CacheDisposable, v1 + 1, arr_maybeCache$CacheDisposable2, v1, v - v1 - 1);
                arr_maybeCache$CacheDisposable1 = arr_maybeCache$CacheDisposable2;
            }
            do {
                if(atomicReference0.compareAndSet(arr_maybeCache$CacheDisposable, arr_maybeCache$CacheDisposable1)) {
                    return;
                }
            }
            while(atomicReference0.get() == arr_maybeCache$CacheDisposable);
        }
    }

    @Override  // v7.t
    public void onComplete() {
        MaybeCache.CacheDisposable[] arr_maybeCache$CacheDisposable = (MaybeCache.CacheDisposable[])this.c.getAndSet(d.g);
        for(int v = 0; v < arr_maybeCache$CacheDisposable.length; ++v) {
            MaybeCache.CacheDisposable maybeCache$CacheDisposable0 = arr_maybeCache$CacheDisposable[v];
            if(!maybeCache$CacheDisposable0.isDisposed()) {
                maybeCache$CacheDisposable0.downstream.onComplete();
            }
        }
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        this.e = throwable0;
        MaybeCache.CacheDisposable[] arr_maybeCache$CacheDisposable = (MaybeCache.CacheDisposable[])this.c.getAndSet(d.g);
        for(int v = 0; v < arr_maybeCache$CacheDisposable.length; ++v) {
            MaybeCache.CacheDisposable maybeCache$CacheDisposable0 = arr_maybeCache$CacheDisposable[v];
            if(!maybeCache$CacheDisposable0.isDisposed()) {
                maybeCache$CacheDisposable0.downstream.onError(throwable0);
            }
        }
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        this.d = object0;
        MaybeCache.CacheDisposable[] arr_maybeCache$CacheDisposable = (MaybeCache.CacheDisposable[])this.c.getAndSet(d.g);
        for(int v = 0; v < arr_maybeCache$CacheDisposable.length; ++v) {
            MaybeCache.CacheDisposable maybeCache$CacheDisposable0 = arr_maybeCache$CacheDisposable[v];
            if(!maybeCache$CacheDisposable0.isDisposed()) {
                maybeCache$CacheDisposable0.downstream.onSuccess(object0);
            }
        }
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        MaybeCache.CacheDisposable maybeCache$CacheDisposable0 = new MaybeCache.CacheDisposable(t0, this);
        t0.onSubscribe(maybeCache$CacheDisposable0);
        while(true) {
            AtomicReference atomicReference0 = this.c;
            MaybeCache.CacheDisposable[] arr_maybeCache$CacheDisposable = (MaybeCache.CacheDisposable[])atomicReference0.get();
            if(arr_maybeCache$CacheDisposable == d.g) {
                if(!maybeCache$CacheDisposable0.isDisposed()) {
                    Throwable throwable0 = this.e;
                    if(throwable0 != null) {
                        t0.onError(throwable0);
                        return;
                    }
                    Object object0 = this.d;
                    if(object0 != null) {
                        t0.onSuccess(object0);
                        return;
                    }
                    t0.onComplete();
                }
                return;
            }
            MaybeCache.CacheDisposable[] arr_maybeCache$CacheDisposable1 = new MaybeCache.CacheDisposable[arr_maybeCache$CacheDisposable.length + 1];
            System.arraycopy(arr_maybeCache$CacheDisposable, 0, arr_maybeCache$CacheDisposable1, 0, arr_maybeCache$CacheDisposable.length);
            arr_maybeCache$CacheDisposable1[arr_maybeCache$CacheDisposable.length] = maybeCache$CacheDisposable0;
            do {
                if(atomicReference0.compareAndSet(arr_maybeCache$CacheDisposable, arr_maybeCache$CacheDisposable1)) {
                    if(maybeCache$CacheDisposable0.isDisposed()) {
                        this.a(maybeCache$CacheDisposable0);
                        return;
                    }
                    w w0 = (w)this.b.getAndSet(null);
                    if(w0 != null) {
                        ((q)w0).subscribe(this);
                    }
                    return;
                }
            }
            while(atomicReference0.get() == arr_maybeCache$CacheDisposable);
        }
    }
}

