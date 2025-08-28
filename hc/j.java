package Hc;

import Dc.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.data.repository.i;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class j extends BaseUseCase {
    public static final int $stable = 8;
    public final a a;

    public j(a a0) {
        A.checkNotNullParameter(a0, "repository");
        super();
        this.a = a0;
    }

    public final a getRepository() {
        return this.a;
    }

    public final h invoke(String s, String s1, String s2, int v) {
        A.checkNotNullParameter(s, "grpid");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "dataid");
        return BaseUseCase.toAsyncState$default(this, ((i)this.a).getTargetClosestComments(s, s1, s2, v), false, 1, null);
    }
}

