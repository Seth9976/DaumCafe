package net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable;

import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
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
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.v5.presentation.model.KeywordMatchInfoKt;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableInfo;
import net.daum.android.cafe.v5.presentation.screen.otable.shot.a;
import ud.c;

public abstract class v {
    public static final void WriteSelectTableItem(w w0, WriteSelectTableInfo writeSelectTableInfo0, l l0, o o0, int v, int v1) {
        l l2;
        w w1;
        l l1;
        int v2;
        A.checkNotNullParameter(writeSelectTableInfo0, "table");
        o o1 = ((s)o0).startRestartGroup(0x898E57A);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((v & 0x40) == 0 ? ((s)o1).changed(writeSelectTableInfo0) : ((s)o1).changedInstance(writeSelectTableInfo0)) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            l1 = l0;
        }
        else if((v & 0x180) == 0) {
            l1 = l0;
            v2 |= (((s)o1).changedInstance(l1) ? 0x100 : 0x80);
        }
        else {
            l1 = l0;
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            if((v1 & 4) != 0) {
                Object object0 = ((s)o1).rememberedValue();
                if(object0 == o.Companion.getEmpty()) {
                    object0 = new a(7);
                    ((s)o1).updateRememberedValue(object0);
                }
                l1 = (l)object0;
            }
            w w3 = SizeKt.fillMaxWidth$default(w2, 0.0f, 1, null);
            c c0 = c.INSTANCE;
            w w4 = BackgroundKt.background-bw27NRU$default(w3, c0.getColors(o1, 6).getBg1White(o1, 0), null, 2, null);
            int v3 = (v2 & 0x70) == 0x20 || (v2 & 0x40) != 0 && ((s)o1).changedInstance(writeSelectTableInfo0) ? 1 : 0;
            s s0 = (s)o1;
            Object object1 = s0.rememberedValue();
            if((((v2 & 0x380) == 0x100 ? 1 : 0) | v3) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new u(0, l1, writeSelectTableInfo0);
                s0.updateRememberedValue(object1);
            }
            w w5 = PaddingKt.padding-VpY3zN4(I.buttonClickable-Vn3bF5k$default(w4, null, null, ((U7.a)object1), 3, null), 16.0f, 6.0f);
            d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v4 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w6 = n.materializeModifier(s0, w5);
            f f1 = androidx.compose.ui.node.g.Companion;
            U7.a a0 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a0);
            }
            else {
                s0.useNode();
            }
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p0);
            }
            Updater.set-impl(s0, w6, f1.getSetModifier());
            Arrangement arrangement0 = Arrangement.INSTANCE;
            androidx.compose.foundation.layout.s s1 = arrangement0.spacedBy-D5KLDUw(8.0f, d0.getStart());
            t t0 = w.Companion;
            w w7 = SizeKt.fillMaxWidth$default(BoxScopeInstance.INSTANCE.align(t0, d0.getTopStart()), 0.0f, 1, null);
            n0 n01 = W0.rowMeasurePolicy(s1, d0.getCenterVertically(), s0, 54);
            int v5 = k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w8 = n.materializeModifier(s0, w7);
            U7.a a1 = f1.getConstructor();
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
            p p1 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v5)) {
                z.w(v5, s0, v5, p1);
            }
            Updater.set-impl(s0, w8, f1.getSetModifier());
            Y0 y00 = Y0.INSTANCE;
            net.daum.android.cafe.v5.presentation.screen.drawer.composable.s.SideMenuCircleImage(null, writeSelectTableInfo0.getImage().getSmall(), s0, 0, 1);
            androidx.compose.foundation.layout.s s2 = arrangement0.spacedBy-D5KLDUw(4.0f, d0.getStart());
            w w9 = X0.weight$default(y00, t0, 1.0f, false, 2, null);
            n0 n02 = W0.rowMeasurePolicy(s2, d0.getCenterVertically(), s0, 54);
            int v6 = k.getCurrentCompositeKeyHash(s0, 0);
            F f3 = s0.getCurrentCompositionLocalMap();
            w w10 = n.materializeModifier(s0, w9);
            U7.a a2 = f1.getConstructor();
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
            p p2 = z.e(f1, s0, n02, s0, f3);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v6)) {
                z.w(v6, s0, v6, p2);
            }
            Updater.set-impl(s0, w10, f1.getSetModifier());
            n0 n03 = W0.rowMeasurePolicy(arrangement0.spacedBy-D5KLDUw(2.0f, d0.getStart()), d0.getCenterVertically(), s0, 54);
            int v7 = k.getCurrentCompositeKeyHash(s0, 0);
            F f4 = s0.getCurrentCompositionLocalMap();
            w w11 = n.materializeModifier(s0, t0);
            U7.a a3 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a3);
            }
            else {
                s0.useNode();
            }
            p p3 = z.e(f1, s0, n03, s0, f4);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v7)) {
                z.w(v7, s0, v7, p3);
            }
            Updater.set-impl(s0, w11, f1.getSetModifier());
            if(writeSelectTableInfo0.getType().isCertified()) {
                s0.startReplaceGroup(0xD3E0FA23);
                w w12 = SizeKt.size-3ABfNKs(PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 1.0f, 0.0f, 0.0f, 13, null), 16.0f);
                ImageKt.Image(Z.g.painterResource(S0.ic_16_certified, s0, 0), null, w12, null, null, 0.0f, null, s0, 0x1B0, 120);
            }
            else {
                s0.startReplaceGroup(0xD3BBAF3A);
            }
            s0.endReplaceGroup();
            i i0 = KeywordMatchInfoKt.buildHighlightByKeywordMatchInfo(writeSelectTableInfo0, s0, v2 >> 3 & 14);
            int v8 = Q.Companion.getEllipsis-gIe3tQ8();
            TextKt.Text-IbK3jfQ(i0, y00.weight(t0, 1.0f, false), 0L, 0L, null, null, null, 0L, null, null, 0L, v8, false, 1, 0, null, null, c0.getTypography(s0, 6).getBody2(), s0, 0, 0xC30, 0x1D7FC);
            if(writeSelectTableInfo0.getGuestCount() > 0) {
                s0.startReplaceGroup(-739528006);
                w w13 = PaddingKt.padding-qDBjuR0$default(t0, 8.0f, 0.0f, 0.0f, 0.0f, 14, null);
                TextKt.Text--4IGK_g(j0.p(Z.k.stringResource(Z0.WriteSelectTableSearchBar_guest_count, s0, 0), " ", x.getFormattedCountWithMaxAppendUnit(writeSelectTableInfo0.getGuestCount(), 0x98967F)), w13, c0.getColors(s0, 6).getType3(s0, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c0.getTypography(s0, 6).getBody4(), s0, 0x30, 0, 0xFFF8);
            }
            else {
                s0.startReplaceGroup(0xD3BBAF3A);
            }
            s0.endReplaceGroup();
            s0.endNode();
            s0.endNode();
            s0.endNode();
            s0.endNode();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        l2 = l1;
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new hd.s(v, w1, v1, writeSelectTableInfo0, 13, l2));
        }
    }
}

