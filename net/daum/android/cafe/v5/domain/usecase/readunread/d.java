package net.daum.android.cafe.v5.domain.usecase.readunread;

import Dc.c;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.v5.data.repository.r;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class d extends BaseUseCase {
    public static final int $stable = 8;
    public final c a;

    public d(c c0) {
        A.checkNotNullParameter(c0, "repository");
        super();
        this.a = c0;
    }

    public final h asFlow(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        return new net.daum.android.cafe.v5.domain.usecase.readunread.c(((r)this.a).getLatestCommentId(readUnreadCheckable0));
    }

    public final Object invoke(ReadUnreadCheckable readUnreadCheckable0, kotlin.coroutines.d d0) {
        return j.first(this.asFlow(readUnreadCheckable0), d0);
    }
}

