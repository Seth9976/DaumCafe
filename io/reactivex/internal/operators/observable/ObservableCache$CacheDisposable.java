package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

final class ObservableCache.CacheDisposable extends AtomicInteger implements b {
    volatile boolean disposed;
    final H downstream;
    long index;
    L node;
    int offset;
    final M parent;
    private static final long serialVersionUID = 0x5DF4BA2BA2D80AFAL;

    public ObservableCache.CacheDisposable(H h0, M m0) {
        super();
        this.downstream = h0;
        this.parent = m0;
        this.node = m0.g;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        ObservableCache.CacheDisposable[] arr_observableCache$CacheDisposable1;
        if(!this.disposed) {
            this.disposed = true;
            M m0 = this.parent;
            while(true) {
                AtomicReference atomicReference0 = m0.e;
                ObservableCache.CacheDisposable[] arr_observableCache$CacheDisposable = (ObservableCache.CacheDisposable[])atomicReference0.get();
                int v = arr_observableCache$CacheDisposable.length;
                if(v == 0) {
                    break;
                }
                int v1 = 0;
                while(true) {
                    if(v1 < v) {
                        if(arr_observableCache$CacheDisposable[v1] == this) {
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
                if(v1 >= 0) {
                    if(v == 1) {
                        arr_observableCache$CacheDisposable1 = M.l;
                    }
                    else {
                        ObservableCache.CacheDisposable[] arr_observableCache$CacheDisposable2 = new ObservableCache.CacheDisposable[v - 1];
                        System.arraycopy(arr_observableCache$CacheDisposable, 0, arr_observableCache$CacheDisposable2, 0, v1);
                        System.arraycopy(arr_observableCache$CacheDisposable, v1 + 1, arr_observableCache$CacheDisposable2, v1, v - v1 - 1);
                        arr_observableCache$CacheDisposable1 = arr_observableCache$CacheDisposable2;
                    }
                label_22:
                    if(!atomicReference0.compareAndSet(arr_observableCache$CacheDisposable, arr_observableCache$CacheDisposable1)) {
                        if(atomicReference0.get() != arr_observableCache$CacheDisposable) {
                            continue;
                        }
                        if(false) {
                            break;
                        }
                        goto label_22;
                    }
                }
                break;
            }
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.disposed;
    }
}

