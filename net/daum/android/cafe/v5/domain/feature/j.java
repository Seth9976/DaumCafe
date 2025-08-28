package net.daum.android.cafe.v5.domain.feature;

import U7.l;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.OcafeFavoriteGuideLastShown;
import net.daum.android.cafe.model.OcafePostVisit;

public final class j implements l {
    public final int b;
    public final OcafeFavoriteGuideRepositoryImpl c;
    public final long d;

    public j(OcafeFavoriteGuideRepositoryImpl ocafeFavoriteGuideRepositoryImpl0, long v, int v1) {
        this.b = v1;
        this.c = ocafeFavoriteGuideRepositoryImpl0;
        this.d = v;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((OcafeFavoriteGuideLastShown)object0), "it");
                return !A.areEqual(((OcafeFavoriteGuideLastShown)object0).getUserId(), this.c.a) || ((OcafeFavoriteGuideLastShown)object0).getTableId() != this.d ? false : true;
            }
            case 1: {
                A.checkNotNullParameter(((OcafePostVisit)object0), "it");
                return !A.areEqual(((OcafePostVisit)object0).getUserId(), this.c.a) || ((OcafePostVisit)object0).getTableId() != this.d ? false : true;
            }
            case 2: {
                A.checkNotNullParameter(((OcafePostVisit)object0), "it");
                return !A.areEqual(((OcafePostVisit)object0).getUserId(), this.c.a) || ((OcafePostVisit)object0).getTableId() != this.d ? false : true;
            }
            default: {
                A.checkNotNullParameter(((OcafeFavoriteGuideLastShown)object0), "it");
                return !A.areEqual(((OcafeFavoriteGuideLastShown)object0).getUserId(), this.c.a) || ((OcafeFavoriteGuideLastShown)object0).getTableId() != this.d ? false : true;
            }
        }
    }
}

