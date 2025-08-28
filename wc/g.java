package Wc;

import B.k;
import Fa.F;
import Fa.G;
import Fa.u;
import U7.a;
import U7.q;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.p;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.draw.f;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.I;
import ud.c;

public abstract class g {
    public static final void HomeButton(w w0, boolean z, a a0, q q0, o o0, int v, int v1) {
        boolean z2;
        w w1;
        w w6;
        boolean z3;
        w w3;
        boolean z1;
        int v2;
        A.checkNotNullParameter(a0, "onClick");
        A.checkNotNullParameter(q0, "content");
        o o1 = ((s)o0).startRestartGroup(0xE3DD6DC1);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
            z1 = z;
        }
        else if((v & 0x30) == 0) {
            z1 = z;
            v2 |= (((s)o1).changed(z1) ? 0x20 : 16);
        }
        else {
            z1 = z;
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            if((v1 & 2) != 0) {
                z1 = false;
            }
            if(z1) {
                ((s)o1).startReplaceGroup(0xE4EAA129);
                ((s)o1).endReplaceGroup();
                w3 = w.Companion;
            }
            else {
                ((s)o1).startReplaceGroup(0xE4EB190B);
                t t0 = w.Companion;
                Object object0 = ((s)o1).rememberedValue();
                if((v2 & 0x380) == 0x100 || object0 == o.Companion.getEmpty()) {
                    object0 = new F(a0, 4);
                    ((s)o1).updateRememberedValue(object0);
                }
                w w4 = I.buttonClickable-Vn3bF5k$default(t0, null, null, ((a)object0), 3, null);
                ((s)o1).endReplaceGroup();
                w3 = w4;
            }
            if(z1) {
                ((s)o1).startReplaceGroup(0xE4ECC614);
                z3 = true;
                w w5 = p.border-xT4_qwU(f.clip(SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(w.Companion, 18.0f, 0.0f, 18.0f, 24.0f, 2, null), 0.0f, 1, null), k.RoundedCornerShape(50)), 0.5f, c.INSTANCE.getColors(((s)o1), 6).getBtnLineGrey(((s)o1), 0), k.RoundedCornerShape(50));
                Object object1 = ((s)o1).rememberedValue();
                if((v2 & 0x380) == 0x100 || object1 == o.Companion.getEmpty()) {
                    object1 = new F(a0, 5);
                    ((s)o1).updateRememberedValue(object1);
                }
                w6 = PaddingKt.padding-VpY3zN4(I.buttonClickable-Vn3bF5k$default(w5, null, null, ((a)object1), 3, null), 24.0f, 16.0f);
                ((s)o1).endReplaceGroup();
            }
            else {
                z3 = false;
                ((s)o1).startReplaceGroup(0xE4F332C6);
                ((s)o1).endReplaceGroup();
                w6 = SizeKt.fillMaxWidth$default(PaddingKt.padding-VpY3zN4$default(w.Companion, 0.0f, 24.0f, 1, null), 0.0f, 1, null);
            }
            w w7 = w2.then(w3);
            d d0 = androidx.compose.ui.g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getCenter(), false);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            s s0 = (s)o1;
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w8 = n.materializeModifier(s0, w7);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a1 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            U7.p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p0);
            }
            Updater.set-impl(s0, w8, f1.getSetModifier());
            n0 n01 = W0.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-D5KLDUw(2.0f, d0.getCenterHorizontally()), d0.getCenterVertically(), s0, 54);
            int v4 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
            w w9 = n.materializeModifier(s0, w6);
            a a2 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a2);
            }
            else {
                s0.useNode();
            }
            U7.p p1 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p1);
            }
            Updater.set-impl(s0, w9, f1.getSetModifier());
            TextKt.ProvideTextStyle(ud.k.bold$default(ud.k.color-4WTKRHQ(c.INSTANCE.getTypography(s0, 6).getBody2(), c.INSTANCE.getColors(s0, 6).getType1(s0, 0)), false, 1, null), b.rememberComposableLambda(0x98EEB606, true, new Wc.f(q0, Y0.INSTANCE, 0), s0, 54), s0, 0x30);
            s0.endNode();
            s0.endNode();
            w1 = w2;
            z2 = z3;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            z2 = z1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new u(w1, z2, a0, q0, v, v1, 1));
        }
    }

    public static final void HomeRefreshButton(a a0, o o0, int v) {
        A.checkNotNullParameter(a0, "onClickRefresh");
        o o1 = ((s)o0).startRestartGroup(-1024988391);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
        if((v1 & 3) != 2 || !((s)o1).getSkipping()) {
            t t0 = w.Companion;
            w w0 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
            s s0 = (s)o1;
            Object object0 = s0.rememberedValue();
            if((v1 & 14) == 4 || object0 == o.Companion.getEmpty()) {
                object0 = new F(a0, 6);
                s0.updateRememberedValue(object0);
            }
            w w1 = PaddingKt.padding-qDBjuR0(I.buttonClickable-Vn3bF5k$default(w0, null, null, ((a)object0), 3, null), 18.0f, 16.0f, 18.0f, 24.0f);
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-D5KLDUw(2.0f, androidx.compose.ui.g.Companion.getCenterHorizontally()), androidx.compose.ui.g.Companion.getTop(), s0, 6);
            int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(s0, w1);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a1 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            U7.p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                z.w(v2, s0, v2, p0);
            }
            Updater.set-impl(s0, w2, f1.getSetModifier());
            w w3 = SizeKt.size-3ABfNKs(t0, 24.0f);
            ImageKt.Image(Z.g.painterResource(S0.ic_24_refresh, s0, 0), "", w3, null, null, 0.0f, null, s0, 0x1B0, 120);
            w w4 = PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 2.0f, 0.0f, 0.0f, 13, null);
            TextKt.Text--4IGK_g(Z.k.stringResource(Z0.more, s0, 0), w4, c.INSTANCE.getColors(s0, 6).getType1(s0, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ud.k.nonScaledSp(ud.k.bold$default(c.INSTANCE.getTypography(s0, 6).getBody2(), false, 1, null), false, s0, 0, 1), s0, 0x30, 0, 0xFFF8);
            s0.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new G(a0, v, 1));
        }
    }
}

