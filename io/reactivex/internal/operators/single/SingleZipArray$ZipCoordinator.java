package io.reactivex.internal.operators.single;

import A7.o;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.functions.N;
import java.util.concurrent.atomic.AtomicInteger;
import v7.Q;

final class SingleZipArray.ZipCoordinator extends AtomicInteger implements b {
    final Q downstream;
    final SingleZipArray.ZipSingleObserver[] observers;
    private static final long serialVersionUID = 0xB2E1D6EAC4FBD957L;
    final Object[] values;
    final o zipper;

    public SingleZipArray.ZipCoordinator(Q q0, int v, o o0) {
        super(v);
        this.downstream = q0;
        this.zipper = o0;
        SingleZipArray.ZipSingleObserver[] arr_singleZipArray$ZipSingleObserver = new SingleZipArray.ZipSingleObserver[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_singleZipArray$ZipSingleObserver[v1] = new SingleZipArray.ZipSingleObserver(this, v1);
        }
        this.observers = arr_singleZipArray$ZipSingleObserver;
        this.values = new Object[v];
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(this.getAndSet(0) > 0) {
            SingleZipArray.ZipSingleObserver[] arr_singleZipArray$ZipSingleObserver = this.observers;
            for(int v = 0; v < arr_singleZipArray$ZipSingleObserver.length; ++v) {
                arr_singleZipArray$ZipSingleObserver[v].dispose();
            }
        }
    }

    public void disposeExcept(int v) {
        SingleZipArray.ZipSingleObserver[] arr_singleZipArray$ZipSingleObserver = this.observers;
        for(int v1 = 0; v1 < v; ++v1) {
            arr_singleZipArray$ZipSingleObserver[v1].dispose();
        }
        while(true) {
            ++v;
            if(v >= arr_singleZipArray$ZipSingleObserver.length) {
                break;
            }
            arr_singleZipArray$ZipSingleObserver[v].dispose();
        }
    }

    public void innerError(Throwable throwable0, int v) {
        if(this.getAndSet(0) > 0) {
            this.disposeExcept(v);
            this.downstream.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }

    public void innerSuccess(Object object0, int v) {
        Object object1;
        this.values[v] = object0;
        if(this.decrementAndGet() == 0) {
            try {
                object1 = N.requireNonNull(this.zipper.apply(this.values), "The zipper returned a null value");
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                this.downstream.onError(throwable0);
                return;
            }
            this.downstream.onSuccess(object1);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() <= 0;
    }
}

