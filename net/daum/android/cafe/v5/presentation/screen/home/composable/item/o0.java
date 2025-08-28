package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import B.k;
import U7.a;
import U7.p;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.x;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.presentation.screen.composable.common.B;
import ud.c;

public abstract class o0 {
    public static final void HomeUnknownListItem(w w0, String s, boolean z, a a0, o o0, int v, int v1) {
        boolean z2;
        String s2;
        w w1;
        String s5;
        boolean z1;
        String s1;
        int v2;
        A.checkNotNullParameter(a0, "onAppUpdateClick");
        o o1 = ((s)o0).startRestartGroup(1739703422);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
            s1 = s;
        }
        else if((v & 0x30) == 0) {
            s1 = s;
            v2 |= (((s)o1).changed(s1) ? 0x20 : 16);
        }
        else {
            s1 = s;
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            z1 = z;
        }
        else if((v & 0x180) == 0) {
            z1 = z;
            v2 |= (((s)o1).changed(z1) ? 0x100 : 0x80);
        }
        else {
            z1 = z;
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            if((v1 & 2) != 0) {
                s1 = null;
            }
            if((v1 & 4) != 0) {
                z1 = true;
            }
            w w3 = SizeKt.fillMaxWidth$default(w2, 0.0f, 1, null);
            c c0 = c.INSTANCE;
            w w4 = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU(w3, c0.getColors(o1, 6).getBg2(o1, 0), k.RoundedCornerShape-0680j_4(16.0f)), 24.0f);
            d d0 = g.Companion;
            n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.spacedBy-D5KLDUw(10.0f, d0.getCenterVertically()), d0.getCenterHorizontally(), o1, 54);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            s s3 = (s)o1;
            androidx.compose.runtime.F f0 = s3.getCurrentCompositionLocalMap();
            w w5 = n.materializeModifier(s3, w4);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a1 = f1.getConstructor();
            if(s3.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s3.startReusableNode();
            if(s3.getInserting()) {
                s3.createNode(a1);
            }
            else {
                s3.useNode();
            }
            p p0 = z.e(f1, s3, n00, s3, f0);
            if(s3.getInserting() || !A.areEqual(s3.rememberedValue(), v3)) {
                z.w(v3, s3, v3, p0);
            }
            Updater.set-impl(s3, w5, f1.getSetModifier());
            if(s1 == null) {
                s3.startReplaceGroup(0x36A0E44);
                String s4 = Z.k.stringResource(Z0.HomeFragment_app_update_description, s3, 0);
                s3.endReplaceGroup();
                s5 = s4;
            }
            else {
                s3.startReplaceGroup(0x36A0CEF);
                s3.endReplaceGroup();
                s5 = s1;
            }
            k0 k00 = c0.getTypography(s3, 6).getBody3();
            TextKt.Text--4IGK_g(s5, null, c0.getColors(s3, 6).getType3(s3, 0), 0L, null, null, null, 0L, null, x.box-impl(x.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, null, k00, s3, 0, 0, 0xFDFA);
            if(z1) {
                s3.startReplaceGroup(0x69DB6D8F);
                t t0 = w.Companion;
                Object object0 = s3.rememberedValue();
                if((v2 & 0x1C00) == 0x800 || object0 == o.Companion.getEmpty()) {
                    object0 = new Fa.F(a0, 18);
                    s3.updateRememberedValue(object0);
                }
                w w6 = I.buttonClickable-Vn3bF5k$default(t0, null, null, ((a)object0), 3, null);
                n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getCenter(), false);
                int v4 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s3, 0);
                androidx.compose.runtime.F f2 = s3.getCurrentCompositionLocalMap();
                w w7 = n.materializeModifier(s3, w6);
                a a2 = f1.getConstructor();
                if(s3.getApplier() == null) {
                    androidx.compose.runtime.k.invalidApplier();
                }
                s3.startReusableNode();
                if(s3.getInserting()) {
                    s3.createNode(a2);
                }
                else {
                    s3.useNode();
                }
                p p1 = z.e(f1, s3, n01, s3, f2);
                if(s3.getInserting() || !A.areEqual(s3.rememberedValue(), v4)) {
                    z.w(v4, s3, v4, p1);
                }
                Updater.set-impl(s3, w7, f1.getSetModifier());
                String s6 = Z.k.stringResource(Z0.HomeFragment_go_app_store_description, s3, 0);
                k0 k01 = c0.getTypography(s3, 6).getBody3();
                TextKt.Text--4IGK_g(s6, null, c0.getColors(s3, 6).getTypeBlue(s3, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k01, s3, 0, 0, 0xFFFA);
                s3.endNode();
            }
            else {
                s3.startReplaceGroup(0x69C1FA5A);
            }
            s3.endReplaceGroup();
            s3.endNode();
            w1 = w2;
            z2 = z1;
            s2 = s1;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            s2 = s1;
            z2 = z1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new B(w1, s2, z2, a0, v, v1, 1));
        }
    }
}

