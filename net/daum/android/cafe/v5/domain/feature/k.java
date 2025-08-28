package net.daum.android.cafe.v5.domain.feature;

import U7.l;
import java.time.OffsetDateTime;
import net.daum.android.cafe.model.OcafeFavoriteGuideLastShown;
import net.daum.android.cafe.model.OcafePostVisit;

public final class k implements l {
    public final int b;
    public final OffsetDateTime c;

    public k(OffsetDateTime offsetDateTime0, int v) {
        this.b = v;
        this.c = offsetDateTime0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        return this.b == 0 ? Boolean.valueOf(OcafeFavoriteGuideRepositoryImpl.removeOutdatedEntries.1.invokeSuspend$lambda$0(this.c, ((OcafePostVisit)object0))) : Boolean.valueOf(OcafeFavoriteGuideRepositoryImpl.removeOutdatedEntries.2.invokeSuspend$lambda$0(this.c, ((OcafeFavoriteGuideLastShown)object0)));
    }
}

