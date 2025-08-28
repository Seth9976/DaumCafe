package Xc;

import B.k;
import Fa.M;
import U7.a;
import U7.l;
import U7.q;
import androidx.compose.animation.j0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.p;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.P;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.text.style.x;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;

public abstract class c {
    public static final void CertifiedTableContent(w w0, String s, String s1, String s2, boolean z, a a0, q q0, o o0, int v, int v1) {
        boolean z1;
        w w1;
        int v2;
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(s1, "tableDescription");
        A.checkNotNullParameter(s2, "confirmText");
        A.checkNotNullParameter(a0, "onClickConfirm");
        A.checkNotNullParameter(q0, "content");
        o o1 = ((s)o0).startRestartGroup(0x239EF903);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(s1) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(s2) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            w1 = (v1 & 1) == 0 ? w0 : w.Companion;
            boolean z2 = (v1 & 16) == 0 ? z : true;
            SurfaceKt.Surface-T9BRK9s(null, null, ud.c.INSTANCE.getColors(o1, 6).getBg1White(o1, 0), 0L, 0.0f, 0.0f, null, b.rememberComposableLambda(0x747A3008, true, new Xc.b(w1, s, s1, s2, z2, a0, q0), o1, 54), o1, 0xC00000, 0x7B);
            z1 = z2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            z1 = z;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Wc.c(w1, s, s1, s2, z1, a0, q0, v, v1));
        }
    }

    public static final void CertifiedTableListItem(w w0, String s, String s1, String s2, String s3, boolean z, o o0, int v, int v1) {
        boolean z1;
        String s5;
        w w1;
        long v7;
        long v4;
        ud.c c1;
        s s8;
        String s7;
        s s6;
        String s4;
        int v2;
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "value");
        A.checkNotNullParameter(s3, "buttonText");
        o o1 = ((s)o0).startRestartGroup(1044616824);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(s1) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            s4 = s2;
        }
        else if((v & 0xC00) == 0) {
            s4 = s2;
            v2 |= (((s)o1).changed(s4) ? 0x800 : 0x400);
        }
        else {
            s4 = s2;
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(s3) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            if((v1 & 8) != 0) {
                s4 = null;
            }
            boolean z2 = (v1 & 0x20) == 0 ? z : false;
            ud.c c0 = ud.c.INSTANCE;
            w w3 = PaddingKt.padding-qDBjuR0(p.border-xT4_qwU(w2, 0.5f, c0.getColors(o1, 6).getLine2(o1, 0), k.RoundedCornerShape-0680j_4(4.0f)), 16.0f, 10.0f, 18.0f, 10.0f);
            d d0 = g.Companion;
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), d0.getCenterVertically(), o1, 0x30);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(((s)o1), w3);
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
            U7.p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w4, f1.getSetModifier());
            t t0 = w.Companion;
            TextKt.Text--4IGK_g(s, SizeKt.sizeIn-qDBjuR0$default(t0, 67.0f, 0.0f, 0.0f, 0.0f, 14, null), c0.getColors(((s)o1), 6).getType3(((s)o1), 0), ud.f.nonScaledSp(15, ((s)o1), 6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((s)o1), v2 >> 3 & 14 | 0x30, 0, 0x1FFF0);
            w w5 = X0.weight$default(Y0.INSTANCE, t0, 1.0f, false, 2, null);
            Object object0 = ((s)o1).rememberedValue();
            if((v2 & 0x1C00) == 0x800 || object0 == o.Companion.getEmpty()) {
                s7 = s4;
                object0 = new M(s7, 2);
                s6 = (s)o1;
                s6.updateRememberedValue(object0);
            }
            else {
                s6 = (s)o1;
                s7 = s4;
            }
            TextKt.Text--4IGK_g(s1, androidx.compose.ui.semantics.q.semantics$default(w5, false, ((l)object0), 1, null), c0.getColors(s6, 6).getType1(s6, 0), ud.f.nonScaledSp(15, s6, 6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, s6, v2 >> 6 & 14, 0, 0x1FFF0);
            w w6 = SizeKt.sizeIn-qDBjuR0$default(t0, 72.0f, 32.0f, 0.0f, 0.0f, 12, null);
            if(z2) {
                s8 = s6;
                s8.startReplaceGroup(0x620F47BC);
                c1 = c0;
                v4 = c1.getColors(s8, 6).getTypeBlue(s8, 0);
            }
            else {
                s8 = s6;
                c1 = c0;
                s8.startReplaceGroup(0x620F4B9B);
                v4 = c1.getColors(s8, 6).getLineRed(s8, 0);
            }
            s8.endReplaceGroup();
            w w7 = p.border-xT4_qwU(w6, 0.5f, v4, k.RoundedCornerShape-0680j_4(50.0f));
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getCenter(), false);
            int v5 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s8, 0);
            F f2 = s8.getCurrentCompositionLocalMap();
            w w8 = n.materializeModifier(s8, w7);
            a a1 = f1.getConstructor();
            if(s8.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s8.startReusableNode();
            if(s8.getInserting()) {
                s8.createNode(a1);
            }
            else {
                s8.useNode();
            }
            U7.p p1 = z.e(f1, s8, n01, s8, f2);
            if(s8.getInserting() || !A.areEqual(s8.rememberedValue(), v5)) {
                z.w(v5, s8, v5, p1);
            }
            Updater.set-impl(s8, w8, f1.getSetModifier());
            Object object1 = s8.consume(TextKt.getLocalTextStyle());
            long v6 = ud.f.nonScaledSp(13, s8, 6);
            if(z2) {
                s8.startReplaceGroup(0x1610BC16);
                v7 = c1.getColors(s8, 6).getTypeBlue(s8, 0);
            }
            else {
                s8.startReplaceGroup(0x1610BFF5);
                v7 = c1.getColors(s8, 6).getTypeRed(s8, 0);
            }
            s8.endReplaceGroup();
            TextKt.Text--4IGK_g(s3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k0.copy-p1EtxEg$default(((k0)object1), v7, v6, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.M(false), null, 0, 0, null, 0xF7FFFC, null), s8, v2 >> 12 & 14, 0, 0xFFFE);
            boolean z3 = !j0.B(s8);
            z1 = z2;
            s5 = s7;
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            s5 = s4;
            z1 = z;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Xc.a(w1, s, s1, s5, s3, z1, v, v1, 0));
        }
    }

    public static final void a(w w0, String s, String s1, o o0, int v) {
        s s3;
        o o1 = ((s)o0).startRestartGroup(0xD15C17F1);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(s1) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            Arrangement arrangement0 = Arrangement.INSTANCE;
            androidx.compose.foundation.layout.t t0 = arrangement0.spacedBy-0680j_4(13.5f);
            d d0 = g.Companion;
            n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(t0, d0.getStart(), o1, 6);
            int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            s s2 = (s)o1;
            F f0 = s2.getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(s2, w0);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(s2.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s2.startReusableNode();
            if(s2.getInserting()) {
                s2.createNode(a0);
            }
            else {
                s2.useNode();
            }
            U7.p p0 = z.e(f1, s2, n00, s2, f0);
            if(s2.getInserting() || !A.areEqual(s2.rememberedValue(), v2)) {
                z.w(v2, s2, v2, p0);
            }
            Updater.set-impl(s2, w1, f1.getSetModifier());
            t t1 = w.Companion;
            w w2 = SizeKt.fillMaxWidth$default(t1, 0.0f, 1, null);
            n0 n01 = W0.rowMeasurePolicy(arrangement0.spacedBy-D5KLDUw(5.0f, d0.getCenterHorizontally()), d0.getCenterVertically(), s2, 54);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s2, 0);
            F f2 = s2.getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(s2, w2);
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
            U7.p p1 = z.e(f1, s2, n01, s2, f2);
            if(s2.getInserting() || !A.areEqual(s2.rememberedValue(), v3)) {
                z.w(v3, s2, v3, p1);
            }
            Updater.set-impl(s2, w3, f1.getSetModifier());
            w w4 = SizeKt.size-VpY3zN4(t1, 18.0f, 20.0f);
            ImageKt.Image(Z.g.painterResource(S0.ic_badge_certified_18_20, s2, 0), "certified table title image", w4, null, null, 0.0f, null, s2, 0x1B0, 120);
            ud.c c0 = ud.c.INSTANCE;
            long v4 = c0.getColors(s2, 6).getType1(s2, 0);
            long v5 = ud.f.nonScaledSp(16, s2, 6);
            P p2 = Q.Companion;
            TextKt.Text--4IGK_g(s, null, v4, v5, null, null, null, 0L, null, null, 0L, p2.getEllipsis-gIe3tQ8(), false, 1, 0, null, null, s2, v1 >> 3 & 14, 0xC30, 0x1D7F2);
            s2.endNode();
            if(s1.length() > 0) {
                s2.startReplaceGroup(0xE1BF7721);
                w w5 = SizeKt.fillMaxWidth$default(t1, 0.0f, 1, null);
                long v6 = c0.getColors(s2, 6).getType3(s2, 0);
                long v7 = ud.f.nonScaledSp(14, s2, 6);
                int v8 = p2.getEllipsis-gIe3tQ8();
                s3 = s2;
                TextKt.Text--4IGK_g(s1, w5, v6, v7, null, null, null, 0L, null, x.box-impl(x.Companion.getCenter-e0LSkKk()), 0L, v8, false, 2, 0, null, null, s3, 14 & v1 >> 6 | 0x30, 0xC30, 0x1D5F0);
            }
            else {
                s3 = s2;
                s3.startReplaceGroup(0xE186C03B);
            }
            s3.endReplaceGroup();
            s3.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new V8.a(w0, s, s1, v, 1));
        }
    }
}

