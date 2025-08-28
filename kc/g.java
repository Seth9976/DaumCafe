package Kc;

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

    public final kotlinx.coroutines.flow.h invoke(String s, Long long0) {
        A.checkNotNullParameter(s, "keyword");
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).getTableNameHint(s, long0), false, 1, null);
    }

    public static kotlinx.coroutines.flow.h invoke$default(g g0, String s, Long long0, int v, Object object0) {
        if((v & 2) != 0) {
            long0 = null;
        }
        return g0.invoke(s, long0);
    }
}

