package net.daum.android.cafe.v5.di;

import Hb.C;
import dagger.internal.b;
import dagger.internal.d;

public final class i0 implements b {
    public i0() {
        super();
    }

    public static i0 create() {
        return h0.a;
    }

    public C get() {
        return i0.provideV5SearchApi();
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public static C provideV5SearchApi() {
        return (C)d.checkNotNullFromProvides(o.INSTANCE.provideV5SearchApi());
    }
}

