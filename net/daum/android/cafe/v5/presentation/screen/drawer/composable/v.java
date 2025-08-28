package net.daum.android.cafe.v5.presentation.screen.drawer.composable;

import U7.a;
import U7.p;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.I;
import ud.c;

public abstract class v {
    public static final void SideMenuTopBar(w w0, a a0, a a1, o o0, int v, int v1) {
        w w1;
        a a3;
        a a2;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x75870EB2);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
            a2 = a0;
        }
        else if((v & 0x30) == 0) {
            a2 = a0;
            v2 |= (((s)o1).changedInstance(a2) ? 0x20 : 16);
        }
        else {
            a2 = a0;
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            a3 = a1;
        }
        else if((v & 0x180) == 0) {
            a3 = a1;
            v2 |= (((s)o1).changedInstance(a3) ? 0x100 : 0x80);
        }
        else {
            a3 = a1;
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            if((v1 & 2) != 0) {
                a2 = null;
            }
            if((v1 & 4) != 0) {
                a3 = null;
            }
            w w3 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(w2, 0.0f, 1, null), c.INSTANCE.getColors(o1, 6).getBg1White(o1, 0), null, 2, null), 12.0f, 15.0f);
            d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            s s0 = (s)o1;
            F f0 = s0.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s0, w3);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a4 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a4);
            }
            else {
                s0.useNode();
            }
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p0);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            BoxScopeInstance boxScopeInstance0 = BoxScopeInstance.INSTANCE;
            androidx.compose.foundation.layout.s s1 = Arrangement.INSTANCE.spacedBy-D5KLDUw(12.0f, d0.getStart());
            t t0 = w.Companion;
            w w5 = boxScopeInstance0.align(t0, d0.getTopEnd());
            n0 n01 = W0.rowMeasurePolicy(s1, d0.getTop(), s0, 6);
            int v4 = k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w6 = n.materializeModifier(s0, w5);
            a a5 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a5);
            }
            else {
                s0.useNode();
            }
            p p1 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p1);
            }
            Updater.set-impl(s0, w6, f1.getSetModifier());
            Painter painter0 = Z.g.painterResource(S0.ic_profile_all, s0, 0);
            String s2 = Z.k.stringResource(Z0.close, s0, 0);
            w w7 = SizeKt.size-3ABfNKs(t0, 32.0f);
            Object object0 = s0.rememberedValue();
            if((v2 & 0x380) == 0x100 || object0 == o.Companion.getEmpty()) {
                object0 = new net.daum.android.cafe.v5.presentation.screen.drawer.composable.t(a3, 2);
                s0.updateRememberedValue(object0);
            }
            ImageKt.Image(painter0, s2, I.buttonClickable-Vn3bF5k$default(w7, null, null, ((a)object0), 3, null), null, null, 0.0f, null, s0, 0, 120);
            s0.endNode();
            boolean z = false;
            Painter painter1 = Z.g.painterResource(S0.ic_close, s0, 0);
            String s3 = Z.k.stringResource(Z0.NavigationBar_string_button_all, s0, 0);
            w w8 = SizeKt.size-3ABfNKs(boxScopeInstance0.align(t0, d0.getTopStart()), 32.0f);
            if((v2 & 0x70) == 0x20) {
                z = true;
            }
            Object object1 = s0.rememberedValue();
            if(z || object1 == o.Companion.getEmpty()) {
                object1 = new net.daum.android.cafe.v5.presentation.screen.drawer.composable.t(a2, 3);
                s0.updateRememberedValue(object1);
            }
            ImageKt.Image(painter1, s3, I.buttonClickable-Vn3bF5k$default(w8, null, null, ((a)object1), 3, null), null, null, 0.0f, null, s0, 0, 120);
            s0.endNode();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new hd.s(v, w1, v1, a2, 8, a3));
        }
    }
}

