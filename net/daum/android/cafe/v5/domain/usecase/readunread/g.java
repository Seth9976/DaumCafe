package net.daum.android.cafe.v5.domain.usecase.readunread;

import Dc.c;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.v5.data.repository.r;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class g extends BaseUseCase {
    public static final int $stable = 8;
    public final c a;

    public g(c c0) {
        A.checkNotNullParameter(c0, "repository");
        super();
        this.a = c0;
    }

    public final Object invoke(ReadUnreadCheckable readUnreadCheckable0, d d0) {
        return ((r)this.a).updatePostRead(readUnreadCheckable0, d0);
    }
}

