package net.daum.android.cafe.v5.presentation.screen.otable.home.popular;

import Tc.n;
import U7.a;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.input.nestedscroll.b;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.composable.common.C0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.e;
import net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState;

public final class l implements q {
    public final CafeScrollableState b;
    public final n c;
    public final a d;
    public final a e;
    public final List f;
    public final U7.l g;
    public final int h;

    public l(CafeScrollableState cafeScrollableState0, n n0, a a0, a a1, List list0, U7.l l0, int v) {
        super();
        this.b = cafeScrollableState0;
        this.c = n0;
        this.d = a0;
        this.e = a1;
        this.f = list0;
        this.g = l0;
        this.h = v;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        A.checkNotNullParameter(((C)object0), "$this$CafePullRefreshContent");
        if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        w w0 = SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null);
        CafeScrollableState cafeScrollableState0 = this.b;
        boolean z = ((s)(((o)object1))).changedInstance(cafeScrollableState0);
        Object object3 = ((s)(((o)object1))).rememberedValue();
        if(z || object3 == o.Companion.getEmpty()) {
            object3 = new d(cafeScrollableState0, 2);
            ((s)(((o)object1))).updateRememberedValue(object3);
        }
        w w1 = b.nestedScroll$default(w0, net.daum.android.cafe.v5.presentation.screen.composable.util.o.rememberCafeNestedScrollInteropConnection(null, ((a)object3), ((s)(((o)object1))), 0, 1), null, 2, null);
        LazyListState lazyListState0 = cafeScrollableState0.getLazyListState();
        a a0 = this.e;
        boolean z1 = ((s)(((o)object1))).changed(a0);
        Object object4 = ((s)(((o)object1))).rememberedValue();
        if(z1 || object4 == o.Companion.getEmpty()) {
            object4 = new net.daum.android.cafe.v5.presentation.screen.otable.home.popular.w(a0, 1);
            ((s)(((o)object1))).updateRememberedValue(object4);
        }
        androidx.compose.runtime.internal.a a1 = androidx.compose.runtime.internal.b.rememberComposableLambda(-1064456004, true, new C0(this.h, 2), ((s)(((o)object1))), 54);
        List list0 = this.f;
        boolean z2 = ((s)(((o)object1))).changedInstance(list0);
        U7.l l0 = this.g;
        boolean z3 = ((s)(((o)object1))).changed(l0);
        Object object5 = ((s)(((o)object1))).rememberedValue();
        if((z2 | z3) != 0 || object5 == o.Companion.getEmpty()) {
            object5 = new m(list0, l0);
            ((s)(((o)object1))).updateRememberedValue(object5);
        }
        e.CafePagingLazyColumn(w1, null, lazyListState0, this.c, this.d, null, null, ((U7.l)object4), a1, ((p)object5), ((s)(((o)object1))), 0x6000000, 98);
        return L.INSTANCE;
    }
}

