package net.daum.android.cafe.v5.presentation.screen.composable.common;

import B.k;
import Fa.M;
import Fa.u;
import U7.a;
import U7.l;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.p;
import androidx.compose.material3.BadgeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.draw.f;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.t;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import ud.c;

public abstract class i {
    public static final void CafeBadgeText-JIo3BtE(w w0, String s, O0 o00, k0 k00, long v, long v1, long v2, String s1, o o0, int v3, int v4) {
        String s2;
        long v12;
        k0 k01;
        long v11;
        long v10;
        O0 o01;
        w w2;
        O0 o02;
        w w3;
        long v15;
        String s4;
        long v14;
        long v13;
        k0 k02;
        long v17;
        long v16;
        k0 k03;
        int v9;
        long v8;
        int v7;
        long v6;
        w w1;
        int v5;
        A.checkNotNullParameter(s, "badgeText");
        o o1 = ((s)o0).startRestartGroup(848772120);
        if((v4 & 1) != 0) {
            v5 = v3 | 6;
            w1 = w0;
        }
        else if((v3 & 6) == 0) {
            w1 = w0;
            v5 = (((s)o1).changed(w1) ? 4 : 2) | v3;
        }
        else {
            w1 = w0;
            v5 = v3;
        }
        if((v3 & 0x30) == 0) {
            v5 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v4 & 4) != 0) {
            v5 |= 0x180;
        }
        else if((v3 & 0x180) == 0) {
            v5 |= (((s)o1).changed(o00) ? 0x100 : 0x80);
        }
        if((v3 & 0xC00) == 0) {
            v5 |= ((v4 & 8) != 0 || !((s)o1).changed(k00) ? 0x400 : 0x800);
        }
        if((v3 & 0x6000) == 0) {
            v5 |= ((v4 & 16) != 0 || !((s)o1).changed(v) ? 0x2000 : 0x4000);
        }
        if((0x30000 & v3) == 0) {
            if((v4 & 0x20) == 0) {
                v6 = v1;
                v7 = ((s)o1).changed(v6) ? 0x20000 : 0x10000;
            }
            else {
                v6 = v1;
                v7 = 0x10000;
            }
            v5 |= v7;
        }
        else {
            v6 = v1;
        }
        if((0x180000 & v3) == 0) {
            if((v4 & 0x40) == 0) {
                v8 = v2;
                v9 = ((s)o1).changed(v8) ? 0x100000 : 0x80000;
            }
            else {
                v8 = v2;
                v9 = 0x80000;
            }
            v5 |= v9;
        }
        else {
            v8 = v2;
        }
        if((v3 & 0xC00000) == 0) {
            v5 |= ((v4 & 0x80) != 0 || !((s)o1).changed(s1) ? 0x400000 : 0x800000);
        }
        if((0x492493 & v5) != 4793490 || !((s)o1).getSkipping()) {
            s s3 = (s)o1;
            s3.startDefaults();
            if((v3 & 1) == 0 || s3.getDefaultsInvalid()) {
                if((v4 & 1) != 0) {
                    w1 = w.Companion;
                }
                O0 o03 = (v4 & 4) == 0 ? o00 : PaddingKt.PaddingValues-YgX7TsA(6.0f, 2.0f);
                if((v4 & 8) == 0) {
                    k03 = k00;
                }
                else {
                    k03 = i.getDefaultCafeBadgeTextStyle(s3, 0);
                    v5 &= 0xFFFFE3FF;
                }
                if((v4 & 16) == 0) {
                    v16 = v;
                }
                else {
                    v16 = c.INSTANCE.getColors(s3, 6).getTransparent(s3, 0);
                    v5 &= 0xFFFF1FFF;
                }
                if((v4 & 0x20) == 0) {
                    v17 = v6;
                }
                else {
                    v17 = c.INSTANCE.getColors(s3, 6).getIcRed(s3, 0);
                    v5 &= 0xFFF8FFFF;
                }
                if((v4 & 0x40) != 0) {
                    v8 = c.INSTANCE.getColors(s3, 6).getIcRed(s3, 0);
                    v5 &= 0xFFC7FFFF;
                }
                if((v4 & 0x80) == 0) {
                    s4 = s1;
                }
                else {
                    v5 &= 0xFE3FFFFF;
                    s4 = s;
                }
                w3 = w1;
                k02 = k03;
                v13 = v16;
                v14 = v17;
                v15 = v8;
                o02 = o03;
            }
            else {
                s3.skipToGroupEnd();
                if((v4 & 8) != 0) {
                    v5 &= 0xFFFFE3FF;
                }
                if((v4 & 16) != 0) {
                    v5 &= 0xFFFF1FFF;
                }
                if((v4 & 0x20) != 0) {
                    v5 &= 0xFFF8FFFF;
                }
                if((v4 & 0x40) != 0) {
                    v5 &= 0xFFC7FFFF;
                }
                if((v4 & 0x80) != 0) {
                    v5 &= 0xFE3FFFFF;
                }
                k02 = k00;
                v13 = v;
                v14 = v6;
                s4 = s1;
                v15 = v8;
                w3 = w1;
                o02 = o00;
            }
            s3.endDefaults();
            w w4 = PaddingKt.padding(p.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(f.clip(w3, k.RoundedCornerShape(50)), v13, null, 2, null), 0.5f, v15, k.RoundedCornerShape(50)), o02);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
            int v18 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s3, 0);
            F f0 = s3.getCurrentCompositionLocalMap();
            w w5 = n.materializeModifier(s3, w4);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(s3.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s3.startReusableNode();
            if(s3.getInserting()) {
                s3.createNode(a0);
            }
            else {
                s3.useNode();
            }
            U7.p p0 = z.e(f1, s3, n00, s3, f0);
            if(s3.getInserting() || !A.areEqual(s3.rememberedValue(), v18)) {
                z.w(v18, s3, v18, p0);
            }
            Updater.set-impl(s3, w5, f1.getSetModifier());
            t t0 = w.Companion;
            boolean z = (0x1C00000 & v5 ^ 0xC00000) > 0x800000 && s3.changed(s4) || (v5 & 0xC00000) == 0x800000;
            Object object0 = s3.rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new M(s4, 12);
                s3.updateRememberedValue(object0);
            }
            TextKt.Text--4IGK_g(s, q.semantics$default(t0, false, ((l)object0), 1, null), v14, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, k02, s3, v5 >> 3 & 14 | v5 >> 9 & 0x380, 0x380000 & v5 << 9 | 0xC00, 0xDFF8);
            s3.endNode();
            k01 = k02;
            v12 = v13;
            v10 = v14;
            v11 = v15;
            o01 = o02;
            s2 = s4;
            w2 = w3;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
            o01 = o00;
            v10 = v6;
            v11 = v8;
            k01 = k00;
            v12 = v;
            s2 = s1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.common.f(w2, s, o01, k01, v12, v10, v11, s2, v3, v4));
        }
    }

    public static final void CafeBadgedBox(w w0, boolean z, O0 o00, U7.q q0, o o0, int v, int v1) {
        O0 o01;
        w w1;
        s s0;
        int v2;
        A.checkNotNullParameter(q0, "content");
        o o1 = ((s)o0).startRestartGroup(0xDEF23DA5);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(o00) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            O0 o02 = (v1 & 4) == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
            d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(((s)o1), w2);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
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
            U7.p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w3, f1.getSetModifier());
            BoxScopeInstance boxScopeInstance0 = BoxScopeInstance.INSTANCE;
            q0.invoke(boxScopeInstance0, ((s)o1), ((int)(v2 >> 6 & 0x70 | 6)));
            if(z) {
                ((s)o1).startReplaceGroup(-1647407998);
                w w4 = boxScopeInstance0.align(SizeKt.size-3ABfNKs(PaddingKt.padding(w.Companion, o02), 4.0f), d0.getTopEnd());
                long v4 = c.INSTANCE.getColors(((s)o1), 6).getIcRed(((s)o1), 0);
                s0 = (s)o1;
                BadgeKt.Badge-eopBjH0(w4, v4, 0L, null, s0, 0, 12);
            }
            else {
                s0 = (s)o1;
                s0.startReplaceGroup(-1650190589);
            }
            s0.endReplaceGroup();
            s0.endNode();
            w1 = w2;
            o01 = o02;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            o01 = o00;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new u(w1, z, o01, q0, v, v1, 3));
        }
    }

    public static final void CafeBadgedIcon(w w0, Painter painter0, String s, boolean z, O0 o00, o o0, int v, int v1) {
        O0 o01;
        w w1;
        int v2;
        A.checkNotNullParameter(painter0, "painter");
        A.checkNotNullParameter(s, "contentDescription");
        o o1 = ((s)o0).startRestartGroup(0xDEBF2BA9);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(painter0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(o00) ? 0x4000 : 0x2000);
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            O0 o02 = (v1 & 16) == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
            i.CafeBadgedBox(w2, z, o02, b.rememberComposableLambda(0xA38040A1, true, new net.daum.android.cafe.v5.presentation.screen.composable.common.g(painter0, s, 0), o1, 54), o1, v2 & 14 | 0xC00 | v2 >> 6 & 0x70 | v2 >> 6 & 0x380, 0);
            w1 = w2;
            o01 = o02;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            o01 = o00;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new h(w1, painter0, s, z, o01, v, v1));
        }
    }

    public static final k0 getDefaultCafeBadgeTextStyle(o o0, int v) {
        ((s)o0).startReplaceGroup(490652531);
        k0 k00 = c.INSTANCE.getTypography(((s)o0), 6).getCaption();
        k0 k01 = k0.copy-p1EtxEg$default(k00, 0L, ud.f.nonScaledSp-o2QH7mI(k00.getFontSize-XSAIIZE(), ((s)o0), 0), T.Companion.getBold(), null, null, ud.k.getRobotoFont(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFD9, null);
        ((s)o0).endReplaceGroup();
        return k01;
    }
}

