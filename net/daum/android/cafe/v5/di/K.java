package net.daum.android.cafe.v5.di;

import android.os.Handler;
import dagger.internal.b;
import dagger.internal.d;

public final class k implements b {
    public k() {
        super();
    }

    public static k create() {
        return j.a;
    }

    public Handler get() {
        return k.provideMainHandler();
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public static Handler provideMainHandler() {
        return (Handler)d.checkNotNullFromProvides(h.INSTANCE.provideMainHandler());
    }
}

