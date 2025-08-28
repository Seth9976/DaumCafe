package io.reactivex.internal.operators.observable;

import A7.o;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.functions.N;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import v7.F;
import v7.H;

final class ObservableZip.ZipCoordinator extends AtomicInteger implements b {
    volatile boolean cancelled;
    final boolean delayError;
    final H downstream;
    final n4[] observers;
    final Object[] row;
    private static final long serialVersionUID = 0x296842A962149C03L;
    final o zipper;

    public ObservableZip.ZipCoordinator(H h0, o o0, int v, boolean z) {
        super();
        this.downstream = h0;
        this.zipper = o0;
        this.observers = new n4[v];
        this.row = new Object[v];
        this.delayError = z;
    }

    public void cancel() {
        this.clear();
        this.cancelSources();
    }

    public void cancelSources() {
        n4[] arr_n4 = this.observers;
        for(int v = 0; v < arr_n4.length; ++v) {
            arr_n4[v].dispose();
        }
    }

    public boolean checkTerminated(boolean z, boolean z1, H h0, boolean z2, n4 n40) {
        if(this.cancelled) {
            this.cancel();
            return true;
        }
        if(z) {
            if(!z2) {
                Throwable throwable1 = n40.e;
                if(throwable1 != null) {
                    this.cancelled = true;
                    this.cancel();
                    h0.onError(throwable1);
                    return true;
                }
                if(z1) {
                    this.cancelled = true;
                    this.cancel();
                    h0.onComplete();
                    return true;
                }
            }
            else if(z1) {
                Throwable throwable0 = n40.e;
                this.cancelled = true;
                this.cancel();
                if(throwable0 != null) {
                    h0.onError(throwable0);
                    return true;
                }
                h0.onComplete();
                return true;
            }
        }
        return false;
    }

    public void clear() {
        n4[] arr_n4 = this.observers;
        for(int v = 0; v < arr_n4.length; ++v) {
            arr_n4[v].c.clear();
        }
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.cancelSources();
            if(this.getAndIncrement() == 0) {
                this.clear();
            }
        }
    }

    public void drain() {
        Object object2;
        if(this.getAndIncrement() != 0) {
            return;
        }
        n4[] arr_n4 = this.observers;
        H h0 = this.downstream;
        Object[] arr_object = this.row;
        boolean z = this.delayError;
        int v = 1;
        while(true) {
            int v2 = 0;
            int v3 = 0;
            for(int v1 = 0; v1 < arr_n4.length; ++v1) {
                n4 n40 = arr_n4[v1];
                if(arr_object[v3] == null) {
                    boolean z1 = n40.d;
                    Object object0 = n40.c.poll();
                    if(this.checkTerminated(z1, object0 == null, h0, z, n40)) {
                        return;
                    }
                    if(object0 == null) {
                        ++v2;
                    }
                    else {
                        arr_object[v3] = object0;
                    }
                }
                else if(n40.d && !z) {
                    Throwable throwable0 = n40.e;
                    if(throwable0 != null) {
                        this.cancelled = true;
                        this.cancel();
                        h0.onError(throwable0);
                        return;
                    }
                }
                ++v3;
            }
            if(v2 != 0) {
                v = this.addAndGet(-v);
                if(v != 0) {
                    continue;
                }
                return;
            }
            try {
                Object object1 = arr_object.clone();
                object2 = N.requireNonNull(this.zipper.apply(object1), "The zipper returned a null value");
            }
            catch(Throwable throwable1) {
                c.throwIfFatal(throwable1);
                this.cancel();
                h0.onError(throwable1);
                return;
            }
            h0.onNext(object2);
            Arrays.fill(arr_object, null);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    public void subscribe(F[] arr_f, int v) {
        n4[] arr_n4 = this.observers;
        for(int v2 = 0; v2 < arr_n4.length; ++v2) {
            arr_n4[v2] = new n4(this, v);
        }
        this.lazySet(0);
        this.downstream.onSubscribe(this);
        for(int v1 = 0; v1 < arr_n4.length && !this.cancelled; ++v1) {
            arr_f[v1].subscribe(arr_n4[v1]);
        }
    }
}

