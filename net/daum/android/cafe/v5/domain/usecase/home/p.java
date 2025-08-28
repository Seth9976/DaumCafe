package net.daum.android.cafe.v5.domain.usecase.home;

import Dc.h;
import java.time.OffsetDateTime;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class p extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public p(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final Object invoke(d d0) {
        OffsetDateTime offsetDateTime0 = OffsetDateTime.now();
        A.checkNotNull(offsetDateTime0);
        Object object0 = ((OcafeRepositoryImpl)this.a).setProfileGuidePutOffTime(offsetDateTime0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

