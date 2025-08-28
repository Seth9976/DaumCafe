package net.daum.android.cafe.v5.presentation.screen.drawer.composable;

import U7.a;
import androidx.compose.animation.j0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.e;
import net.daum.android.cafe.v5.presentation.screen.composable.common.K;
import ud.c;

public abstract class p {
    public static final void SideMenuSectionItem(w w0, String s, boolean z, boolean z1, boolean z2, a a0, o o0, int v, int v1) {
        a a1;
        boolean z4;
        boolean z3;
        w w1;
        s s2;
        a a2;
        int v2;
        A.checkNotNullParameter(s, "title");
        o o1 = ((s)o0).startRestartGroup(0xEEF4DBE3);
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
            v2 |= (((s)o1).changed(z) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(z1) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(z2) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            boolean z5 = (v1 & 8) == 0 ? z1 : false;
            boolean z6 = (v1 & 16) == 0 ? z2 : true;
            if((v1 & 0x20) == 0) {
                a2 = a0;
            }
            else {
                Object object0 = ((s)o1).rememberedValue();
                if(object0 == o.Companion.getEmpty()) {
                    object0 = new e(11);
                    ((s)o1).updateRememberedValue(object0);
                }
                a2 = (a)object0;
            }
            w w3 = SizeKt.fillMaxWidth$default(w2, 0.0f, 1, null);
            c c0 = c.INSTANCE;
            w w4 = I.noRippleClickable-XHw0xAI$default(BackgroundKt.background-bw27NRU$default(w3, c0.getColors(o1, 6).getBg1White(o1, 0), null, 2, null), null, null, null, a2, 7, null);
            d d0 = g.Companion;
            n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), d0.getStart(), o1, 0);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            s s1 = (s)o1;
            androidx.compose.runtime.F f0 = s1.getCurrentCompositionLocalMap();
            w w5 = n.materializeModifier(s1, w4);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a3 = f1.getConstructor();
            if(s1.getApplier() == null) {
                k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a3);
            }
            else {
                s1.useNode();
            }
            U7.p p0 = z.e(f1, s1, n00, s1, f0);
            if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v3)) {
                z.w(v3, s1, v3, p0);
            }
            Updater.set-impl(s1, w5, f1.getSetModifier());
            if(z5) {
                s1.startReplaceGroup(0xFED82FD0);
                K.CafeSimpleLineDivider-aM-cp0Q(null, 0L, 0.0f, s1, 0, 7);
            }
            else {
                s1.startReplaceGroup(-602261271);
            }
            s1.endReplaceGroup();
            t t0 = w.Companion;
            w w6 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), 16.0f, 8.0f);
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v4 = k.getCurrentCompositeKeyHash(s1, 0);
            androidx.compose.runtime.F f2 = s1.getCurrentCompositionLocalMap();
            w w7 = n.materializeModifier(s1, w6);
            a a4 = f1.getConstructor();
            if(s1.getApplier() == null) {
                k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a4);
            }
            else {
                s1.useNode();
            }
            U7.p p1 = z.e(f1, s1, n01, s1, f2);
            if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v4)) {
                z.w(v4, s1, v4, p1);
            }
            Updater.set-impl(s1, w7, f1.getSetModifier());
            long v5 = c0.getColors(s1, 6).getType3(s1, 0);
            k0 k00 = k0.copy-p1EtxEg$default(((k0)s1.consume(TextKt.getLocalTextStyle())), 0L, g0.F.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFD, null);
            w w8 = OffsetKt.offset-VpY3zN4$default(BoxScopeInstance.INSTANCE.align(t0, d0.getCenterStart()), 0.0f, 1.0f, 1, null);
            BoxScopeInstance boxScopeInstance0 = BoxScopeInstance.INSTANCE;
            TextKt.Text--4IGK_g(s, w8, v5, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, s1, v2 >> 3 & 14, 0, 0xFFF8);
            if(z6) {
                s2 = s1;
                s2.startReplaceGroup(0x511110FB);
                Painter painter0 = Z.g.painterResource((z ? S0.ico_48_arrow_down : S0.ico_48_arrow_up), s2, 0);
                String s3 = Z.k.stringResource((z ? Z0.acc_unfold : Z0.acc_fold), s2, 0);
                long v6 = c0.getColors(s2, 6).getIc2(s2, 0);
                IconKt.Icon-ww6aTOc(painter0, s3, boxScopeInstance0.align(t0, d0.getCenterEnd()), v6, s2, 0, 0);
            }
            else {
                s2 = s1;
                s2.startReplaceGroup(0x50F4CD63);
            }
            s2.endReplaceGroup();
            boolean z7 = !j0.B(s2);
            z3 = z5;
            z4 = z6;
            a1 = a2;
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            z3 = z1;
            z4 = z2;
            a1 = a0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.drawer.composable.o(w1, s, z, z3, z4, a1, v, v1));
        }
    }
}

