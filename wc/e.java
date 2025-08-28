package Wc;

import B.j;
import B.k;
import U7.a;
import U7.p;
import Z7.B;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.layout.t;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.presentation.screen.composable.common.D;
import ud.c;

public abstract class e {
    public static final void HomeArticleCommentButton(int v, a a0, o o0, int v1) {
        A.checkNotNullParameter(a0, "onClickComment");
        o o1 = ((s)o0).startRestartGroup(1529107623);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v2 & 19) != 18 || !((s)o1).getSkipping()) {
            D.CafeTextButton-QPuc2h0(SizeKt.size-3ABfNKs(w.Companion, 46.0f), String.valueOf(B.coerceAtMost(v, 0x270F)), "", false, k.getCircleShape(), androidx.compose.foundation.s.BorderStroke-cXLIe8U(0.5f, c.INSTANCE.getColors(o1, 6).getBtnLineGrey(o1, 0)), 0L, c.INSTANCE.getColors(o1, 6).getType1(o1, 0), null, ud.k.nonScaledSp(c.INSTANCE.getTypography(o1, 6).getBody4(), false, o1, 0, 1), a0, o1, 390, v2 >> 3 & 14, 328);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Wc.a(v, v1, a0, 0));
        }
    }

    public static final void HomeArticleListItem(w w0, p p0, p p1, p p2, p p3, boolean z, a a0, o o0, int v, int v1) {
        a a1;
        boolean z2;
        p p7;
        p p6;
        w w2;
        a a2;
        boolean z1;
        p p5;
        p p4;
        w w1;
        int v2;
        A.checkNotNullParameter(p1, "text");
        A.checkNotNullParameter(p2, "secondaryText");
        o o1 = ((s)o0).startRestartGroup(0xFE04D55);
        if((v1 & 1) != 0) {
            v2 = v | 6;
            w1 = w0;
        }
        else if((v & 6) == 0) {
            w1 = w0;
            v2 = (((s)o1).changed(w1) ? 4 : 2) | v;
        }
        else {
            w1 = w0;
            v2 = v;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
            p4 = p0;
        }
        else if((v & 0x30) == 0) {
            p4 = p0;
            v2 |= (((s)o1).changedInstance(p4) ? 0x20 : 16);
        }
        else {
            p4 = p0;
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(p1) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(p2) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            p5 = p3;
        }
        else if((v & 0x6000) == 0) {
            p5 = p3;
            v2 |= (((s)o1).changedInstance(p5) ? 0x4000 : 0x2000);
        }
        else {
            p5 = p3;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
            z1 = z;
        }
        else if((0x30000 & v) == 0) {
            z1 = z;
            v2 |= (((s)o1).changed(z1) ? 0x20000 : 0x10000);
        }
        else {
            z1 = z;
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                w1 = w.Companion;
            }
            if((v1 & 2) != 0) {
                p4 = null;
            }
            if((v1 & 16) != 0) {
                p5 = null;
            }
            if((v1 & 0x20) != 0) {
                z1 = false;
            }
            if((v1 & 0x40) == 0) {
                a2 = a0;
            }
            else {
                Object object0 = ((s)o1).rememberedValue();
                if(object0 == o.Companion.getEmpty()) {
                    object0 = new Ca.c(7);
                    ((s)o1).updateRememberedValue(object0);
                }
                a2 = (a)object0;
            }
            w w3 = I.buttonClickable-Vn3bF5k$default(SizeKt.sizeIn-qDBjuR0$default(w1, 0.0f, 72.0f, 0.0f, 0.0f, 13, null), null, null, a2, 3, null);
            Arrangement arrangement0 = Arrangement.INSTANCE;
            t t0 = arrangement0.spacedBy-0680j_4(12.0f);
            d d0 = g.Companion;
            n0 n00 = W0.rowMeasurePolicy(t0, d0.getTop(), o1, 6);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            s s0 = (s)o1;
            F f0 = s0.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s0, w3);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a3 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a3);
            }
            else {
                s0.useNode();
            }
            p p8 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p8);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            Y0 y00 = Y0.INSTANCE;
            if(p4 == null) {
                s0.startReplaceGroup(0x16A39571);
            }
            else {
                s0.startReplaceGroup(381520998);
                w w5 = PaddingKt.padding-qDBjuR0$default(w.Companion, 0.0f, 3.0f, 0.0f, 0.0f, 13, null);
                n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                int v4 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
                F f2 = s0.getCurrentCompositionLocalMap();
                w w6 = n.materializeModifier(s0, w5);
                a a4 = f1.getConstructor();
                if(s0.getApplier() == null) {
                    androidx.compose.runtime.k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a4);
                }
                else {
                    s0.useNode();
                }
                p p9 = z.e(f1, s0, n01, s0, f2);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                    z.w(v4, s0, v4, p9);
                }
                Updater.set-impl(s0, w6, f1.getSetModifier());
                p4.invoke(s0, ((int)(v2 >> 3 & 14)));
                s0.endNode();
            }
            s0.endReplaceGroup();
            androidx.compose.ui.t t1 = w.Companion;
            w w7 = X0.weight$default(y00, t1, 1.0f, false, 2, null);
            n0 n02 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.spacedBy-0680j_4(2.0f), d0.getStart(), s0, 6);
            int v5 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f3 = s0.getCurrentCompositionLocalMap();
            w w8 = n.materializeModifier(s0, w7);
            a a5 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a5);
            }
            else {
                s0.useNode();
            }
            p p10 = z.e(f1, s0, n02, s0, f3);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v5)) {
                z.w(v5, s0, v5, p10);
            }
            Updater.set-impl(s0, w8, f1.getSetModifier());
            int v6 = v2 >> 12 & 0x70;
            TextKt.ProvideTextStyle(ud.k.color-4WTKRHQ(ud.k.nonScaledSp(c.INSTANCE.getTypography(s0, 6).getBody1(), z1, s0, v6, 0), c.INSTANCE.getColors(s0, 6).getType1(s0, 0)), p1, s0, v2 >> 3 & 0x70);
            TextKt.ProvideTextStyle(ud.k.color-4WTKRHQ(ud.k.nonScaledSp(c.INSTANCE.getTypography(s0, 6).getBody4(), z1, s0, v6, 0), c.INSTANCE.getColors(s0, 6).getType3(s0, 0)), p2, s0, v2 >> 6 & 0x70);
            s0.endNode();
            if(p5 == null) {
                s0.startReplaceGroup(0x16A39571);
            }
            else {
                s0.startReplaceGroup(0x16C8DFDE);
                w w9 = PaddingKt.padding-qDBjuR0$default(t1, 0.0f, 3.0f, 0.0f, 0.0f, 13, null);
                n0 n03 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                int v7 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
                F f4 = s0.getCurrentCompositionLocalMap();
                w w10 = n.materializeModifier(s0, w9);
                a a6 = f1.getConstructor();
                if(s0.getApplier() == null) {
                    androidx.compose.runtime.k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a6);
                }
                else {
                    s0.useNode();
                }
                p p11 = z.e(f1, s0, n03, s0, f4);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v7)) {
                    z.w(v7, s0, v7, p11);
                }
                Updater.set-impl(s0, w10, f1.getSetModifier());
                p5.invoke(s0, ((int)(v2 >> 12 & 14)));
                s0.endNode();
            }
            s0.endReplaceGroup();
            s0.endNode();
            a1 = a2;
            p6 = p4;
            p7 = p5;
            z2 = z1;
            w2 = w1;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
            p6 = p4;
            p7 = p5;
            z2 = z1;
            a1 = a0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Wc.c(w2, p6, p1, p2, p7, z2, a1, v, v1));
        }
    }

    public static final void HomeArticleText(String s, int v, o o0, int v1) {
        A.checkNotNullParameter(s, "text");
        o o1 = ((s)o0).startRestartGroup(-1575001550);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v2 & 19) != 18 || !((s)o1).getSkipping()) {
            TextKt.Text--4IGK_g(s, null, 0L, 0L, null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, v, 0, null, null, o1, v2 & 14, v2 << 6 & 0x1C00 | 0x30, 120830);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Wc.d(v, v1, 0, s));
        }
    }

    public static final void HomeArticleThumbnailImage(String s, int v, o o0, int v1, int v2) {
        int v6;
        int v5;
        int v4;
        A.checkNotNullParameter(s, "image");
        o o1 = ((s)o0).startRestartGroup(1025719440);
        int v3 = (v1 & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            if((v2 & 2) == 0) {
                v4 = v;
                v5 = ((s)o1).changed(v4) ? 0x20 : 16;
            }
            else {
                v4 = v;
                v5 = 16;
            }
            v3 |= v5;
        }
        else {
            v4 = v;
        }
        if((v3 & 19) != 18 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) != 0 && !((s)o1).getDefaultsInvalid()) {
                ((s)o1).skipToGroupEnd();
                if((v2 & 2) != 0) {
                    v3 &= 0xFFFFFF8F;
                }
                v6 = v4;
            }
            else if((v2 & 2) == 0) {
                v6 = v4;
            }
            else {
                v3 &= 0xFFFFFF8F;
                v6 = S0.img_placeholder_cafe_56;
            }
            ((s)o1).endDefaults();
            w w0 = SizeKt.size-3ABfNKs(w.Companion, 56.0f);
            j j0 = k.RoundedCornerShape-0680j_4(12.0f);
            net.daum.android.cafe.v5.presentation.screen.composable.common.e.CafeAsyncImage(w0, s, v6, "", false, null, net.daum.android.cafe.v5.presentation.screen.composable.common.e.getDefaultImageBorder(((s)o1), 0), j0, null, ((s)o1), v3 << 3 & 0x70 | 0x6C06 | v3 << 3 & 0x380, 0x120);
            v4 = v6;
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new b(s, v4, v1, v2));
        }
    }
}

