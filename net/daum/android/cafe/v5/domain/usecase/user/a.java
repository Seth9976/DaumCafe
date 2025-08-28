package net.daum.android.cafe.v5.domain.usecase.user;

import Dc.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class a extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public a(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(String s) {
        A.checkNotNullParameter(s, "keyword");
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).checkToDuplicateProfileName(s), false, 1, null);
    }
}

