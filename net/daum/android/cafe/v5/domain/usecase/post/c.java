package net.daum.android.cafe.v5.domain.usecase.post;

import Dc.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.request.OtablePopularPostsGetRequestModel;

public final class c extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public c(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(long v, OtablePopularPostsGetRequestModel otablePopularPostsGetRequestModel0) {
        A.checkNotNullParameter(otablePopularPostsGetRequestModel0, "requestModel");
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).getOtablePopularPosts(v, otablePopularPostsGetRequestModel0), false, 1, null);
    }
}

