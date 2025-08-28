package Hc;

import Dc.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.data.repository.i;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class g extends BaseUseCase {
    public static final int $stable = 8;
    public final a a;

    public g(a a0) {
        A.checkNotNullParameter(a0, "repository");
        super();
        this.a = a0;
    }

    public final a getRepository() {
        return this.a;
    }

    public final h invoke(String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "grpid");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "dataid");
        A.checkNotNullParameter(s3, "nextKey");
        return BaseUseCase.toAsyncState$default(this, ((i)this.a).getNextComments(s, s1, s2, s3), false, 1, null);
    }
}

