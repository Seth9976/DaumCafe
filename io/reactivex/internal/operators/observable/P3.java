package io.reactivex.internal.operators.observable;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import v7.H;

public final class p3 implements b, H {
    public final H b;
    public boolean c;
    public b d;
    public long e;

    public p3(H h0, long v) {
        super();
        this.b = h0;
        this.e = v;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.d.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.d.isDisposed();
    }

    @Override  // v7.H
    public void onComplete() {
        if(!this.c) {
            this.c = true;
            this.d.dispose();
            this.b.onComplete();
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.c) {
            a.onError(throwable0);
            return;
        }
        this.c = true;
        this.d.dispose();
        this.b.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(!this.c) {
            long v = this.e;
            this.e = v - 1L;
            if(v > 0L) {
                this.b.onNext(object0);
                if(v - 1L == 0L) {
                    this.onComplete();
                }
            }
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.d, b0)) {
            this.d = b0;
            H h0 = this.b;
            if(Long.compare(this.e, 0L) == 0) {
                this.c = true;
                b0.dispose();
                EmptyDisposable.complete(h0);
                return;
            }
            h0.onSubscribe(this);
        }
    }
}

