package net.daum.android.cafe.v5.presentation.screen.composable.common;

import U7.a;
import U7.p;
import U7.q;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.text.style.x;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import ud.c;

public abstract class m {
    public static final void CafeBottomSheetColumn(w w0, a a0, String s, q q0, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(a0, "onBackClick");
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(q0, "content");
        o o1 = ((s)o0).startRestartGroup(1460787545);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            m.CafeBottomSheetScaffold(PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(w2, 0.0f, 1, null), 0.0f, 480.0f, 1, null), c.INSTANCE.getColors(o1, 6).getBg1White(o1, 0), null, 2, null), 20.0f, 0.0f, 2, null), b.rememberComposableLambda(0xD2CBFBAA, true, new k(0, a0, s), o1, 54), q0, o1, v2 >> 3 & 0x380 | 0x30, 0);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Wc.q(w1, a0, s, q0, v, v1));
        }
    }

    public static final void CafeBottomSheetScaffold(w w0, q q0, q q1, o o0, int v, int v1) {
        int v2;
        A.checkNotNullParameter(q0, "topBar");
        A.checkNotNullParameter(q1, "content");
        o o1 = ((s)o0).startRestartGroup(-1016232664);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(q1) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                w0 = w.Companion;
            }
            n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getBottom(), g.Companion.getCenterHorizontally(), o1, 54);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            q0.invoke(H.INSTANCE, ((s)o1), ((int)(v2 & 0x70 | 6)));
            q1.invoke(H.INSTANCE, ((s)o1), ((int)(v2 >> 3 & 0x70 | 6)));
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new l(w0, q0, q1, v, v1, 0));
        }
    }

    public static final void CafeBottomSheetTopBar(a a0, String s, o o0, int v) {
        A.checkNotNullParameter(a0, "onBackClick");
        A.checkNotNullParameter(s, "title");
        o o1 = ((s)o0).startRestartGroup(0xC674D80E);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            t t0 = w.Companion;
            w w0 = SizeKt.heightIn-VpY3zN4$default(t0, 56.0f, 0.0f, 2, null);
            c c0 = c.INSTANCE;
            w w1 = BackgroundKt.background-bw27NRU$default(w0, c0.getColors(o1, 6).getBg1White(o1, 0), null, 2, null);
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getCenterVertically(), o1, 0x30);
            int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(((s)o1), w1);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a1 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a1);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p0);
            }
            Updater.set-impl(((s)o2), w2, f1.getSetModifier());
            Y0 y00 = Y0.INSTANCE;
            Painter painter0 = Z.g.painterResource(S0.ic_nav_44_arrow_left, ((s)o1), 0);
            String s1 = Z.k.stringResource(Z0.NavigationBar_string_button_back, ((s)o1), 0);
            w w3 = SizeKt.size-3ABfNKs(t0, 44.0f);
            Object object0 = ((s)o1).rememberedValue();
            if((v1 & 14) == 4 || object0 == o.Companion.getEmpty()) {
                object0 = new Fa.F(a0, 12);
                ((s)o1).updateRememberedValue(object0);
            }
            w w4 = ClickableKt.clickable-XHw0xAI$default(w3, false, null, null, ((a)object0), 7, null);
            long v3 = c0.getColors(((s)o1), 6).getIc1(((s)o1), 0);
            ImageKt.Image(painter0, s1, w4, null, null, 0.0f, c0.tint-xETnrds$default(d0.Companion, v3, 0, 2, null), ((s)o1), 0, 56);
            TextKt.Text--4IGK_g(s, X0.weight$default(y00, t0, 1.0f, false, 2, null), c0.getColors(((s)o1), 6).getType1(((s)o1), 0), g0.F.getSp(16), null, null, null, 0L, null, x.box-impl(x.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, null, null, ((s)o1), v1 >> 3 & 14 | 0xC00, 0, 0x1FDF0);
            i1.Spacer(SizeKt.size-3ABfNKs(t0, 44.0f), ((s)o1), 6);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new j(a0, s, v));
        }
    }
}

