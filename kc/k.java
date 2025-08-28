package Kc;

import Dc.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class k extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public k(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(long v, String s) {
        A.checkNotNullParameter(s, "postId");
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).registerNotice(v, s), false, 1, null);
    }
}

