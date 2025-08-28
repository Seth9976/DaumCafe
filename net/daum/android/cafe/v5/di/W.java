package net.daum.android.cafe.v5.di;

import dagger.internal.b;
import dagger.internal.d;
import ub.c;

public final class w implements b {
    public w() {
        super();
    }

    public static w create() {
        return v.a;
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public c get() {
        return w.provideCafeKeUploadApi();
    }

    public static c provideCafeKeUploadApi() {
        return (c)d.checkNotNullFromProvides(o.INSTANCE.provideCafeKeUploadApi());
    }
}

