package net.daum.android.cafe.v5.di;

import Ia.a;
import dagger.internal.b;
import dagger.internal.d;

public final class c0 implements b {
    public c0() {
        super();
    }

    public static c0 create() {
        return b0.a;
    }

    public a get() {
        return c0.providePopularApi();
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public static a providePopularApi() {
        return (a)d.checkNotNullFromProvides(o.INSTANCE.providePopularApi());
    }
}

