package io.reactivex.internal.operators.observable;

import A7.o;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.observers.g;
import java.util.concurrent.atomic.AtomicReference;
import v7.F;
import v7.H;

public final class e0 implements b, H {
    public final g b;
    public final o c;
    public b d;
    public final AtomicReference e;
    public volatile long f;
    public boolean g;

    public e0(g g0, o o0) {
        super();
        this.e = new AtomicReference();
        this.b = g0;
        this.c = o0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.d.dispose();
        DisposableHelper.dispose(this.e);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.d.isDisposed();
    }

    @Override  // v7.H
    public void onComplete() {
        if(this.g) {
            return;
        }
        this.g = true;
        AtomicReference atomicReference0 = this.e;
        b b0 = (b)atomicReference0.get();
        if(b0 != DisposableHelper.DISPOSED) {
            if(((d0)b0) != null) {
                ((d0)b0).a();
            }
            DisposableHelper.dispose(atomicReference0);
            this.b.onComplete();
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        DisposableHelper.dispose(this.e);
        this.b.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        F f0;
        if(this.g) {
            return;
        }
        long v = this.f + 1L;
        this.f = v;
        b b0 = (b)this.e.get();
        if(b0 != null) {
            b0.dispose();
        }
        try {
            f0 = (F)N.requireNonNull(this.c.apply(object0), "The ObservableSource supplied is null");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.dispose();
            this.b.onError(throwable0);
            return;
        }
        d0 d00 = new d0(this, v, object0);
        AtomicReference atomicReference0 = this.e;
        do {
            if(atomicReference0.compareAndSet(b0, d00)) {
                f0.subscribe(d00);
                return;
            }
        }
        while(atomicReference0.get() == b0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.d, b0)) {
            this.d = b0;
            this.b.onSubscribe(this);
        }
    }
}

