package net.daum.android.cafe.v5.di;

import dagger.internal.b;
import dagger.internal.d;

public final class z implements b {
    public z() {
        super();
    }

    public static z create() {
        return y.a;
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public ub.b get() {
        return z.provideCafeWriteArticleApi();
    }

    public static ub.b provideCafeWriteArticleApi() {
        return (ub.b)d.checkNotNullFromProvides(o.INSTANCE.provideCafeWriteArticleApi());
    }
}

