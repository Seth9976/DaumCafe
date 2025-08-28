package net.daum.android.cafe.v5.presentation.screen.otable.shot;

import Fa.W;
import U7.l;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.b;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.L;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.domain.feature.r;
import net.daum.android.cafe.v5.presentation.model.Shots;
import net.daum.android.cafe.v5.presentation.screen.composable.common.K;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.OcafeInputTextLayoutKt;
import net.daum.android.cafe.v5.presentation.screen.composable.util.v;
import sd.a;
import ud.c;

public final class p implements U7.p {
    public final l b;
    public final a c;
    public final Y d;
    public final l e;
    public final boolean f;
    public final r g;
    public final l h;
    public final Shots i;
    public final l j;
    public final int k;
    public final l l;
    public final h m;

    public p(l l0, a a0, Y y0, l l1, boolean z, r r0, l l2, Shots shots0, l l3, int v, l l4, h h0) {
        super();
        this.b = l0;
        this.c = a0;
        this.d = y0;
        this.e = l1;
        this.f = z;
        this.g = r0;
        this.h = l2;
        this.i = shots0;
        this.j = l3;
        this.k = v;
        this.l = l4;
        this.m = h0;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        t t0 = w.Companion;
        c c0 = c.INSTANCE;
        w w0 = BackgroundKt.background-bw27NRU$default(t0, c0.getColors(((o)object0), 6).getBg1White(((o)object0), 0), null, 2, null);
        n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), ((o)object0), 0);
        int v = k.getCurrentCompositeKeyHash(((o)object0), 0);
        s s0 = (s)(((o)object0));
        androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
        w w1 = n.materializeModifier(s0, w0);
        f f1 = androidx.compose.ui.node.g.Companion;
        U7.a a0 = f1.getConstructor();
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
        U7.p p0 = z.e(f1, s0, n00, s0, f0);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v)) {
            z.w(v, s0, v, p0);
        }
        Updater.set-impl(s0, w1, f1.getSetModifier());
        w w2 = PaddingKt.padding-qDBjuR0(b.onFocusChanged(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), this.b), 18.0f, 20.0f, 18.0f, 19.0f);
        k0 k00 = k0.copy-p1EtxEg$default(((k0)s0.consume(TextKt.getLocalTextStyle())), c0.getColors(s0, 6).getInputFocusedBlack(s0, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFE, null);
        FocusRequester focusRequester0 = this.c.getFocusRequester();
        Object object2 = s0.rememberedValue();
        if(object2 == o.Companion.getEmpty()) {
            object2 = new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.a(3);
            s0.updateRememberedValue(object2);
        }
        List list0 = f0.listOf(new v(((U7.a)object2)));
        androidx.compose.runtime.internal.a a1 = androidx.compose.runtime.internal.b.rememberComposableLambda(0xBD53BA2C, true, new Fa.f(this.k, 17), s0, 54);
        androidx.compose.runtime.internal.a a2 = androidx.compose.runtime.internal.b.rememberComposableLambda(-54096878, true, new net.daum.android.cafe.v5.presentation.screen.otable.shot.o(this.d, this.i, this.k, this.l), s0, 54);
        androidx.compose.runtime.internal.a a3 = androidx.compose.runtime.internal.b.rememberComposableLambda(0xE96B4A89, true, new W(this.m, 18), s0, 54);
        Shots shots0 = this.i;
        OcafeInputTextLayoutKt.OcafeInputTextLayout(w2, this.d, this.e, k00, focusRequester0, null, 15, 1, list0, false, false, false, a1, null, a2, a3, s0, 0xD80000, 0x36180, 0x2E20);
        if(this.f) {
            s0.startReplaceGroup(1796506074);
            K.CafeSimpleLineDivider-aM-cp0Q(null, c0.getColors(s0, 6).getLineDivider(s0, 0), 8.0f, s0, 0x180, 1);
            hd.t.SuggestShotQueriesContent(SizeKt.fillMaxSize$default(t0, 0.0f, 1, null), this.g, this.h, s0, 6, 0);
        }
        else {
            s0.startReplaceGroup(0x6B1A5C06);
            String s1 = Z.k.stringResource(Z0.OtableShotAddFragment_shot_list, s0, 0);
            q.ShotItemFlowLayout(null, shots0, this.j, s1, s0, 0, 1);
        }
        s0.endReplaceGroup();
        s0.endNode();
        return L.INSTANCE;
    }
}

