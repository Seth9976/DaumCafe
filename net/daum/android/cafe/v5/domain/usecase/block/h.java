package net.daum.android.cafe.v5.domain.usecase.block;

import kotlin.coroutines.d;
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

    public final Object invoke(String s, d d0) {
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).unblockProfile(s), false, 1, null);
    }
}

