package net.daum.android.cafe.v5.di;

import dagger.internal.b;
import dagger.internal.d;
import dagger.internal.e;
import net.daum.android.cafe.db.CafeDatabase;
import net.daum.android.cafe.db.history.visit.VisitLogDao;

public final class j0 implements b {
    public final e a;

    public j0(e e0) {
        super();
        this.a = e0;
    }

    public static j0 create(e e0) {
        return new j0(e0);
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public VisitLogDao get() {
        return j0.provideVisitLogDao(((CafeDatabase)this.a.get()));
    }

    public static VisitLogDao provideVisitLogDao(CafeDatabase cafeDatabase0) {
        return (VisitLogDao)d.checkNotNullFromProvides(o.INSTANCE.provideVisitLogDao(cafeDatabase0));
    }
}

