package net.daum.android.cafe.v5.domain.usecase.shot;

import Dc.j;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeSearchShotRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class b extends BaseUseCase {
    public static final int $stable = 8;
    public final j a;

    public b(j j0) {
        A.checkNotNullParameter(j0, "repository");
        super();
        this.a = j0;
    }

    public final Object invoke(String s, d d0) {
        Object object0 = ((OcafeSearchShotRepositoryImpl)this.a).deleteRecentShotQuery(s, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

