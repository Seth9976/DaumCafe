package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result;

import Nb.f;
import U7.l;
import U7.t;
import androidx.compose.foundation.lazy.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import hd.r;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.presentation.model.OcafeShotSearchPost;
import net.daum.android.cafe.v5.presentation.screen.composable.common.K;

public final class e implements t {
    public final String b;
    public final c c;
    public final c d;
    public final c e;
    public final c f;
    public final f g;

    public e(String s, c c0, c c1, c c2, c c3, f f0) {
        super();
        this.b = s;
        this.c = c0;
        this.d = c1;
        this.e = c2;
        this.f = c3;
        this.g = f0;
    }

    @Override  // U7.t
    public final Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
        int v = (int)(((Integer)object2));
        int v1 = (int)(((Integer)object5));
        A.checkNotNullParameter(((b)object0), "$this$itemsIndexedWithTiaraSection");
        A.checkNotNullParameter(((OcafeShotSearchPost)object3), "item");
        c c0 = this.c;
        boolean z = ((s)(((o)object4))).changed(c0);
        boolean z1 = ((s)(((o)object4))).changedInstance(((OcafeShotSearchPost)object3));
        int v2 = v1 & 0x70 ^ 0x30;
        boolean z2 = true;
        int v3 = (v2 <= 0x20 || !((s)(((o)object4))).changed(((n)object1))) && (v1 & 0x30) != 0x20 ? 0 : 1;
        int v4 = ((v1 & 0x380 ^ 0x180) <= 0x100 || !((s)(((o)object4))).changed(v)) && (v1 & 0x180) != 0x100 ? 0 : 1;
        Object object6 = ((s)(((o)object4))).rememberedValue();
        if((z | z1 | v3 | v4) != 0 || object6 == o.Companion.getEmpty()) {
            object6 = new net.daum.android.cafe.activity.popular.table.n(c0, ((OcafeShotSearchPost)object3), ((n)object1), v, 2);
            ((s)(((o)object4))).updateRememberedValue(object6);
        }
        f f0 = this.g;
        boolean z3 = ((s)(((o)object4))).changed(f0);
        if((v2 <= 0x20 || !((s)(((o)object4))).changed(((n)object1))) && (v1 & 0x30) != 0x20) {
            z2 = false;
        }
        boolean z4 = ((s)(((o)object4))).changedInstance(((OcafeShotSearchPost)object3));
        Object object7 = ((s)(((o)object4))).rememberedValue();
        if((z3 | z2 | z4) != 0 || object7 == o.Companion.getEmpty()) {
            object7 = new f(f0, 21, ((n)object1), ((OcafeShotSearchPost)object3));
            ((s)(((o)object4))).updateRememberedValue(object7);
        }
        r.SearchShotResultListItem(null, this.b, ((OcafeShotSearchPost)object3), ((l)object6), this.d, this.e, this.f, ((l)object7), ((s)(((o)object4))), v1 >> 3 & 0x380, 1);
        K.CafeSimpleLineDivider-aM-cp0Q(null, ud.c.INSTANCE.getColors(((s)(((o)object4))), 6).getLineDivider(((s)(((o)object4))), 0), 8.0f, ((s)(((o)object4))), 0x180, 1);
        return L.INSTANCE;
    }
}

