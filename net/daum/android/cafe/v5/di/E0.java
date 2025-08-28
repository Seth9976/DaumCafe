package net.daum.android.cafe.v5.di;

import dagger.internal.b;
import dagger.internal.d;
import net.daum.android.cafe.external.retrofit.RetrofitManager;

public final class e0 implements b {
    public e0() {
        super();
    }

    public static e0 create() {
        return d0.a;
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public RetrofitManager get() {
        return e0.provideRetrofitManager();
    }

    public static RetrofitManager provideRetrofitManager() {
        return (RetrofitManager)d.checkNotNullFromProvides(o.INSTANCE.provideRetrofitManager());
    }
}

