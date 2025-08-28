package net.daum.android.cafe.v5.domain.usecase.home;

import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class f extends BaseUseCase {
    public static final int $stable = 8;
    public final Dc.f a;

    public f(Dc.f f0) {
        A.checkNotNullParameter(f0, "repository");
        super();
        this.a = f0;
    }

    public final Dc.f getRepository() {
        return this.a;
    }

    public final h invoke(int v) {
        return this.toAsyncState(((HomeRepositoryImpl)this.a).getHomeItems(v), true);
    }
}

