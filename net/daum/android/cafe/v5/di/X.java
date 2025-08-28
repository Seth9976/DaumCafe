package net.daum.android.cafe.v5.di;

import Lb.a;
import dagger.internal.b;
import dagger.internal.d;
import dagger.internal.e;
import net.daum.android.cafe.db.CafeDatabase;

public final class x implements b {
    public final e a;

    public x(e e0) {
        super();
        this.a = e0;
    }

    public static x create(e e0) {
        return new x(e0);
    }

    public a get() {
        return x.provideCafeReadUnreadHistoryDao(((CafeDatabase)this.a.get()));
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public static a provideCafeReadUnreadHistoryDao(CafeDatabase cafeDatabase0) {
        return (a)d.checkNotNullFromProvides(o.INSTANCE.provideCafeReadUnreadHistoryDao(cafeDatabase0));
    }
}

