package net.daum.android.cafe.v5.presentation.screen.drawer.composable;

import U7.a;
import U7.p;
import Wc.q;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.K;
import ud.c;

public abstract class u {
    public static final void SideMenuTableMyProfile(w w0, OcafeProfile ocafeProfile0, a a0, a a1, o o0, int v, int v1) {
        a a5;
        a a4;
        w w1;
        String s4;
        String s2;
        w w7;
        a a3;
        a a2;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xA117F401);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(ocafeProfile0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            a2 = a0;
        }
        else if((v & 0x180) == 0) {
            a2 = a0;
            v2 |= (((s)o1).changedInstance(a2) ? 0x100 : 0x80);
        }
        else {
            a2 = a0;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            a3 = a1;
        }
        else if((v & 0xC00) == 0) {
            a3 = a1;
            v2 |= (((s)o1).changedInstance(a3) ? 0x800 : 0x400);
        }
        else {
            a3 = a1;
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            if((v1 & 4) != 0) {
                a2 = null;
            }
            if((v1 & 8) != 0) {
                a3 = null;
            }
            w w3 = SizeKt.fillMaxWidth$default(w2, 0.0f, 1, null);
            c c0 = c.INSTANCE;
            w w4 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(w3, c0.getColors(o1, 6).getBg1White(o1, 0), null, 2, null), 16.0f, 10.0f);
            s s0 = (s)o1;
            Object object0 = s0.rememberedValue();
            if((v2 & 0x380) == 0x100 || object0 == o.Companion.getEmpty()) {
                object0 = new t(a2, 0);
                s0.updateRememberedValue(object0);
            }
            w w5 = I.buttonClickable-Vn3bF5k$default(w4, null, null, ((a)object0), 3, null);
            d d0 = g.Companion;
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), d0.getTop(), s0, 0);
            int v3 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w6 = n.materializeModifier(s0, w5);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a6 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a6);
            }
            else {
                s0.useNode();
            }
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting()) {
                w7 = w2;
                z.w(v3, s0, v3, p0);
            }
            else {
                w7 = w2;
                if(!A.areEqual(s0.rememberedValue(), v3)) {
                    z.w(v3, s0, v3, p0);
                }
            }
            Updater.set-impl(s0, w6, f1.getSetModifier());
            Y0 y00 = Y0.INSTANCE;
            androidx.compose.ui.t t0 = w.Companion;
            w w8 = y00.align(SizeKt.size-3ABfNKs(t0, 40.0f), d0.getCenterVertically());
            if(ocafeProfile0 == null) {
                s2 = "";
            }
            else {
                OcafeImage ocafeImage0 = ocafeProfile0.getImage();
                if(ocafeImage0 == null) {
                    s2 = "";
                }
                else {
                    String s1 = ocafeImage0.getSmall();
                    s2 = s1 == null ? "" : s1;
                }
            }
            K.SquircleProfileImage(w8, s2, 0, Z.k.stringResource(Z0.NavigationBar_string_button_ocafe_profile, s0, 0), s0, 0, 4);
            if(ocafeProfile0 == null) {
                s4 = "";
            }
            else {
                String s3 = ocafeProfile0.getNickname();
                s4 = s3 == null ? "" : s3;
            }
            long v4 = c0.getColors(s0, 6).getType1(s0, 0);
            k0 k00 = k0.copy-p1EtxEg$default(((k0)s0.consume(TextKt.getLocalTextStyle())), 0L, g0.F.getSp(17), T.Companion.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFF9, null);
            TextKt.Text--4IGK_g(s4, y00.align(PaddingKt.padding-qDBjuR0$default(X0.weight$default(y00, t0, 1.0f, false, 2, null), 12.0f, 0.0f, 9.0f, 0.0f, 10, null), d0.getCenterVertically()), v4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, s0, 0, 0, 0xFFF8);
            Painter painter0 = Z.g.painterResource(S0.profile_modify, s0, 0);
            long v5 = c0.getColors(s0, 6).getIc2(s0, 0);
            String s5 = Z.k.stringResource(Z0.NavigationBar_string_title_ocafe_edit_profile, s0, 0);
            w w9 = y00.align(t0, d0.getCenterVertically());
            Object object1 = s0.rememberedValue();
            if((v2 & 0x1C00) == 0x800 || object1 == o.Companion.getEmpty()) {
                object1 = new t(a3, 1);
                s0.updateRememberedValue(object1);
            }
            IconKt.Icon-ww6aTOc(painter0, s5, I.buttonClickable-Vn3bF5k$default(w9, null, null, ((a)object1), 3, null), v5, s0, 0, 0);
            s0.endNode();
            a4 = a2;
            a5 = a3;
            w1 = w7;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            a4 = a2;
            a5 = a3;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new q(w1, ocafeProfile0, a4, a5, v, v1, 12));
        }
    }
}

