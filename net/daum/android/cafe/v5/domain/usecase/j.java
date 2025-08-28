package net.daum.android.cafe.v5.domain.usecase;

import Dc.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.request.ShotsRequestModel;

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

    public final kotlinx.coroutines.flow.h invoke(long v, String s, ShotsRequestModel shotsRequestModel0) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(shotsRequestModel0, "shots");
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).setShotList(v, s, shotsRequestModel0), false, 1, null);
    }
}

