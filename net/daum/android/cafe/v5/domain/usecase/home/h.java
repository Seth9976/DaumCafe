package net.daum.android.cafe.v5.domain.usecase.home;

import Dc.f;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class h extends BaseUseCase {
    public static final int $stable = 8;
    public final f a;

    public h(f f0) {
        A.checkNotNullParameter(f0, "repository");
        super();
        this.a = f0;
    }

    public final f getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke() {
        return BaseUseCase.toAsyncState$default(this, ((HomeRepositoryImpl)this.a).getTrends(), false, 1, null);
    }
}

