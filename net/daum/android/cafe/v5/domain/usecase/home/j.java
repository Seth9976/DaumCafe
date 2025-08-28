package net.daum.android.cafe.v5.domain.usecase.home;

import Dc.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.request.PostPagingInfoRequestModel;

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

    public final kotlinx.coroutines.flow.h invoke(PostPagingInfoRequestModel postPagingInfoRequestModel0) {
        A.checkNotNullParameter(postPagingInfoRequestModel0, "requestModel");
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).getOcafeLatestPosts(postPagingInfoRequestModel0), false, 1, null);
    }
}

