package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import v7.a;
import v7.d;
import v7.g;

public final class e extends a implements d {
    public final g b;
    public final AtomicReference c;
    public final AtomicBoolean d;
    public Throwable e;
    public static final CompletableCache.InnerCompletableCache[] f;
    public static final CompletableCache.InnerCompletableCache[] g;

    static {
        e.f = new CompletableCache.InnerCompletableCache[0];
        e.g = new CompletableCache.InnerCompletableCache[0];
    }

    public e(g g0) {
        super();
        this.b = g0;
        this.c = new AtomicReference(e.f);
        this.d = new AtomicBoolean();
    }

    public final void d(CompletableCache.InnerCompletableCache completableCache$InnerCompletableCache0) {
        CompletableCache.InnerCompletableCache[] arr_completableCache$InnerCompletableCache1;
        while(true) {
            AtomicReference atomicReference0 = this.c;
            CompletableCache.InnerCompletableCache[] arr_completableCache$InnerCompletableCache = (CompletableCache.InnerCompletableCache[])atomicReference0.get();
            int v = arr_completableCache$InnerCompletableCache.length;
            if(v == 0) {
                return;
            }
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_completableCache$InnerCompletableCache[v1] == completableCache$InnerCompletableCache0) {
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
                arr_completableCache$InnerCompletableCache1 = e.f;
            }
            else {
                CompletableCache.InnerCompletableCache[] arr_completableCache$InnerCompletableCache2 = new CompletableCache.InnerCompletableCache[v - 1];
                System.arraycopy(arr_completableCache$InnerCompletableCache, 0, arr_completableCache$InnerCompletableCache2, 0, v1);
                System.arraycopy(arr_completableCache$InnerCompletableCache, v1 + 1, arr_completableCache$InnerCompletableCache2, v1, v - v1 - 1);
                arr_completableCache$InnerCompletableCache1 = arr_completableCache$InnerCompletableCache2;
            }
            do {
                if(atomicReference0.compareAndSet(arr_completableCache$InnerCompletableCache, arr_completableCache$InnerCompletableCache1)) {
                    return;
                }
            }
            while(atomicReference0.get() == arr_completableCache$InnerCompletableCache);
        }
    }

    @Override  // v7.d
    public void onComplete() {
        CompletableCache.InnerCompletableCache[] arr_completableCache$InnerCompletableCache = (CompletableCache.InnerCompletableCache[])this.c.getAndSet(e.g);
        for(int v = 0; v < arr_completableCache$InnerCompletableCache.length; ++v) {
            CompletableCache.InnerCompletableCache completableCache$InnerCompletableCache0 = arr_completableCache$InnerCompletableCache[v];
            if(!completableCache$InnerCompletableCache0.get()) {
                completableCache$InnerCompletableCache0.downstream.onComplete();
            }
        }
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        this.e = throwable0;
        CompletableCache.InnerCompletableCache[] arr_completableCache$InnerCompletableCache = (CompletableCache.InnerCompletableCache[])this.c.getAndSet(e.g);
        for(int v = 0; v < arr_completableCache$InnerCompletableCache.length; ++v) {
            CompletableCache.InnerCompletableCache completableCache$InnerCompletableCache0 = arr_completableCache$InnerCompletableCache[v];
            if(!completableCache$InnerCompletableCache0.get()) {
                completableCache$InnerCompletableCache0.downstream.onError(throwable0);
            }
        }
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
    }

    @Override  // v7.a
    public final void subscribeActual(d d0) {
        CompletableCache.InnerCompletableCache completableCache$InnerCompletableCache0 = new CompletableCache.InnerCompletableCache(this, d0);
        d0.onSubscribe(completableCache$InnerCompletableCache0);
        while(true) {
            AtomicReference atomicReference0 = this.c;
            CompletableCache.InnerCompletableCache[] arr_completableCache$InnerCompletableCache = (CompletableCache.InnerCompletableCache[])atomicReference0.get();
            if(arr_completableCache$InnerCompletableCache == e.g) {
                Throwable throwable0 = this.e;
                if(throwable0 != null) {
                    d0.onError(throwable0);
                    return;
                }
                d0.onComplete();
                return;
            }
            CompletableCache.InnerCompletableCache[] arr_completableCache$InnerCompletableCache1 = new CompletableCache.InnerCompletableCache[arr_completableCache$InnerCompletableCache.length + 1];
            System.arraycopy(arr_completableCache$InnerCompletableCache, 0, arr_completableCache$InnerCompletableCache1, 0, arr_completableCache$InnerCompletableCache.length);
            arr_completableCache$InnerCompletableCache1[arr_completableCache$InnerCompletableCache.length] = completableCache$InnerCompletableCache0;
            do {
                if(atomicReference0.compareAndSet(arr_completableCache$InnerCompletableCache, arr_completableCache$InnerCompletableCache1)) {
                    if(completableCache$InnerCompletableCache0.isDisposed()) {
                        this.d(completableCache$InnerCompletableCache0);
                    }
                    if(this.d.compareAndSet(false, true)) {
                        this.b.subscribe(this);
                    }
                    return;
                }
            }
            while(atomicReference0.get() == arr_completableCache$InnerCompletableCache);
        }
    }
}

