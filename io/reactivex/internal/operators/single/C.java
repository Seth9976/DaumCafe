package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.N;
import v7.Q;
import v7.U;

public final class c extends N implements Q {
    public final U b;
    public final AtomicInteger c;
    public final AtomicReference d;
    public Object e;
    public Throwable f;
    public static final SingleCache.CacheDisposable[] g;
    public static final SingleCache.CacheDisposable[] h;

    static {
        c.g = new SingleCache.CacheDisposable[0];
        c.h = new SingleCache.CacheDisposable[0];
    }

    public c(U u0) {
        super();
        this.b = u0;
        this.c = new AtomicInteger();
        this.d = new AtomicReference(c.g);
    }

    public final void c(SingleCache.CacheDisposable singleCache$CacheDisposable0) {
        SingleCache.CacheDisposable[] arr_singleCache$CacheDisposable1;
        while(true) {
            AtomicReference atomicReference0 = this.d;
            SingleCache.CacheDisposable[] arr_singleCache$CacheDisposable = (SingleCache.CacheDisposable[])atomicReference0.get();
            int v = arr_singleCache$CacheDisposable.length;
            if(v == 0) {
                return;
            }
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_singleCache$CacheDisposable[v1] == singleCache$CacheDisposable0) {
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
                arr_singleCache$CacheDisposable1 = c.g;
            }
            else {
                SingleCache.CacheDisposable[] arr_singleCache$CacheDisposable2 = new SingleCache.CacheDisposable[v - 1];
                System.arraycopy(arr_singleCache$CacheDisposable, 0, arr_singleCache$CacheDisposable2, 0, v1);
                System.arraycopy(arr_singleCache$CacheDisposable, v1 + 1, arr_singleCache$CacheDisposable2, v1, v - v1 - 1);
                arr_singleCache$CacheDisposable1 = arr_singleCache$CacheDisposable2;
            }
            do {
                if(atomicReference0.compareAndSet(arr_singleCache$CacheDisposable, arr_singleCache$CacheDisposable1)) {
                    return;
                }
            }
            while(atomicReference0.get() == arr_singleCache$CacheDisposable);
        }
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        this.f = throwable0;
        SingleCache.CacheDisposable[] arr_singleCache$CacheDisposable = (SingleCache.CacheDisposable[])this.d.getAndSet(c.h);
        for(int v = 0; v < arr_singleCache$CacheDisposable.length; ++v) {
            SingleCache.CacheDisposable singleCache$CacheDisposable0 = arr_singleCache$CacheDisposable[v];
            if(!singleCache$CacheDisposable0.isDisposed()) {
                singleCache$CacheDisposable0.downstream.onError(throwable0);
            }
        }
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        this.e = object0;
        SingleCache.CacheDisposable[] arr_singleCache$CacheDisposable = (SingleCache.CacheDisposable[])this.d.getAndSet(c.h);
        for(int v = 0; v < arr_singleCache$CacheDisposable.length; ++v) {
            SingleCache.CacheDisposable singleCache$CacheDisposable0 = arr_singleCache$CacheDisposable[v];
            if(!singleCache$CacheDisposable0.isDisposed()) {
                singleCache$CacheDisposable0.downstream.onSuccess(object0);
            }
        }
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        SingleCache.CacheDisposable singleCache$CacheDisposable0 = new SingleCache.CacheDisposable(q0, this);
        q0.onSubscribe(singleCache$CacheDisposable0);
        while(true) {
            AtomicReference atomicReference0 = this.d;
            SingleCache.CacheDisposable[] arr_singleCache$CacheDisposable = (SingleCache.CacheDisposable[])atomicReference0.get();
            if(arr_singleCache$CacheDisposable == c.h) {
                Throwable throwable0 = this.f;
                if(throwable0 != null) {
                    q0.onError(throwable0);
                    return;
                }
                q0.onSuccess(this.e);
                return;
            }
            SingleCache.CacheDisposable[] arr_singleCache$CacheDisposable1 = new SingleCache.CacheDisposable[arr_singleCache$CacheDisposable.length + 1];
            System.arraycopy(arr_singleCache$CacheDisposable, 0, arr_singleCache$CacheDisposable1, 0, arr_singleCache$CacheDisposable.length);
            arr_singleCache$CacheDisposable1[arr_singleCache$CacheDisposable.length] = singleCache$CacheDisposable0;
            do {
                if(atomicReference0.compareAndSet(arr_singleCache$CacheDisposable, arr_singleCache$CacheDisposable1)) {
                    if(singleCache$CacheDisposable0.isDisposed()) {
                        this.c(singleCache$CacheDisposable0);
                    }
                    if(this.c.getAndIncrement() == 0) {
                        this.b.subscribe(this);
                    }
                    return;
                }
            }
            while(atomicReference0.get() == arr_singleCache$CacheDisposable);
        }
    }
}

