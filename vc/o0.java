package Vc;

import U7.a;
import U7.l;
import U7.p;
import android.content.Context;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.M0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.v5.presentation.screen.composable.common.CafeTooltipPopupKt;
import net.daum.android.cafe.v5.presentation.screen.composable.common.O;
import net.daum.android.cafe.v5.presentation.screen.composable.common.TooltipAlignment;
import net.daum.android.cafe.v5.presentation.screen.composable.common.e0;
import ud.c;

public abstract class o0 {
    public static final void HomeDebugDropdownMenu(boolean z, a a0, l l0, o o0, int v) {
        A.checkNotNullParameter(a0, "onDismissRequest");
        A.checkNotNullParameter(l0, "onMenuAction");
        o o1 = ((s)o0).startRestartGroup(-1470970092);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            O.CafeDropdownMenu-vd7gRls(null, z, 0.0f, a0, 0L, null, c.INSTANCE.getColors(o1, 6).getBg1White(o1, 0), b.rememberComposableLambda(-1497065595, true, new S(l0, 2), o1, 54), o1, v1 << 3 & 0x70 | 0xC00000 | v1 << 6 & 0x1C00, 53);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new i0(z, a0, l0, v, 0));
        }
    }

    public static final void HomeDebugMenu(l l0, o o0, int v) {
        A.checkNotNullParameter(l0, "onNavigationAction");
        o o1 = ((s)o0).startRestartGroup(-2055284933);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(l0) ? 4 : 2) | v : v;
        if((v1 & 3) != 2 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            Object object0 = s0.rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                s0.updateRememberedValue(object0);
            }
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v2 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w0 = androidx.compose.ui.n.materializeModifier(s0, w.Companion);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                z.w(v2, s0, v2, p0);
            }
            Updater.set-impl(s0, w0, f1.getSetModifier());
            Painter painter0 = Z.g.painterResource(S0.ic_nav_44_hamburger, s0, 0);
            String s1 = Z.k.stringResource(Z0.NavigationBar_string_button_menu, s0, 0);
            Object object1 = s0.rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = new l0(((D0)object0), 0);
                s0.updateRememberedValue(object1);
            }
            net.daum.android.cafe.v5.presentation.screen.composable.common.o0.CafeNavigationIconButton-sTxsimY(null, painter0, s1, false, 0L, 0L, 0L, false, ((a)object1), s0, 0x6000000, 0xF9);
            boolean z = ((Boolean)((D0)object0).getValue()).booleanValue();
            Object object2 = s0.rememberedValue();
            if(object2 == n0.getEmpty()) {
                object2 = new l0(((D0)object0), 1);
                s0.updateRememberedValue(object2);
            }
            Object object3 = s0.rememberedValue();
            if((v1 & 14) == 4 || object3 == n0.getEmpty()) {
                object3 = new m0(l0, 0);
                s0.updateRememberedValue(object3);
            }
            o0.HomeDebugDropdownMenu(z, ((a)object2), ((l)object3), s0, 0x30);
            s0.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U(v, 1, l0));
        }
    }

    public static final void HomeNavigationBar(boolean z, boolean z1, boolean z2, boolean z3, l l0, o o0, int v, int v1) {
        boolean z4;
        long v4;
        boolean z5;
        A.checkNotNullParameter(l0, "onNavigationAction");
        o o1 = ((s)o0).startRestartGroup(0xA55BADF8);
        int v2 = (v & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(z1) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(z2) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= ((v1 & 8) != 0 || !((s)o1).changed(z3) ? 0x400 : 0x800);
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x4000 : 0x2000);
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                z5 = (v1 & 8) == 0 ? z3 : net.daum.android.cafe.util.setting.a.INSTANCE.isDevOrInhouse();
            }
            else {
                ((s)o1).skipToGroupEnd();
                z5 = z3;
            }
            ((s)o1).endDefaults();
            boolean z6 = ((Boolean)((s)o1).consume(M0.getLocalInspectionMode())).booleanValue();
            Object object0 = ((s)o1).consume(TiaraSectionKt.getLocalTiaraSection());
            Object object1 = ((s)o1).rememberedValue();
            if(object1 == o.Companion.getEmpty()) {
                object1 = Boolean.valueOf(z5 && (z6 || net.daum.android.cafe.util.setting.l.isDev()));
                ((s)o1).updateRememberedValue(object1);
            }
            boolean z7 = ((Boolean)object1).booleanValue();
            c c0 = c.INSTANCE;
            long v3 = c0.getColors(((s)o1), 6).getTransparent(((s)o1), 0);
            if(z) {
                ((s)o1).startReplaceGroup(1223076837);
                v4 = c0.getColors(((s)o1), 6).getIcOnlyWhite(((s)o1), 0);
            }
            else {
                ((s)o1).startReplaceGroup(0x48E6B025);
                v4 = c0.getColors(((s)o1), 6).getIcOnlyBlack(((s)o1), 0);
            }
            ((s)o1).endReplaceGroup();
            net.daum.android.cafe.v5.presentation.screen.composable.common.o0.CafeNavigationBar-zij-EGk(v3, v4, e0.INSTANCE.contentPadding-ixp7dh8(18.0f, 0.0f, ((s)o1), 390, 2), false, false, true, false, 0.0f, Vc.c.INSTANCE.getLambda$-1053466913$app_prodRelease(), b.rememberComposableLambda(-291585602, true, new h0(z7, l0, ((net.daum.android.cafe.external.tiara.n)object0), z1, z2), ((s)o1), 54), Vc.c.INSTANCE.getLambda$-1332278808$app_prodRelease(), ((s)o1), 0x36030000, 6, 0xD8);
            z4 = z5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            z4 = z3;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new k0(z, z1, z2, z4, l0, v, v1));
        }
    }

    public static final void HomeTrendTooltipPopup(boolean z, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xAB7EFA9E);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        if((v1 & 3) != 2 || !((s)o1).getSkipping()) {
            Context context0 = (Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            TooltipAlignment tooltipAlignment0 = TooltipAlignment.BottomCenter;
            Object object0 = ((s)o1).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = new Ca.c(6);
                ((s)o1).updateRememberedValue(object0);
            }
            CafeTooltipPopupKt.CafeAnimatedTooltipPopup-4kj-_NE(z, null, null, 0L, tooltipAlignment0, ((a)object0), b.rememberComposableLambda(0x14E0B99A, true, new j0(context0, 1), ((s)o1), 54), ((s)o1), v1 & 14 | 0x1B6000, 14);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Vc.n0(z, v, 0));
        }
    }
}

