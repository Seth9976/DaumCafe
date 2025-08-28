package net.daum.android.cafe.v5.domain.usecase.user;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class h extends BaseUseCase {
    public static final int $stable = 8;
    public final Dc.h a;

    public h(Dc.h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final Dc.h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(String s) {
        A.checkNotNullParameter(s, "profileId");
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).getOcafeCertifiedProfile(s), false, 1, null);
    }
}

