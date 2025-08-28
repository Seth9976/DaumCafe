package net.daum.android.cafe.v5.presentation.screen.otable.search.composable;

import U7.l;
import U7.t;
import Vc.m0;
import androidx.compose.foundation.lazy.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.search.result.post.D;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.presentation.screen.composable.common.K;
import net.daum.android.cafe.v5.presentation.screen.otable.home.latest.y;

public final class x implements t {
    public final l b;

    public x(l l0) {
        super();
        this.b = l0;
    }

    @Override  // U7.t
    public final Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
        int v = (int)(((Integer)object2));
        int v1 = (int)(((Integer)object5));
        A.checkNotNullParameter(((b)object0), "$this$itemsIndexedWithTiaraSection");
        A.checkNotNullParameter(((D)object3), "item");
        l l0 = this.b;
        boolean z = ((s)(((o)object4))).changed(l0);
        int v2 = 0;
        boolean z1 = (v1 & 0x70 ^ 0x30) > 0x20 && ((s)(((o)object4))).changed(((n)object1)) || (v1 & 0x30) == 0x20;
        if((v1 & 0x380 ^ 0x180) > 0x100 && ((s)(((o)object4))).changed(v) || (v1 & 0x180) == 0x100) {
            v2 = 1;
        }
        Object object6 = ((s)(((o)object4))).rememberedValue();
        if((z | z1 | v2) != 0 || object6 == o.Companion.getEmpty()) {
            object6 = new y(l0, ((n)object1), v, 1);
            ((s)(((o)object4))).updateRememberedValue(object6);
        }
        boolean z2 = ((s)(((o)object4))).changed(l0);
        Object object7 = ((s)(((o)object4))).rememberedValue();
        if(z2 || object7 == o.Companion.getEmpty()) {
            object7 = new m0(l0, 19);
            ((s)(((o)object4))).updateRememberedValue(object7);
        }
        w.OtableSearchPostListItem(((D)object3), ((l)object6), ((l)object7), ((s)(((o)object4))), v1 >> 9 & 14);
        K.CafeSimpleLineDivider-aM-cp0Q(null, 0L, 0.0f, ((s)(((o)object4))), 0, 7);
        return L.INSTANCE;
    }
}

