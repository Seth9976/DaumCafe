package net.daum.android.cafe.activity.popular.table;

import A9.c;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;
import net.daum.android.cafe.activity.popular.read.b;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.presentation.screen.composable.common.H;
import net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyColumnKt;

public final class m implements q {
    public final t b;
    public final LazyListState c;
    public final a d;
    public final b e;
    public final l f;
    public final V g;
    public final n h;
    public final FocusRequester i;
    public final a2 j;
    public final D0 k;

    public m(t t0, LazyListState lazyListState0, a a0, b b0, l l0, V v0, n n0, FocusRequester focusRequester0, a2 a20, D0 d00) {
        super();
        this.b = t0;
        this.c = lazyListState0;
        this.d = a0;
        this.e = b0;
        this.f = l0;
        this.g = v0;
        this.h = n0;
        this.i = focusRequester0;
        this.j = a20;
        this.k = d00;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        s s0;
        int v = (int)(((Integer)object2));
        A.checkNotNullParameter(((C)object0), "$this$CafePullRefreshContent");
        if((v & 6) == 0) {
            v |= (((s)(((o)object1))).changed(((C)object0)) ? 4 : 2);
        }
        if((v & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        androidx.compose.ui.t t0 = w.Companion;
        w w0 = SizeKt.fillMaxSize$default(t0, 0.0f, 1, null);
        Tc.l l0 = this.b.getDataState();
        a a0 = this.d;
        boolean z = ((s)(((o)object1))).changed(a0);
        Object object3 = ((s)(((o)object1))).rememberedValue();
        if(z || object3 == o.Companion.getEmpty()) {
            object3 = new h(a0, 0);
            ((s)(((o)object1))).updateRememberedValue(object3);
        }
        Object object4 = ((s)(((o)object1))).rememberedValue();
        androidx.compose.runtime.n n0 = o.Companion;
        if(object4 == n0.getEmpty()) {
            object4 = new bd.a(26);
            ((s)(((o)object1))).updateRememberedValue(object4);
        }
        q q0 = net.daum.android.cafe.activity.popular.table.b.INSTANCE.getLambda$-519049550$app_prodRelease();
        b b0 = this.e;
        boolean z1 = ((s)(((o)object1))).changed(b0);
        l l1 = this.f;
        boolean z2 = ((s)(((o)object1))).changed(l1);
        Object object5 = ((s)(((o)object1))).rememberedValue();
        if((z1 | z2) != 0 || object5 == n0.getEmpty()) {
            object5 = new c(b0, 4, l1, this.i);
            ((s)(((o)object1))).updateRememberedValue(object5);
        }
        LazyListState lazyListState0 = this.c;
        CafeLazyColumnKt.CafeLazyColumn(w0, lazyListState0, l0, false, null, ((l)object3), ((l)object4), q0, ((p)object5), ((s)(((o)object1))), 0xD80006, 24);
        if(((Boolean)this.j.getValue()).booleanValue()) {
            ((s)(((o)object1))).startReplaceGroup(-1908914745);
            w w1 = SizeKt.size-3ABfNKs(t0, 60.0f);
            V v1 = this.g;
            boolean z3 = ((s)(((o)object1))).changedInstance(v1);
            boolean z4 = ((s)(((o)object1))).changed(lazyListState0);
            n n1 = this.h;
            boolean z5 = ((s)(((o)object1))).changed(n1);
            Object object6 = ((s)(((o)object1))).rememberedValue();
            if((z3 | z4 | z5) != 0 || object6 == n0.getEmpty()) {
                object6 = new i(v1, n1, lazyListState0, this.k);
                ((s)(((o)object1))).updateRememberedValue(object6);
            }
            s0 = (s)(((o)object1));
            H.CafeScrollTopButton-942rkJo(((C)object0), w1, 0.0f, ((a)object6), ((s)(((o)object1))), v & 14 | 0x30, 2);
        }
        else {
            s0 = (s)(((o)object1));
            s0.startReplaceGroup(0x8DF807EA);
        }
        s0.endReplaceGroup();
        return L.INSTANCE;
    }
}

