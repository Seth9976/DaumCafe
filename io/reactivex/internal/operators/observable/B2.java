package io.reactivex.internal.operators.observable;

import A7.o;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.SequentialDisposable;
import v7.F;
import v7.H;

public final class b2 implements H {
    public final H b;
    public final o c;
    public final boolean d;
    public final SequentialDisposable e;
    public boolean f;
    public boolean g;

    public b2(H h0, o o0, boolean z) {
        super();
        this.b = h0;
        this.c = o0;
        this.d = z;
        this.e = new SequentialDisposable();
    }

    @Override  // v7.H
    public void onComplete() {
        if(this.g) {
            return;
        }
        this.g = true;
        this.f = true;
        this.b.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        F f0;
        H h0 = this.b;
        if(this.f) {
            if(this.g) {
                a.onError(throwable0);
                return;
            }
            h0.onError(throwable0);
            return;
        }
        this.f = true;
        if(this.d && !(throwable0 instanceof Exception)) {
            h0.onError(throwable0);
            return;
        }
        try {
            f0 = (F)this.c.apply(throwable0);
        }
        catch(Throwable throwable1) {
            c.throwIfFatal(throwable1);
            h0.onError(new CompositeException(new Throwable[]{throwable0, throwable1}));
            return;
        }
        if(f0 == null) {
            NullPointerException nullPointerException0 = new NullPointerException("Observable is null");
            nullPointerException0.initCause(throwable0);
            h0.onError(nullPointerException0);
            return;
        }
        f0.subscribe(this);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(this.g) {
            return;
        }
        this.b.onNext(object0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        this.e.replace(b0);
    }
}

