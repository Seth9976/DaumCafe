package net.daum.android.cafe.v5.domain.feature;

import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.r;

public final class m {
    public static final int $stable;
    public static final l Companion;
    public final r a;

    static {
        m.Companion = new l(null);
        m.$stable = 8;
    }

    public m(s s0) {
        super();
        this.a = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
    }

    public final r getResultEvent() {
        return this.a;
    }
}

