package io.reactivex.internal.operators.observable;

import A7.o;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.i;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import v7.F;
import v7.H;

final class ObservableWithLatestFromMany.WithLatestFromObserver extends AtomicInteger implements b, H {
    final o combiner;
    volatile boolean done;
    final H downstream;
    final AtomicThrowable error;
    final ObservableWithLatestFromMany.WithLatestInnerObserver[] observers;
    private static final long serialVersionUID = 0x15E3C5E57E438349L;
    final AtomicReference upstream;
    final AtomicReferenceArray values;

    public ObservableWithLatestFromMany.WithLatestFromObserver(H h0, o o0, int v) {
        super();
        this.downstream = h0;
        this.combiner = o0;
        ObservableWithLatestFromMany.WithLatestInnerObserver[] arr_observableWithLatestFromMany$WithLatestInnerObserver = new ObservableWithLatestFromMany.WithLatestInnerObserver[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_observableWithLatestFromMany$WithLatestInnerObserver[v1] = new ObservableWithLatestFromMany.WithLatestInnerObserver(this, v1);
        }
        this.observers = arr_observableWithLatestFromMany$WithLatestInnerObserver;
        this.values = new AtomicReferenceArray(v);
        this.upstream = new AtomicReference();
        this.error = new AtomicThrowable();
    }

    public void cancelAllBut(int v) {
        ObservableWithLatestFromMany.WithLatestInnerObserver[] arr_observableWithLatestFromMany$WithLatestInnerObserver = this.observers;
        for(int v1 = 0; v1 < arr_observableWithLatestFromMany$WithLatestInnerObserver.length; ++v1) {
            if(v1 != v) {
                arr_observableWithLatestFromMany$WithLatestInnerObserver[v1].dispose();
            }
        }
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        ObservableWithLatestFromMany.WithLatestInnerObserver[] arr_observableWithLatestFromMany$WithLatestInnerObserver = this.observers;
        for(int v = 0; v < arr_observableWithLatestFromMany$WithLatestInnerObserver.length; ++v) {
            arr_observableWithLatestFromMany$WithLatestInnerObserver[v].dispose();
        }
    }

    public void innerComplete(int v, boolean z) {
        if(!z) {
            this.done = true;
            this.cancelAllBut(v);
            i.onComplete(this.downstream, this, this.error);
        }
    }

    public void innerError(int v, Throwable throwable0) {
        this.done = true;
        DisposableHelper.dispose(this.upstream);
        this.cancelAllBut(v);
        i.onError(this.downstream, throwable0, this, this.error);
    }

    public void innerNext(int v, Object object0) {
        this.values.set(v, object0);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.upstream.get()));
    }

    @Override  // v7.H
    public void onComplete() {
        if(!this.done) {
            this.done = true;
            this.cancelAllBut(-1);
            i.onComplete(this.downstream, this, this.error);
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.done) {
            a.onError(throwable0);
            return;
        }
        this.done = true;
        this.cancelAllBut(-1);
        i.onError(this.downstream, throwable0, this, this.error);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        Object object2;
        if(this.done) {
            return;
        }
        AtomicReferenceArray atomicReferenceArray0 = this.values;
        int v = atomicReferenceArray0.length();
        Object[] arr_object = new Object[v + 1];
        int v1 = 0;
        arr_object[0] = object0;
        while(v1 < v) {
            Object object1 = atomicReferenceArray0.get(v1);
            if(object1 == null) {
                return;
            }
            ++v1;
            arr_object[v1] = object1;
        }
        try {
            object2 = N.requireNonNull(this.combiner.apply(arr_object), "combiner returned a null value");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.dispose();
            this.onError(throwable0);
            return;
        }
        i.onNext(this.downstream, object2, this, this.error);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this.upstream, b0);
    }

    public void subscribe(F[] arr_f, int v) {
        ObservableWithLatestFromMany.WithLatestInnerObserver[] arr_observableWithLatestFromMany$WithLatestInnerObserver = this.observers;
        AtomicReference atomicReference0 = this.upstream;
        for(int v1 = 0; v1 < v && !DisposableHelper.isDisposed(((b)atomicReference0.get())) && !this.done; ++v1) {
            arr_f[v1].subscribe(arr_observableWithLatestFromMany$WithLatestInnerObserver[v1]);
        }
    }
}

