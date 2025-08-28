package net.daum.android.cafe.v5.domain.usecase.readunread;

import Dc.c;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.v5.data.repository.r;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class e extends BaseUseCase {
    public static final int $stable = 8;
    public final c a;

    public e(c c0) {
        A.checkNotNullParameter(c0, "repository");
        super();
        this.a = c0;
    }

    public final Object invoke(ReadUnreadCheckable readUnreadCheckable0, String s, d d0) {
        Object object0 = ((r)this.a).updatePostAndCommentRead(readUnreadCheckable0, s, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

