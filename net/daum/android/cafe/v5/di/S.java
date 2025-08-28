package net.daum.android.cafe.v5.di;

import Hb.e;
import dagger.internal.b;
import dagger.internal.d;

public final class s implements b {
    public s() {
        super();
    }

    public static s create() {
        return r.a;
    }

    public e get() {
        return s.provideCafeApi();
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public static e provideCafeApi() {
        return (e)d.checkNotNullFromProvides(o.INSTANCE.provideCafeApi());
    }
}

