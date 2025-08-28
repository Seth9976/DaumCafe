package net.daum.android.cafe.v5.di;

import I9.e;
import dagger.internal.b;
import dagger.internal.d;

public final class z0 implements b {
    public final w0 a;

    public z0(w0 w00) {
        super();
        this.a = w00;
    }

    public static z0 create(w0 w00) {
        return new z0(w00);
    }

    public e get() {
        return z0.provideChatEventBus(this.a);
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public static e provideChatEventBus(w0 w00) {
        return (e)d.checkNotNullFromProvides(w00.provideChatEventBus());
    }
}

