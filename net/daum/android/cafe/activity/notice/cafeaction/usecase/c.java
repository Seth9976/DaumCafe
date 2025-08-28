package net.daum.android.cafe.activity.notice.cafeaction.usecase;

import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class c extends BaseUseCase {
    public static final int $stable = 8;
    public final net.daum.android.cafe.activity.notice.cafeaction.c a;

    public c(net.daum.android.cafe.activity.notice.cafeaction.c c0) {
        A.checkNotNullParameter(c0, "repository");
        super();
        this.a = c0;
    }

    public final h invoke() {
        return BaseUseCase.toAsyncState$default(this, new b(this.a.getCafeActionLists()), false, 1, null);
    }
}

