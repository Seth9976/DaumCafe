package net.daum.android.cafe.v5.domain.usecase.home;

import Dc.h;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class d extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public d(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(int v, List list0) {
        A.checkNotNullParameter(list0, "tableIds");
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).getCategoryOtablesMorePage(v, list0), false, 1, null);
    }
}

