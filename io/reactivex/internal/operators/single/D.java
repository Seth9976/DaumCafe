package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.functions.M;
import v7.Q;

public final class d implements Q {
    public final Q b;
    public final e c;

    public d(e e0, Q q0) {
        super();
        this.c = e0;
        this.b = q0;
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        this.b.onError(throwable0);
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        this.b.onSubscribe(b0);
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        boolean z;
        Q q0;
        try {
            q0 = this.b;
            z = ((M)this.c.d).test(object0, this.c.c);
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            q0.onError(throwable0);
            return;
        }
        q0.onSuccess(Boolean.valueOf(z));
    }
}

