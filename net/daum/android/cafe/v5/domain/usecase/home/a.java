package net.daum.android.cafe.v5.domain.usecase.home;

import Dc.g;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.data.repository.OcafeDevNoneRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class a extends BaseUseCase {
    public static final int $stable = 8;
    public final g a;

    public a(g g0) {
        A.checkNotNullParameter(g0, "repository");
        super();
        this.a = g0;
    }

    public final g getRepository() {
        return this.a;
    }

    public final h invoke() {
        return BaseUseCase.toAsyncState$default(this, ((OcafeDevNoneRepositoryImpl)this.a).cancelAgreeAccTerms(), false, 1, null);
    }
}

