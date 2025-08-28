package net.daum.android.cafe.v5.presentation.screen.composable.ocafe;

import U7.a;
import U7.p;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.composable.common.K0;

public abstract class c {
    public static final void OcafeCommentLikeCount-eHTjO5g(w w0, int v, boolean z, int v1, boolean z1, float f, a a0, a a1, o o0, int v2, int v3) {
        float f2;
        boolean z2;
        w w1;
        w w4;
        float f1;
        int v4;
        A.checkNotNullParameter(a0, "onCommentClick");
        A.checkNotNullParameter(a1, "onRecommendClick");
        o o1 = ((s)o0).startRestartGroup(1178400453);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v2 & 0x30) == 0) {
            v4 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            v4 |= (((s)o1).changed(z) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v4 |= (((s)o1).changed(v1) ? 0x800 : 0x400);
        }
        if((v2 & 0x6000) == 0) {
            v4 |= (((s)o1).changed(z1) ? 0x4000 : 0x2000);
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
            f1 = f;
        }
        else if((0x30000 & v2) == 0) {
            f1 = f;
            v4 |= (((s)o1).changed(f1) ? 0x20000 : 0x10000);
        }
        else {
            f1 = f;
        }
        if((0x180000 & v2) == 0) {
            v4 |= (((s)o1).changedInstance(a0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v2) == 0) {
            v4 |= (((s)o1).changedInstance(a1) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v4) != 4793490 || !((s)o1).getSkipping()) {
            w w2 = (v3 & 1) == 0 ? w0 : w.Companion;
            boolean z3 = (v3 & 4) == 0 ? z : false;
            if((v3 & 0x20) != 0) {
                f1 = 0.0f;
            }
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getCenterVertically(), o1, 0x30);
            int v5 = k.getCurrentCompositeKeyHash(o1, 0);
            F f3 = ((s)o1).getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(((s)o1), w2);
            f f4 = androidx.compose.ui.node.g.Companion;
            a a2 = f4.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a2);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f4, o2, n00, o2, f3);
            if(((s)o2).getInserting()) {
                w4 = w2;
                z.w(v5, ((s)o2), v5, p0);
            }
            else {
                w4 = w2;
                if(!A.areEqual(((s)o2).rememberedValue(), v5)) {
                    z.w(v5, ((s)o2), v5, p0);
                }
            }
            Updater.set-impl(((s)o2), w3, f4.getSetModifier());
            TextKt.ProvideTextStyle(k0.copy-p1EtxEg$default(((k0)((s)o1).consume(TextKt.getLocalTextStyle())), ud.c.INSTANCE.getColors(((s)o1), 6).getType3(((s)o1), 0), g0.F.getSp(13), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFC, null), b.rememberComposableLambda(990040016, true, new net.daum.android.cafe.v5.presentation.screen.composable.ocafe.a(z3, v, f1, a0, v1, z1, a1), ((s)o1), 54), ((s)o1), 0x30);
            ((s)o1).endNode();
            f2 = f1;
            z2 = z3;
            w1 = w4;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            z2 = z;
            f2 = f1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.ocafe.b(w1, v, z2, v1, z1, f2, a0, a1, v2, v3));
        }
    }

    public static final void a(w w0, Painter painter0, String s, String s1, float f, long v, a a0, o o0, int v1, int v2) {
        w w1;
        w w2;
        int v6;
        int v5;
        long v4;
        int v3;
        o o1 = ((s)o0).startRestartGroup(-250387256);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changedInstance(painter0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(s) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(s1) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(f) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            if((v2 & 0x20) == 0) {
                v4 = v;
                v5 = ((s)o1).changed(v4) ? 0x20000 : 0x10000;
            }
            else {
                v4 = v;
                v5 = 0x10000;
            }
            v3 |= v5;
        }
        else {
            v4 = v;
        }
        if((0x180000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v3) != 0x92492 || !((s)o1).getSkipping()) {
            s s2 = (s)o1;
            s2.startDefaults();
            if((v1 & 1) == 0 || s2.getDefaultsInvalid()) {
                w2 = (v2 & 1) == 0 ? w0 : w.Companion;
                if((v2 & 0x20) != 0) {
                    v4 = ((k0)s2.consume(TextKt.getLocalTextStyle())).getColor-0d7_KjU();
                    v3 &= 0xFFF8FFFF;
                }
                v6 = v3;
            }
            else {
                s2.skipToGroupEnd();
                if((v2 & 0x20) != 0) {
                    v3 &= 0xFFF8FFFF;
                }
                v6 = v3;
                w2 = w0;
            }
            s2.endDefaults();
            Object object0 = s2.rememberedValue();
            if((0x380000 & v6) == 0x100000 || object0 == o.Companion.getEmpty()) {
                object0 = new Fa.F(a0, 14);
                s2.updateRememberedValue(object0);
            }
            w w3 = PaddingKt.padding-qDBjuR0$default(ClickableKt.clickable-XHw0xAI$default(w2, false, null, null, ((a)object0), 7, null), 0.0f, 0.0f, 0.0f, f, 7, null);
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(3.0f), g.Companion.getCenterVertically(), s2, 54);
            int v7 = k.getCurrentCompositeKeyHash(s2, 0);
            F f1 = s2.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s2, w3);
            f f2 = androidx.compose.ui.node.g.Companion;
            a a1 = f2.getConstructor();
            if(s2.getApplier() == null) {
                k.invalidApplier();
            }
            s2.startReusableNode();
            if(s2.getInserting()) {
                s2.createNode(a1);
            }
            else {
                s2.useNode();
            }
            p p0 = z.e(f2, s2, n00, s2, f1);
            if(s2.getInserting() || !A.areEqual(s2.rememberedValue(), v7)) {
                z.w(v7, s2, v7, p0);
            }
            Updater.set-impl(s2, w4, f2.getSetModifier());
            ImageKt.Image(painter0, s, null, null, null, 0.0f, null, s2, v6 >> 3 & 0x7E, 0x7C);
            TextKt.Text--4IGK_g(s1, SizeKt.sizeIn-qDBjuR0$default(SizeKt.wrapContentSize$default(w.Companion, null, false, 3, null), 33.0f, 0.0f, 0.0f, 0.0f, 14, null), v4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, s2, v6 >> 9 & 14 | 0x30 | v6 >> 9 & 0x380, 0, 0x1FFF8);
            s2.endNode();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new K0(w1, painter0, s, s1, f, v4, a0, v1, v2));
        }
    }
}

