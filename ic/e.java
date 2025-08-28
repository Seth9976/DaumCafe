package Ic;

import Dc.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class e extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public e(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(long v, String s, String s1, boolean z, int v1) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "sort");
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).getOtablePostComments(v, s, s1, z, v1), false, 1, null);
    }
}

