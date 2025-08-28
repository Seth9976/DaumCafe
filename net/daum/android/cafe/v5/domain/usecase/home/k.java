package net.daum.android.cafe.v5.domain.usecase.home;

import Dc.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class k extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public k(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(String s, String s1, int v) {
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).getMainHomeList(s, s1, v), false, 1, null);
    }

    public static kotlinx.coroutines.flow.h invoke$default(k k0, String s, String s1, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = null;
        }
        if((v1 & 2) != 0) {
            s1 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        return k0.invoke(s, s1, v);
    }
}

