package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import java.util.concurrent.Callable;
import v7.Q;
import v7.d;

public final class h0 implements d {
    public final Q b;
    public final i0 c;

    public h0(i0 i00, Q q0) {
        super();
        this.c = i00;
        this.b = q0;
    }

    @Override  // v7.d
    public void onComplete() {
        Object object0;
        i0 i00 = this.c;
        Callable callable0 = i00.c;
        Q q0 = this.b;
        if(callable0 == null) {
            object0 = i00.d;
        }
        else {
            try {
                object0 = callable0.call();
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                q0.onError(throwable0);
                return;
            }
        }
        if(object0 == null) {
            q0.onError(new NullPointerException("The value supplied is null"));
            return;
        }
        q0.onSuccess(object0);
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        this.b.onError(throwable0);
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        this.b.onSubscribe(b0);
    }
}

