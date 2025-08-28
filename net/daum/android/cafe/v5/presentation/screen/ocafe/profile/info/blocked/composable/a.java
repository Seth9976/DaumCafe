package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.composable;

import Tc.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.input.nestedscroll.b;
import androidx.compose.ui.platform.W0;
import androidx.compose.ui.w;
import androidx.room.S;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyColumnKt;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.y;

public final class a implements q {
    public final int b;
    public final LazyListState c;
    public final l d;
    public final U7.a e;
    public final U7.l f;
    public final int g;

    public a(LazyListState lazyListState0, l l0, U7.a a0, U7.l l1, int v, int v1) {
        this.b = v1;
        this.c = lazyListState0;
        this.d = l0;
        this.e = a0;
        this.f = l1;
        this.g = v;
        super();
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        if(this.b != 0) {
            A.checkNotNullParameter(((C)object0), "$this$CafePullRefreshContent");
            if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                ((s)(((o)object1))).skipToGroupEnd();
                return L.INSTANCE;
            }
            w w0 = b.nestedScroll$default(SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null), W0.rememberNestedScrollInteropConnection(null, ((o)object1), 0, 1), null, 2, null);
            U7.a a0 = this.e;
            boolean z = ((s)(((o)object1))).changed(a0);
            Object object3 = ((s)(((o)object1))).rememberedValue();
            if(z || object3 == o.Companion.getEmpty()) {
                object3 = new S(a0, 10);
                ((s)(((o)object1))).updateRememberedValue(object3);
            }
            l l0 = this.d;
            androidx.compose.runtime.internal.a a1 = androidx.compose.runtime.internal.b.rememberComposableLambda(0x79C723F, true, new c(l0, this.g, 1), ((s)(((o)object1))), 54);
            U7.l l1 = this.f;
            boolean z1 = ((s)(((o)object1))).changed(l1);
            Object object4 = ((s)(((o)object1))).rememberedValue();
            if(z1 || object4 == o.Companion.getEmpty()) {
                object4 = new y(l1, 4);
                ((s)(((o)object1))).updateRememberedValue(object4);
            }
            CafeLazyColumnKt.CafeLazyColumn(w0, this.c, l0, false, null, ((U7.l)object3), null, a1, ((p)object4), ((s)(((o)object1))), 0xC00000, 88);
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((C)object0), "$this$CafePullRefreshContent");
        if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        w w1 = b.nestedScroll$default(SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null), W0.rememberNestedScrollInteropConnection(null, ((o)object1), 0, 1), null, 2, null);
        U7.a a2 = this.e;
        boolean z2 = ((s)(((o)object1))).changed(a2);
        Object object5 = ((s)(((o)object1))).rememberedValue();
        if(z2 || object5 == o.Companion.getEmpty()) {
            object5 = new S(a2, 8);
            ((s)(((o)object1))).updateRememberedValue(object5);
        }
        l l2 = this.d;
        androidx.compose.runtime.internal.a a3 = androidx.compose.runtime.internal.b.rememberComposableLambda(0x36DC3060, true, new c(l2, this.g, 0), ((s)(((o)object1))), 54);
        U7.l l3 = this.f;
        boolean z3 = ((s)(((o)object1))).changed(l3);
        Object object6 = ((s)(((o)object1))).rememberedValue();
        if(z3 || object6 == o.Companion.getEmpty()) {
            object6 = new y(l3, 2);
            ((s)(((o)object1))).updateRememberedValue(object6);
        }
        CafeLazyColumnKt.CafeLazyColumn(w1, this.c, l2, false, null, ((U7.l)object5), null, a3, ((p)object6), ((s)(((o)object1))), 0xC00000, 88);
        return L.INSTANCE;
    }
}

