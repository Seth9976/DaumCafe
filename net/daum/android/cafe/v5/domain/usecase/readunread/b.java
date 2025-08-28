package net.daum.android.cafe.v5.domain.usecase.readunread;

import Dc.c;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.v5.data.repository.r;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class b extends BaseUseCase {
    public static final int $stable = 8;
    public final c a;

    public b(c c0) {
        A.checkNotNullParameter(c0, "repository");
        super();
        this.a = c0;
    }

    public final h invoke(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        return ((r)this.a).getPostLastCommentId(readUnreadCheckable0);
    }
}

