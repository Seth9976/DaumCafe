package net.daum.android.cafe.v5.domain.usecase.post;

import Dc.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class j extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public j(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(long v, String s, boolean z) {
        A.checkNotNullParameter(s, "postId");
        return z ? BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).unRecommendPost(v, s), false, 1, null) : BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).cancelUnRecommendPost(v, s), false, 1, null);
    }
}

