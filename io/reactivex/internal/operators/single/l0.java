package io.reactivex.internal.operators.single;

import A7.o;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import v7.Q;

public final class l0 implements Q {
    public final Q b;
    public final m0 c;

    public l0(m0 m00, Q q0) {
        super();
        this.c = m00;
        this.b = q0;
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        Object object0;
        m0 m00 = this.c;
        o o0 = m00.c;
        Q q0 = this.b;
        if(o0 == null) {
            object0 = m00.d;
        }
        else {
            try {
                object0 = o0.apply(throwable0);
            }
            catch(Throwable throwable1) {
                c.throwIfFatal(throwable1);
                q0.onError(new CompositeException(new Throwable[]{throwable0, throwable1}));
                return;
            }
        }
        if(object0 == null) {
            NullPointerException nullPointerException0 = new NullPointerException("Value supplied was null");
            nullPointerException0.initCause(throwable0);
            q0.onError(nullPointerException0);
            return;
        }
        q0.onSuccess(object0);
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        this.b.onSubscribe(b0);
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        this.b.onSuccess(object0);
    }
}

