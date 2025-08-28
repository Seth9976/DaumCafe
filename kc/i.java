package Kc;

import Dc.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.request.OtableModifyRequestModel;

public final class i extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public i(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(long v, OtableModifyRequestModel otableModifyRequestModel0) {
        A.checkNotNullParameter(otableModifyRequestModel0, "requestModel");
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).mofidyOtableDetails(v, otableModifyRequestModel0), false, 1, null);
    }
}

