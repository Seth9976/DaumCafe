package net.daum.android.cafe.v5.domain.usecase.user;

import Dc.h;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class u extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public u(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final Object invoke(String s, long v, boolean z, d d0) {
        Object object0 = ((OcafeRepositoryImpl)this.a).setTableEntered(s, v, z, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

