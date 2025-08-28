package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.N;
import java.util.Collection;
import java.util.concurrent.Callable;
import v7.H;

public final class w implements b, H {
    public final H b;
    public final int c;
    public final Callable d;
    public Collection e;
    public int f;
    public b g;

    public w(H h0, int v, Callable callable0) {
        super();
        this.b = h0;
        this.c = v;
        this.d = callable0;
    }

    public final boolean a() {
        try {
            this.e = (Collection)N.requireNonNull(this.d.call(), "Empty buffer supplied");
            return true;
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.e = null;
            b b0 = this.g;
            H h0 = this.b;
            if(b0 == null) {
                EmptyDisposable.error(throwable0, h0);
                return false;
            }
            b0.dispose();
            h0.onError(throwable0);
            return false;
        }
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.g.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.g.isDisposed();
    }

    @Override  // v7.H
    public void onComplete() {
        Collection collection0 = this.e;
        if(collection0 != null) {
            this.e = null;
            H h0 = this.b;
            if(!collection0.isEmpty()) {
                h0.onNext(collection0);
            }
            h0.onComplete();
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.e = null;
        this.b.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        Collection collection0 = this.e;
        if(collection0 != null) {
            collection0.add(object0);
            int v = this.f + 1;
            this.f = v;
            if(v >= this.c) {
                this.b.onNext(collection0);
                this.f = 0;
                this.a();
            }
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.g, b0)) {
            this.g = b0;
            this.b.onSubscribe(this);
        }
    }
}

