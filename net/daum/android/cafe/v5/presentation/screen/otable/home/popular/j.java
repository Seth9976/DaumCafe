package net.daum.android.cafe.v5.presentation.screen.otable.home.popular;

import U7.l;
import U7.t;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.b;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.presentation.model.OtablePopularPost;
import net.daum.android.cafe.v5.presentation.screen.composable.common.K;

public final class j implements t {
    public final List b;
    public final l c;

    public j(List list0, l l0) {
        super();
        this.b = list0;
        this.c = l0;
    }

    @Override  // U7.t
    public final Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
        int v = (int)(((Integer)object2));
        ((Integer)object5).intValue();
        A.checkNotNullParameter(((b)object0), "$this$itemsIndexedWithTiaraSection");
        A.checkNotNullParameter(((OtablePopularPost)object3), "item");
        w w0 = SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null);
        String s = ((OtablePopularPost)object3).getAuthorId();
        boolean z = ((OtablePopularPost)object3).isBlinded();
        l l0 = this.c;
        boolean z1 = ((s)(((o)object4))).changed(l0);
        boolean z2 = ((s)(((o)object4))).changedInstance(((OtablePopularPost)object3));
        Object object6 = ((s)(((o)object4))).rememberedValue();
        if((z1 | z2) != 0 || object6 == o.Companion.getEmpty()) {
            object6 = new k(l0, ((OtablePopularPost)object3), 0);
            ((s)(((o)object4))).updateRememberedValue(object6);
        }
        boolean z3 = ((s)(((o)object4))).changed(l0);
        boolean z4 = ((s)(((o)object4))).changedInstance(((OtablePopularPost)object3));
        Object object7 = ((s)(((o)object4))).rememberedValue();
        if((z3 | z4) != 0 || object7 == o.Companion.getEmpty()) {
            object7 = new k(l0, ((OtablePopularPost)object3), 1);
            ((s)(((o)object4))).updateRememberedValue(object7);
        }
        a a0 = androidx.compose.runtime.internal.b.rememberComposableLambda(0x4B5D2C93, true, new V8.a(((OtablePopularPost)object3), l0, ((n)object1), v, 24), ((s)(((o)object4))), 54);
        kd.a.OtableFilteredPostItem(w0, this.b, s, z, ((U7.a)object6), ((U7.a)object7), a0, ((s)(((o)object4))), 0x180006, 0);
        K.CafeSimpleLineDivider-aM-cp0Q(null, 0L, 0.0f, ((s)(((o)object4))), 0, 7);
        return L.INSTANCE;
    }
}

