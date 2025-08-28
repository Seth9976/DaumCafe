package cd;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import Z.h;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.U2;
import androidx.compose.material3.W2;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.activity.popular.read.b;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.presentation.screen.composable.common.S0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.e;
import net.daum.android.cafe.v5.presentation.screen.ocafe.t;
import ud.c;

public final class n implements q {
    public final float b;
    public final W2 c;
    public final U2 d;
    public final LazyListState e;
    public final t f;
    public final b g;
    public final a h;
    public final a i;
    public final a j;
    public final l k;

    public n(float f, W2 w20, U2 u20, LazyListState lazyListState0, t t0, b b0, a a0, a a1, a a2, l l0) {
        super();
        this.b = f;
        this.c = w20;
        this.d = u20;
        this.e = lazyListState0;
        this.f = t0;
        this.g = b0;
        this.h = a0;
        this.i = a1;
        this.j = a2;
        this.k = l0;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        int v = (int)(((Integer)object2));
        A.checkNotNullParameter(((O0)object0), "paddingValues");
        if((v & 6) == 0) {
            v |= (((s)(((o)object1))).changed(((O0)object0)) ? 4 : 2);
        }
        if((v & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        androidx.compose.ui.t t0 = w.Companion;
        w w0 = PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 0.0f, 0.0f, h.dimensionResource(R0.tab_bar_height_default, ((o)object1), 0), 7, null);
        d d0 = g.Companion;
        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
        int v1 = k.getCurrentCompositeKeyHash(((o)object1), 0);
        s s0 = (s)(((o)object1));
        F f0 = s0.getCurrentCompositionLocalMap();
        w w1 = androidx.compose.ui.n.materializeModifier(s0, w0);
        f f1 = androidx.compose.ui.node.g.Companion;
        a a0 = f1.getConstructor();
        if(s0.getApplier() == null) {
            k.invalidApplier();
        }
        s0.startReusableNode();
        if(s0.getInserting()) {
            s0.createNode(a0);
        }
        else {
            s0.useNode();
        }
        p p0 = z.e(f1, s0, n00, s0, f0);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v1)) {
            z.w(v1, s0, v1, p0);
        }
        Updater.set-impl(s0, w1, f1.getSetModifier());
        BoxScopeInstance boxScopeInstance0 = BoxScopeInstance.INSTANCE;
        w w2 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
        float f2 = ((O0)object0).calculateTopPadding-D9Ej5fM();
        w w3 = BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(w2, net.daum.android.cafe.v5.presentation.screen.composable.util.a.animateDpSize-73KfpEQ$default(this.b, 304.0f, f2, 0.0f, 0.0f, 12, null)), c.INSTANCE.getColors(s0, 6).getDim30(s0, 0), null, 2, null);
        n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
        int v2 = k.getCurrentCompositeKeyHash(s0, 0);
        F f3 = s0.getCurrentCompositionLocalMap();
        w w4 = androidx.compose.ui.n.materializeModifier(s0, w3);
        a a1 = f1.getConstructor();
        if(s0.getApplier() == null) {
            k.invalidApplier();
        }
        s0.startReusableNode();
        if(s0.getInserting()) {
            s0.createNode(a1);
        }
        else {
            s0.useNode();
        }
        p p1 = z.e(f1, s0, n01, s0, f3);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
            z.w(v2, s0, v2, p1);
        }
        Updater.set-impl(s0, w4, f1.getSetModifier());
        e.CafeAsyncImage(I.conditional(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), !S0.getExpanded(this.c), new Ca.a(12), s0, 6), this.f.getTopImageUrl(), null, "", false, B.Companion.getCrop(), null, null, null, s0, 200064, 0x1D0);
        s0.endNode();
        net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.B.MainListContent(SizeKt.fillMaxSize$default(PaddingKt.padding(t0, ((O0)object0)), 0.0f, 1, null), S0.getExpanded(this.c), this.d, this.e, this.f.getItems(), this.f.getItemsKey(), this.g, this.h, this.i, this.j, this.k, s0, 0, 0, 0);
        net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.B.OcafeRecommendFeedbackWithAnimation(boxScopeInstance0.align(t0, d0.getBottomCenter()), this.f.getRecommendFeedback(), s0, 0);
        s0.endNode();
        return L.INSTANCE;
    }
}

