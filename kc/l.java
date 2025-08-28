package Kc;

import Dc.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.LimitTypeOfUserModel;

public final class l extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public l(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(LimitTypeOfUserModel limitTypeOfUserModel0) {
        A.checkNotNullParameter(limitTypeOfUserModel0, "limitTypeOfUserModel");
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).setTableCreationLimit(limitTypeOfUserModel0), false, 1, null);
    }
}

