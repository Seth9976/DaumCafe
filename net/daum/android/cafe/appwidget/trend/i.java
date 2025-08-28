package net.daum.android.cafe.appwidget.trend;

import U7.q;
import Vc.u0;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.glance.layout.ColumnKt;
import androidx.glance.layout.RowKt;
import androidx.glance.layout.f;
import androidx.glance.layout.g;
import androidx.glance.layout.v;
import androidx.glance.y;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem;

public final class i implements q {
    public final boolean b;
    public final HomeTrendKeywordItem c;
    public final boolean d;
    public final boolean e;

    public i(boolean z, HomeTrendKeywordItem homeTrendKeywordItem0, boolean z1, boolean z2) {
        super();
        this.b = z;
        this.c = homeTrendKeywordItem0;
        this.d = z1;
        this.e = z2;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        ((Integer)object2).intValue();
        A.checkNotNullParameter(((g)object0), "$this$Column");
        boolean z = this.b;
        HomeTrendKeywordItem homeTrendKeywordItem0 = this.c;
        k.b(z, homeTrendKeywordItem0, ((o)object1), 0);
        boolean z1 = this.e;
        k.a(z, this.d, z1, ((o)object1), 0);
        if((this.d | z) != 0) {
            ((s)(((o)object1))).startReplaceGroup(868008239);
            RowKt.Row-lMAjyxE(v.fillMaxWidth(y.Companion), 0, f.Companion.getTop-mnfRV0w(), b.rememberComposableLambda(-2016665502, true, new d(homeTrendKeywordItem0, (z ? 5 : 3), (z ? 29 : 11), z, 1), ((s)(((o)object1))), 54), ((s)(((o)object1))), 0xC00, 2);
            ((s)(((o)object1))).endReplaceGroup();
            return L.INSTANCE;
        }
        if(z1) {
            ((s)(((o)object1))).startReplaceGroup(0x544072AF);
            ColumnKt.Column-K4GKKTE(null, 0, 0, b.rememberComposableLambda(0x4C60339D, true, new u0(homeTrendKeywordItem0, 5), ((s)(((o)object1))), 54), ((s)(((o)object1))), 0xC00, 7);
        }
        else {
            ((s)(((o)object1))).startReplaceGroup(865408796);
        }
        ((s)(((o)object1))).endReplaceGroup();
        return L.INSTANCE;
    }
}

