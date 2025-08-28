package Kc;

import Dc.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.request.OtableCreateRequestModel;

public final class d extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public d(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(OtableCreateRequestModel otableCreateRequestModel0) {
        A.checkNotNullParameter(otableCreateRequestModel0, "requestModel");
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).createOtable(otableCreateRequestModel0), false, 1, null);
    }
}

