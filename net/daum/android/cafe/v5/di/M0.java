package net.daum.android.cafe.v5.di;

import dagger.internal.b;
import dagger.internal.d;
import dagger.internal.e;
import net.daum.android.cafe.feature.login.di.LoginComponentManager;

public final class m0 implements b {
    public final e a;

    public m0(e e0) {
        super();
        this.a = e0;
    }

    public static m0 create(e e0) {
        return new m0(e0);
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public r0 get() {
        return m0.provideDataStore(((LoginComponentManager)this.a.get()));
    }

    public static r0 provideDataStore(LoginComponentManager loginComponentManager0) {
        return (r0)d.checkNotNullFromProvides(DataStoreModule.INSTANCE.provideDataStore(loginComponentManager0));
    }
}

