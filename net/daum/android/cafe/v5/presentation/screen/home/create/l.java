package net.daum.android.cafe.v5.presentation.screen.home.create;

import B.k;
import U7.a;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.presentation.screen.composable.common.r0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.t0;
import ud.c;

public abstract class l {
    public static final void CreateGuideScreen(a a0, a a1, a a2, o o0, int v) {
        A.checkNotNullParameter(a0, "onBack");
        A.checkNotNullParameter(a1, "onCreateCafe");
        A.checkNotNullParameter(a2, "onCreateTable");
        o o1 = ((s)o0).startRestartGroup(0xA5460ACE);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a1) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(a2) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            t0.CafeScaffold-DTcfvLk(null, 0L, 0L, b.rememberComposableLambda(0xED3DE851, true, new g(a0), o1, 54), b.rememberComposableLambda(0x1226FC15, true, new Fa.g(a1, a2, 2), o1, 54), o1, 0x6C00, 7);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new h(a0, v, 0, a1, a2));
        }
    }

    public static final void a(long v, int v1, String s, long v2, String s1, a a0, o o0, int v3) {
        o o1 = ((s)o0).startRestartGroup(855088087);
        int v4 = (v3 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v3 : v3;
        if((v3 & 0x30) == 0) {
            v4 |= (((s)o1).changed(v1) ? 0x20 : 16);
        }
        if((v3 & 0x180) == 0) {
            v4 |= (((s)o1).changed(s) ? 0x100 : 0x80);
        }
        if((v3 & 0xC00) == 0) {
            v4 |= (((s)o1).changed(v2) ? 0x800 : 0x400);
        }
        if((v3 & 0x6000) == 0) {
            v4 |= (((s)o1).changed(s1) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v3) == 0) {
            v4 |= (((s)o1).changedInstance(a0) ? 0x20000 : 0x10000);
        }
        if((74899 & v4) != 74898 || !((s)o1).getSkipping()) {
            t t0 = w.Companion;
            w w0 = BackgroundKt.background-bw27NRU(PaddingKt.padding-VpY3zN4$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), 109.0f), 18.0f, 0.0f, 2, null), v, k.RoundedCornerShape-0680j_4(12.0f));
            s s2 = (s)o1;
            Object object0 = s2.rememberedValue();
            if((0x70000 & v4) == 0x20000 || object0 == o.Companion.getEmpty()) {
                object0 = new i(a0);
                s2.updateRememberedValue(object0);
            }
            w w1 = I.buttonClickable-Vn3bF5k$default(w0, null, null, ((a)object0), 3, null);
            d d0 = androidx.compose.ui.g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v5 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s2, 0);
            F f0 = s2.getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(s2, w1);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a1 = f1.getConstructor();
            if(s2.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s2.startReusableNode();
            if(s2.getInserting()) {
                s2.createNode(a1);
            }
            else {
                s2.useNode();
            }
            p p0 = z.e(f1, s2, n00, s2, f0);
            if(s2.getInserting() || !A.areEqual(s2.rememberedValue(), v5)) {
                z.w(v5, s2, v5, p0);
            }
            Updater.set-impl(s2, w2, f1.getSetModifier());
            w w3 = PaddingKt.padding-qDBjuR0(t0, 24.0f, 24.0f, 16.0f, 24.0f);
            Arrangement arrangement0 = Arrangement.INSTANCE;
            n0 n01 = W0.rowMeasurePolicy(arrangement0.getStart(), d0.getTop(), s2, 0);
            int v6 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s2, 0);
            F f2 = s2.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s2, w3);
            a a2 = f1.getConstructor();
            if(s2.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s2.startReusableNode();
            if(s2.getInserting()) {
                s2.createNode(a2);
            }
            else {
                s2.useNode();
            }
            p p1 = z.e(f1, s2, n01, s2, f2);
            if(s2.getInserting() || !A.areEqual(s2.rememberedValue(), v6)) {
                z.w(v6, s2, v6, p1);
            }
            Updater.set-impl(s2, w4, f1.getSetModifier());
            Y0 y00 = Y0.INSTANCE;
            w w5 = X0.weight$default(y00, t0, 1.0f, false, 2, null);
            n0 n02 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), s2, 0);
            int v7 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s2, 0);
            F f3 = s2.getCurrentCompositionLocalMap();
            w w6 = n.materializeModifier(s2, w5);
            a a3 = f1.getConstructor();
            if(s2.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s2.startReusableNode();
            if(s2.getInserting()) {
                s2.createNode(a3);
            }
            else {
                s2.useNode();
            }
            p p2 = z.e(f1, s2, n02, s2, f3);
            if(s2.getInserting() || !A.areEqual(s2.rememberedValue(), v7)) {
                z.w(v7, s2, v7, p2);
            }
            Updater.set-impl(s2, w6, f1.getSetModifier());
            c c0 = c.INSTANCE;
            k0 k00 = ud.k.nonScaledSp(c0.getTypography(s2, 6).getBody3(), false, s2, 0, 1);
            TextKt.Text--4IGK_g(s1, null, c0.getColors(s2, 6).getType3(s2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, s2, v4 >> 12 & 14, 0, 0xFFFA);
            i1.Spacer(SizeKt.size-3ABfNKs(t0, 9.0f), s2, 6);
            n0 n03 = W0.rowMeasurePolicy(arrangement0.spacedBy-0680j_4(4.0f), d0.getCenterVertically(), s2, 54);
            int v8 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s2, 0);
            F f4 = s2.getCurrentCompositionLocalMap();
            w w7 = n.materializeModifier(s2, t0);
            a a4 = f1.getConstructor();
            if(s2.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s2.startReusableNode();
            if(s2.getInserting()) {
                s2.createNode(a4);
            }
            else {
                s2.useNode();
            }
            p p3 = z.e(f1, s2, n03, s2, f4);
            if(s2.getInserting() || !A.areEqual(s2.rememberedValue(), v8)) {
                z.w(v8, s2, v8, p3);
            }
            Updater.set-impl(s2, w7, f1.getSetModifier());
            ImageKt.Image(Z.g.painterResource(v1, s2, v4 >> 3 & 14), "", null, null, null, 0.0f, null, s2, 0x30, 0x7C);
            TextKt.Text--4IGK_g(s, null, v2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ud.k.nonScaledSp(ud.k.bold$default(c0.getTypography(s2, 6).getTitle2(), false, 1, null), false, s2, 0, 1), s2, v4 >> 6 & 14 | v4 >> 3 & 0x380, 0, 0xFFFA);
            s2.endNode();
            s2.endNode();
            w w8 = y00.align(t0, d0.getCenterVertically());
            ImageKt.Image(Z.g.painterResource(S0.ic_23_arrow_right, s2, 0), "", w8, null, null, 0.0f, null, s2, 0x30, 120);
            boolean z = !j0.B(s2);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new r0(v, v1, s, v2, s1, a0, v3));
        }
    }
}

