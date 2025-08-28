package net.daum.android.cafe.activity.popular.usecase;

import Ia.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class d extends BaseUseCase {
    public static final int $stable = 8;
    public final a a;

    public d(a a0) {
        A.checkNotNullParameter(a0, "popularApi");
        super();
        this.a = a0;
    }

    public final h invoke(String s, int v) {
        A.checkNotNullParameter(s, "sort");
        return BaseUseCase.toAsyncState$default(this, this.a.loadTableList(s, v), false, 1, null);
    }
}

