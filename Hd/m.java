package hd;

import Fa.W;
import U7.a;
import U7.l;
import U7.p;
import Vc.e;
import Vc.m0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.text.B;
import androidx.compose.foundation.text.D;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.focus.b;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.v5.presentation.screen.composable.common.K;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.OcafeInputTextLayoutKt;
import ud.c;

public abstract class m {
    public static final void SearchShotQueryTextField(w w0, i i0, l l0, l l1, l l2, a a0, o o0, int v, int v1) {
        w w1;
        long v8;
        s s1;
        w w9;
        int v7;
        c c1;
        int v6;
        int v5;
        w w4;
        int v2;
        A.checkNotNullParameter(i0, "state");
        A.checkNotNullParameter(l0, "onQueryChanged");
        A.checkNotNullParameter(l1, "onFocusChanged");
        A.checkNotNullParameter(l2, "onSearchClick");
        A.checkNotNullParameter(a0, "onClearClick");
        o o1 = ((s)o0).startRestartGroup(0x63F55BC1);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(i0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(l1) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(l2) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            Arrangement arrangement0 = Arrangement.INSTANCE;
            d d0 = g.Companion;
            n0 n00 = F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), o1, 0);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            s s0 = (s)o1;
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(s0, w2);
            f f1 = androidx.compose.ui.node.g.Companion;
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
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting()) {
                w4 = w2;
                z.w(v3, s0, v3, p0);
            }
            else {
                w4 = w2;
                if(!A.areEqual(s0.rememberedValue(), v3)) {
                    z.w(v3, s0, v3, p0);
                }
            }
            Updater.set-impl(s0, w3, f1.getSetModifier());
            t t0 = w.Companion;
            w w5 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), 18.0f, 10.0f);
            n0 n01 = W0.rowMeasurePolicy(arrangement0.getStart(), d0.getCenterVertically(), s0, 0x30);
            int v4 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
            w w6 = n.materializeModifier(s0, w5);
            a a2 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a2);
            }
            else {
                s0.useNode();
            }
            p p1 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p1);
            }
            Updater.set-impl(s0, w6, f1.getSetModifier());
            w w7 = androidx.compose.ui.focus.A.focusRequester(X0.weight$default(Y0.INSTANCE, t0, 1.0f, false, 2, null), i0.getFocusRequester());
            Object object0 = s0.rememberedValue();
            if((v2 & 0x1C00) == 0x800 || object0 == o.Companion.getEmpty()) {
                object0 = new m0(l1, 2);
                s0.updateRememberedValue(object0);
            }
            w w8 = b.onFocusChanged(w7, ((l)object0));
            Y y0 = i0.getQuery();
            Object object1 = s0.consume(TextKt.getLocalTextStyle());
            c c0 = c.INSTANCE;
            k0 k00 = k0.copy-p1EtxEg$default(((k0)object1), c0.getColors(s0, 6).getInputFocusedBlack(s0, 0), g0.F.getSp(14), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFC, null);
            D d1 = new D(0, null, 0, androidx.compose.ui.text.input.t.Companion.getSearch-eUduSuo(), null, null, null, 0x77, null);
            Object object2 = s0.rememberedValue();
            if((((v2 & 0x70) == 0x20 ? 1 : 0) | ((0xE000 & v2) == 0x4000 ? 1 : 0)) != 0 || object2 == o.Companion.getEmpty()) {
                object2 = new hd.k(i0, l2, 0);
                s0.updateRememberedValue(object2);
            }
            B b0 = new B(null, null, null, null, ((l)object2), null, 0x2F, null);
            Object object3 = s0.rememberedValue();
            if((((v2 & 0x70) == 0x20 ? 1 : 0) | ((v2 & 0x380) == 0x100 ? 1 : 0)) != 0 || object3 == o.Companion.getEmpty()) {
                object3 = new hd.k(i0, l0, 1);
                s0.updateRememberedValue(object3);
            }
            OcafeInputTextLayoutKt.OcafeTextField(w8, y0, ((l)object3), k00, d1, b0, 0, 0, null, false, null, androidx.compose.runtime.internal.b.rememberComposableLambda(0xDE3D3F61, true, new W(i0, 3), s0, 54), s0, 0x6000, 0x30, 0x7C0);
            if(i0.getQuery().getText().length() > 0) {
                s0.startReplaceGroup(0x2EA08917);
                v5 = 0xE000 & v2;
                v6 = v2 & 0x70;
                c1 = c0;
                v7 = 1;
                w9 = w4;
                net.daum.android.cafe.v5.presentation.screen.composable.common.D.CafeImageButton(PaddingKt.padding-qDBjuR0$default(t0, 14.0f, 0.0f, 0.0f, 0.0f, 14, null), Z.g.painterResource(S0.ico_24_close, s0, 0), false, null, null, null, a0, s0, v2 << 3 & 0x380000 | 0xC06, 52);
                s0.endReplaceGroup();
                s1 = s0;
            }
            else {
                v5 = 0xE000 & v2;
                v6 = v2 & 0x70;
                c1 = c0;
                v7 = 1;
                w9 = w4;
                s1 = s0;
                s1.startReplaceGroup(0x2E5F151B);
                s1.endReplaceGroup();
            }
            w w10 = PaddingKt.padding-qDBjuR0$default(t0, 16.0f, 0.0f, 0.0f, 0.0f, 14, null);
            Painter painter0 = Z.g.painterResource(S0.ico_28_search_red, s1, 0);
            if(v5 != 0x4000) {
                v7 = 0;
            }
            Object object4 = s1.rememberedValue();
            if(((v6 == 0x20 ? 1 : 0) | v7) != 0 || object4 == o.Companion.getEmpty()) {
                object4 = new Aa.b(22, i0, l2);
                s1.updateRememberedValue(object4);
            }
            net.daum.android.cafe.v5.presentation.screen.composable.common.D.CafeImageButton(w10, painter0, false, null, null, null, ((a)object4), s1, 0xC06, 52);
            s1.endNode();
            if(i0.getHasFocus()) {
                s1.startReplaceGroup(401110970);
                v8 = c1.getColors(s1, 6).getInputFocusedRed(s1, 0);
            }
            else {
                s1.startReplaceGroup(0x17E87C70);
                v8 = c1.getColors(s1, 6).getLine2(s1, 0);
            }
            s1.endReplaceGroup();
            K.CafeSimpleLineDivider-aM-cp0Q(null, v8, 0.0f, s1, 0, 5);
            s1.endNode();
            w1 = w9;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new hd.l(w1, i0, l0, l1, l2, a0, v, v1, 0));
        }
    }

    public static final void SearchShotQueryTextScreen(w w0, i i0, l l0, l l1, l l2, a a0, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(i0, "state");
        A.checkNotNullParameter(l0, "onQueryChanged");
        A.checkNotNullParameter(l1, "onFocusChanged");
        A.checkNotNullParameter(l2, "onSearchClick");
        A.checkNotNullParameter(a0, "onClearClick");
        o o1 = ((s)o0).startRestartGroup(0xC855A59D);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(i0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(l1) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(l2) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            net.daum.android.cafe.external.tiara.n n0 = (net.daum.android.cafe.external.tiara.n)((s)o1).consume(TiaraSectionKt.getLocalTiaraSection());
            boolean z = true;
            w w3 = SizeKt.fillMaxWidth$default(w2, 0.0f, 1, null);
            if((0xE000 & v2) != 0x4000) {
                z = false;
            }
            boolean z1 = ((s)o1).changed(n0);
            Object object0 = ((s)o1).rememberedValue();
            if((z1 | z) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new e(l2, n0, 19);
                ((s)o1).updateRememberedValue(object0);
            }
            m.SearchShotQueryTextField(w3, i0, l0, l1, ((l)object0), a0, ((s)o1), v2 & 0x71FF0, 0);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new hd.l(w1, i0, l0, l1, l2, a0, v, v1, 1));
        }
    }
}

