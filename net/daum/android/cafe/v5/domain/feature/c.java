package net.daum.android.cafe.v5.domain.feature;

import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.r;

public final class c {
    public static final int $stable;
    public static final b Companion;
    public final r a;

    static {
        c.Companion = new b(null);
        c.$stable = 8;
    }

    public c(s s0) {
        super();
        this.a = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
    }

    public final r getReadyToCreateTableEvent() {
        return this.a;
    }
}

