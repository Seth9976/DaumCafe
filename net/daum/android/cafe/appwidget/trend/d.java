package net.daum.android.cafe.appwidget.trend;

import U7.q;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.glance.layout.ColumnKt;
import androidx.glance.layout.g;
import androidx.glance.layout.t;
import androidx.glance.layout.u;
import androidx.glance.y;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem;

public final class d implements q {
    public final int b;
    public final HomeTrendKeywordItem c;
    public final int d;
    public final int e;
    public final boolean f;

    public d(HomeTrendKeywordItem homeTrendKeywordItem0, int v, int v1, boolean z, int v2) {
        this.b = v2;
        this.c = homeTrendKeywordItem0;
        this.d = v;
        this.e = v1;
        this.f = z;
        super();
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        if(this.b != 0) {
            ((Integer)object2).intValue();
            A.checkNotNullParameter(((t)object0), "$this$Row");
            ColumnKt.Column-K4GKKTE(((u)(((t)object0))).defaultWeight(y.Companion), 0, 0, b.rememberComposableLambda(-1230529832, true, new c(this.d, this.e, 0, this.c), ((o)object1), 54), ((o)object1), 0xC00, 6);
            ColumnKt.Column-K4GKKTE(((u)(((t)object0))).defaultWeight(y.Companion), 0, 0, b.rememberComposableLambda(0xFA59D88F, true, new d(this.c, this.d, this.e, this.f, 0), ((o)object1), 54), ((o)object1), 0xC00, 6);
            return L.INSTANCE;
        }
        ((Integer)object2).intValue();
        A.checkNotNullParameter(((g)object0), "$this$Column");
        k.c(s0.take(s0.drop(this.c.getSearchTerms(), this.d), this.d), this.e, true, this.f, ((o)object1), 0x180, 0);
        return L.INSTANCE;
    }
}

