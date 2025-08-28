package io.reactivex.internal.operators.observable;

import A7.q;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import v7.H;

public final class w3 implements b, H {
    public final H b;
    public final q c;
    public b d;
    public boolean e;

    public w3(H h0, q q0) {
        super();
        this.b = h0;
        this.c = q0;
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
        if(!this.e) {
            this.e = true;
            this.b.onComplete();
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(!this.e) {
            this.e = true;
            this.b.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(!this.e) {
            H h0 = this.b;
            h0.onNext(object0);
            try {
                if(this.c.test(object0)) {
                    goto label_10;
                }
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                this.d.dispose();
                this.onError(throwable0);
            }
            return;
        label_10:
            this.e = true;
            this.d.dispose();
            h0.onComplete();
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.d, b0)) {
            this.d = b0;
            this.b.onSubscribe(this);
        }
    }
}

