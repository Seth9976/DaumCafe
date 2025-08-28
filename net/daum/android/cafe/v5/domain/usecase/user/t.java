package net.daum.android.cafe.v5.domain.usecase.user;

import Dc.g;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.data.repository.OcafeDevNoneRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class t extends BaseUseCase {
    public static final int $stable = 8;
    public final g a;

    public t(g g0) {
        A.checkNotNullParameter(g0, "repository");
        super();
        this.a = g0;
    }

    public final g getRepository() {
        return this.a;
    }

    public final h invoke(String s) {
        A.checkNotNullParameter(s, "profileId");
        return BaseUseCase.toAsyncState$default(this, ((OcafeDevNoneRepositoryImpl)this.a).restoreHideUserProfile(s), false, 1, null);
    }
}

