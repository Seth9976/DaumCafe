package net.daum.android.cafe.activity.popular.table;

import U7.l;
import U7.t;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.popular.read.b;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.model.popular.PopularCard;

public final class j implements t {
    public final FocusRequester b;
    public final b c;
    public final l d;
    public final List e;

    public j(FocusRequester focusRequester0, b b0, l l0, List list0) {
        super();
        this.b = focusRequester0;
        this.c = b0;
        this.d = l0;
        this.e = list0;
    }

    @Override  // U7.t
    public final Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
        int v = (int)(((Integer)object2));
        int v1 = (int)(((Integer)object5));
        A.checkNotNullParameter(((androidx.compose.foundation.lazy.b)object0), "$this$itemsIndexedWithTiaraSection");
        A.checkNotNullParameter(((PopularCard)object3), "item");
        int v2 = 0;
        w w0 = FocusableKt.focusable$default(androidx.compose.ui.focus.A.focusRequester(w.Companion, this.b), v == 0, null, 2, null);
        l l0 = this.d;
        boolean z = ((s)(((o)object4))).changed(l0);
        boolean z1 = (v1 & 0x70 ^ 0x30) > 0x20 && ((s)(((o)object4))).changed(((n)object1)) || (v1 & 0x30) == 0x20;
        boolean z2 = ((s)(((o)object4))).changedInstance(((PopularCard)object3));
        if((v1 & 0x380 ^ 0x180) > 0x100 && ((s)(((o)object4))).changed(v) || (v1 & 0x180) == 0x100) {
            v2 = 1;
        }
        Object object6 = ((s)(((o)object4))).rememberedValue();
        if((v2 | (z | z1 | z2)) != 0 || object6 == o.Companion.getEmpty()) {
            object6 = new net.daum.android.cafe.activity.popular.table.n(l0, ((n)object1), ((PopularCard)object3), v);
            ((s)(((o)object4))).updateRememberedValue(object6);
        }
        PopularTableItemListScreenKt.a(w0, this.c, ((PopularCard)object3), v, ((l)object6), this.e, ((s)(((o)object4))), v1 >> 3 & 0x380 | v1 << 3 & 0x1C00);
        return L.INSTANCE;
    }
}

