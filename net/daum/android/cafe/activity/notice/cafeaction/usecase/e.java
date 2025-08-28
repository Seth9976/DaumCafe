package net.daum.android.cafe.activity.notice.cafeaction.usecase;

import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.activity.notice.cafeaction.c;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class e extends BaseUseCase {
    public static final int $stable = 8;
    public final c a;

    public e(c c0) {
        A.checkNotNullParameter(c0, "repository");
        super();
        this.a = c0;
    }

    public final h invoke(String s) {
        A.checkNotNullParameter(s, "content");
        return BaseUseCase.toAsyncState$default(this, this.a.resetAllNotice(s), false, 1, null);
    }
}

