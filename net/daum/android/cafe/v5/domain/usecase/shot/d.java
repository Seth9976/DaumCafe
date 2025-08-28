package net.daum.android.cafe.v5.domain.usecase.shot;

import Dc.j;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.data.repository.OcafeSearchShotRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class d extends BaseUseCase {
    public static final int $stable;
    public static final c Companion;
    public final j a;

    static {
        d.Companion = new c(null);
        d.$stable = 8;
    }

    public d(j j0) {
        A.checkNotNullParameter(j0, "repository");
        super();
        this.a = j0;
    }

    public final h invoke() {
        return ((OcafeSearchShotRepositoryImpl)this.a).getRecentShotQueries(20);
    }
}

