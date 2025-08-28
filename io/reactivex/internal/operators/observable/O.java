package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicInteger;
import v7.F;
import v7.H;

public final class o implements b {
    public final H b;
    public final ObservableAmb.AmbInnerObserver[] c;
    public final AtomicInteger d;

    public o(H h0, int v) {
        super();
        this.d = new AtomicInteger();
        this.b = h0;
        this.c = new ObservableAmb.AmbInnerObserver[v];
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        AtomicInteger atomicInteger0 = this.d;
        if(atomicInteger0.get() != -1) {
            atomicInteger0.lazySet(-1);
            ObservableAmb.AmbInnerObserver[] arr_observableAmb$AmbInnerObserver = this.c;
            for(int v = 0; v < arr_observableAmb$AmbInnerObserver.length; ++v) {
                arr_observableAmb$AmbInnerObserver[v].dispose();
            }
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.d.get() == -1;
    }

    public void subscribe(F[] arr_f) {
        H h0;
        ObservableAmb.AmbInnerObserver[] arr_observableAmb$AmbInnerObserver = this.c;
        for(int v1 = 0; true; ++v1) {
            h0 = this.b;
            if(v1 >= arr_observableAmb$AmbInnerObserver.length) {
                break;
            }
            arr_observableAmb$AmbInnerObserver[v1] = new ObservableAmb.AmbInnerObserver(this, v1 + 1, h0);
        }
        AtomicInteger atomicInteger0 = this.d;
        atomicInteger0.lazySet(0);
        h0.onSubscribe(this);
        for(int v = 0; v < arr_observableAmb$AmbInnerObserver.length && atomicInteger0.get() == 0; ++v) {
            arr_f[v].subscribe(arr_observableAmb$AmbInnerObserver[v]);
        }
    }

    public boolean win(int v) {
        AtomicInteger atomicInteger0 = this.d;
        int v1 = atomicInteger0.get();
        if(v1 == 0) {
            if(atomicInteger0.compareAndSet(0, v)) {
                ObservableAmb.AmbInnerObserver[] arr_observableAmb$AmbInnerObserver = this.c;
                for(int v2 = 0; v2 < arr_observableAmb$AmbInnerObserver.length; ++v2) {
                    if(v2 + 1 != v) {
                        arr_observableAmb$AmbInnerObserver[v2].dispose();
                    }
                }
                return true;
            }
            return false;
        }
        return v1 == v;
    }
}

