package Hc;

import Dc.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.i;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class h extends BaseUseCase {
    public static final int $stable = 8;
    public final a a;

    public h(a a0) {
        A.checkNotNullParameter(a0, "repository");
        super();
        this.a = a0;
    }

    public final a getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "grpid");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "dataid");
        A.checkNotNullParameter(s3, "prevKey");
        return BaseUseCase.toAsyncState$default(this, ((i)this.a).getPreviousComments(s, s1, s2, s3), false, 1, null);
    }
}

