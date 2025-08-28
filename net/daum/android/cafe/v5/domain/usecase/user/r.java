package net.daum.android.cafe.v5.domain.usecase.user;

import Dc.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.request.OcafeProfileCreateRequestModel;

public final class r extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public r(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(String s, OcafeProfileCreateRequestModel ocafeProfileCreateRequestModel0) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(ocafeProfileCreateRequestModel0, "requestModel");
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).modifyProfileInfo(s, ocafeProfileCreateRequestModel0), false, 1, null);
    }
}

