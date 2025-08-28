package net.daum.android.cafe.v5.domain.usecase.post;

import Dc.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class g extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public g(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(long v, String s, String s1, String s2, boolean z) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "viewTypeRef");
        A.checkNotNullParameter(s2, "searchCtx");
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).getWebViewPost(v, s, s1, s2, z), false, 1, null);
    }
}

