package net.daum.android.cafe.v5.domain.usecase.home;

import Dc.f;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class g extends BaseUseCase {
    public static final int $stable = 8;
    public final f a;

    public g(f f0) {
        A.checkNotNullParameter(f0, "repository");
        super();
        this.a = f0;
    }

    public final f getRepository() {
        return this.a;
    }

    public final h invoke(boolean z) {
        return BaseUseCase.toAsyncState$default(this, ((HomeRepositoryImpl)this.a).getHomeQuickIcons(z), false, 1, null);
    }
}

