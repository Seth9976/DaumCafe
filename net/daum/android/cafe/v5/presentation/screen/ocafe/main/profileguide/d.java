package net.daum.android.cafe.v5.presentation.screen.ocafe.main.profileguide;

import Fa.v;
import U7.a;
import U7.p;
import Va.i;
import android.content.Context;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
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
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.presentation.screen.composable.common.D;
import net.daum.android.cafe.v5.presentation.screen.composable.common.m;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.e0;
import net.daum.android.cafe.v5.presentation.screen.home.create.h;
import ud.c;

public abstract class d {
    public static final void OcafeProfileGuideScreen(a a0, a a1, a a2, o o0, int v) {
        A.checkNotNullParameter(a0, "onGuideClick");
        A.checkNotNullParameter(a1, "onLaterClick");
        A.checkNotNullParameter(a2, "onCreateClick");
        o o1 = ((s)o0).startRestartGroup(0xAF6AA069);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a1) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(a2) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            Context context0 = (Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            m.CafeBottomSheetScaffold(null, b.rememberComposableLambda(12391290, true, new i(a0, 5), ((s)o1), 54), b.rememberComposableLambda(1194624025, true, new v(context0, 8, a1, a2), ((s)o1), 54), ((s)o1), 0x1B0, 1);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new h(a0, v, 1, a1, a2));
        }
    }

    public static final void a(w w0, a a0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x90351E51);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            w w1 = I.buttonClickable-Vn3bF5k$default(PaddingKt.padding-3ABfNKs(w0, 16.0f), null, null, a0, 3, null);
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getTop(), o1, 0);
            int v2 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(((s)o1), w1);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a1 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a1);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p0);
            }
            Updater.set-impl(((s)o2), w2, f1.getSetModifier());
            ImageKt.Image(Z.g.painterResource(S0.ic_16_info, ((s)o1), 0), "", PaddingKt.padding-qDBjuR0$default(w.Companion, 0.0f, 2.0f, 4.0f, 0.0f, 9, null), null, null, 0.0f, null, ((s)o1), 0x1B0, 120);
            TextKt.Text--4IGK_g(Z.k.stringResource(Z0.OcafeProfileCreateGuideBottomSheetDialog_guide_profile, ((s)o1), 0), null, c.INSTANCE.getColors(((s)o1), 6).getTypeOnlyWhite(((s)o1), 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ud.k.bold$default(c.INSTANCE.getTypography(((s)o1), 6).getBody5(), false, 1, null), ((s)o1), 0, 0, 0xFFFA);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new e0(w0, a0, v, 1));
        }
    }

    public static final void b(String s, long v, long v1, a a0, o o0, int v2) {
        o o1 = ((s)o0).startRestartGroup(471503495);
        int v3 = (v2 & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v3 |= (((s)o1).changed(v1) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v3 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            D.CafeTextButton-QPuc2h0(null, s, null, false, B.k.RoundedCornerShape-0680j_4(50.0f), androidx.compose.foundation.s.BorderStroke-cXLIe8U(0.5f, c.INSTANCE.getColors(o1, 6).getBtnLineGrey(o1, 0)), v, v1, PaddingKt.PaddingValues-YgX7TsA(25.0f, 14.0f), c.INSTANCE.getTypography(o1, 6).getBody2(), a0, o1, v3 << 3 & 0x70 | 0x6000000 | 0x380000 & v3 << 15 | v3 << 15 & 0x1C00000, v3 >> 9 & 14, 13);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.ocafe.main.profileguide.c(s, v, v1, a0, v2));
        }
    }
}

