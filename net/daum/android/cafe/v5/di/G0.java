package net.daum.android.cafe.v5.di;

import E9.a;
import dagger.internal.b;
import dagger.internal.d;

public final class g0 implements b {
    public g0() {
        super();
    }

    public static g0 create() {
        return f0.a;
    }

    public a get() {
        return g0.provideSearchContentsApi();
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public static a provideSearchContentsApi() {
        return (a)d.checkNotNullFromProvides(o.INSTANCE.provideSearchContentsApi());
    }
}

