package net.daum.android.cafe.v5.domain.usecase.post;

import Dc.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class f extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public f(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(long v, String s) {
        A.checkNotNullParameter(s, "postId");
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).getWebViewComments(v, s), false, 1, null);
    }
}

