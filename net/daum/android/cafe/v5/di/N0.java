package net.daum.android.cafe.v5.di;

import dagger.internal.b;
import dagger.internal.d;
import dagger.internal.e;
import kotlinx.coroutines.V;
import net.daum.android.cafe.v5.domain.feature.i;

public final class n0 implements b {
    public final e a;
    public final e b;

    public n0(e e0, e e1) {
        super();
        this.a = e0;
        this.b = e1;
    }

    public static n0 create(e e0, e e1) {
        return new n0(e0, e1);
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public i get() {
        return n0.provideOcafeFavoriteGuideRepository(((r0)this.a.get()), ((V)this.b.get()));
    }

    public static i provideOcafeFavoriteGuideRepository(r0 r00, V v0) {
        return (i)d.checkNotNullFromProvides(DataStoreModule.INSTANCE.provideOcafeFavoriteGuideRepository(r00, v0));
    }
}

