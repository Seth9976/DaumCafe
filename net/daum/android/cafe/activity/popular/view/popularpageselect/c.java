package net.daum.android.cafe.activity.popular.view.popularpageselect;

import Ib.N0;
import U7.a;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class c implements a {
    public final int b;
    public final PopularPageSelectFragment c;
    public final N0 d;

    public c(PopularPageSelectFragment popularPageSelectFragment0, N0 n00, int v) {
        this.b = v;
        this.c = popularPageSelectFragment0;
        this.d = n00;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        PopularPageSelectFragment popularPageSelectFragment0 = this.c;
        N0 n00 = this.d;
        switch(this.b) {
            case 0: {
                A.checkNotNullExpressionValue(n00.rlDaily, "rlDaily");
                popularPageSelectFragment0.onClick(n00.rlDaily);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullExpressionValue(n00.rlWeekly, "rlWeekly");
                popularPageSelectFragment0.onClick(n00.rlWeekly);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullExpressionValue(n00.rlMonthly, "rlMonthly");
                popularPageSelectFragment0.onClick(n00.rlMonthly);
                return L.INSTANCE;
            }
        }
    }
}

