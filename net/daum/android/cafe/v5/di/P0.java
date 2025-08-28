package net.daum.android.cafe.v5.di;

import dagger.internal.b;
import dagger.internal.d;
import dagger.internal.e;
import kotlinx.coroutines.V;

public final class p0 implements b {
    public final e a;
    public final e b;

    public p0(e e0, e e1) {
        super();
        this.a = e0;
        this.b = e1;
    }

    public static p0 create(e e0, e e1) {
        return new p0(e0, e1);
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public net.daum.android.cafe.util.setting.b get() {
        return p0.provideRecentShotQueryDataStore(((r0)this.a.get()), ((V)this.b.get()));
    }

    public static net.daum.android.cafe.util.setting.b provideRecentShotQueryDataStore(r0 r00, V v0) {
        return (net.daum.android.cafe.util.setting.b)d.checkNotNullFromProvides(DataStoreModule.INSTANCE.provideRecentShotQueryDataStore(r00, v0));
    }
}

