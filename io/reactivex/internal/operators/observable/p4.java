package io.reactivex.internal.operators.observable;

import A7.c;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import java.util.Iterator;
import v7.H;

public final class p4 implements b, H {
    public final H b;
    public final Iterator c;
    public final c d;
    public b e;
    public boolean f;

    public p4(H h0, Iterator iterator0, c c0) {
        super();
        this.b = h0;
        this.c = iterator0;
        this.d = c0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.e.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.e.isDisposed();
    }

    @Override  // v7.H
    public void onComplete() {
        if(this.f) {
            return;
        }
        this.f = true;
        this.b.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.f) {
            a.onError(throwable0);
            return;
        }
        this.f = true;
        this.b.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        Object object3;
        Object object2;
        H h0 = this.b;
        Iterator iterator0 = this.c;
        if(this.f) {
            return;
        }
        try {
            Object object1 = iterator0.next();
            object2 = N.requireNonNull(object1, "The iterator returned a null value");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.f = true;
            this.e.dispose();
            h0.onError(throwable0);
            return;
        }
        try {
            object3 = N.requireNonNull(this.d.apply(object0, object2), "The zipper function returned a null value");
        }
        catch(Throwable throwable1) {
            io.reactivex.exceptions.c.throwIfFatal(throwable1);
            this.f = true;
            this.e.dispose();
            h0.onError(throwable1);
            return;
        }
        h0.onNext(object3);
        try {
            if(!iterator0.hasNext()) {
                goto label_30;
            }
        }
        catch(Throwable throwable2) {
            io.reactivex.exceptions.c.throwIfFatal(throwable2);
            this.f = true;
            this.e.dispose();
            h0.onError(throwable2);
        }
        return;
    label_30:
        this.f = true;
        this.e.dispose();
        h0.onComplete();
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.e, b0)) {
            this.e = b0;
            this.b.onSubscribe(this);
        }
    }
}

