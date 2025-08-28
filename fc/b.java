package Fc;

import Dc.g;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.data.repository.OcafeDevNoneRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.request.OtableBlackRequestModel;

public final class b extends BaseUseCase {
    public static final int $stable = 8;
    public final g a;

    public b(g g0) {
        A.checkNotNullParameter(g0, "repository");
        super();
        this.a = g0;
    }

    public final g getRepository() {
        return this.a;
    }

    public final h invoke(long v, OtableBlackRequestModel otableBlackRequestModel0) {
        A.checkNotNullParameter(otableBlackRequestModel0, "requestModel");
        return BaseUseCase.toAsyncState$default(this, ((OcafeDevNoneRepositoryImpl)this.a).setBlackTableType(v, otableBlackRequestModel0), false, 1, null);
    }
}

