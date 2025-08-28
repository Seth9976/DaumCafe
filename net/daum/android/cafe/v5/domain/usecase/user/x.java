package net.daum.android.cafe.v5.domain.usecase.user;

import Dc.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class x extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public x(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(long v, String s) {
        A.checkNotNullParameter(s, "profileId");
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).unsuspendProfile(v, s), false, 1, null);
    }
}

