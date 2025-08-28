package net.daum.android.cafe.v5.di;

import android.content.Context;
import dagger.internal.b;
import dagger.internal.d;
import dagger.internal.e;
import net.daum.android.cafe.db.CafeDatabase;

public final class u0 implements b {
    public final e a;

    public u0(e e0) {
        super();
        this.a = e0;
    }

    public static u0 create(e e0) {
        return new u0(e0);
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public CafeDatabase get() {
        return u0.providesCafeDatabase(((Context)this.a.get()));
    }

    public static CafeDatabase providesCafeDatabase(Context context0) {
        return (CafeDatabase)d.checkNotNullFromProvides(s0.INSTANCE.providesCafeDatabase(context0));
    }
}

