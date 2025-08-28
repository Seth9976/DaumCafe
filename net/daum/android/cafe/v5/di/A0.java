package net.daum.android.cafe.v5.di;

import Y8.a;
import dagger.internal.b;
import dagger.internal.d;

public final class a0 implements b {
    public a0() {
        super();
    }

    public static a0 create() {
        return Z.a;
    }

    public a get() {
        return a0.providePageViewRepository();
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public static a providePageViewRepository() {
        return (a)d.checkNotNullFromProvides(o.INSTANCE.providePageViewRepository());
    }
}

