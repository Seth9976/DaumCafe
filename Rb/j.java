package rb;

import Fa.G;
import U7.a;
import U7.l;
import U7.p;
import Vc.W;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.webbrowser.o;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.presentation.screen.composable.common.w;
import ud.c;

public abstract class j {
    public static final void WebBrowserBottomTabBar(o o0, l l0, androidx.compose.runtime.o o1, int v) {
        A.checkNotNullParameter(o0, "tabBarState");
        A.checkNotNullParameter(l0, "onTabBarAction");
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0x9DD70CFF);
        int v1 = (v & 6) == 0 ? (((s)o2).changed(o0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o2).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o2).getSkipping()) {
            w.CafeBottomTabBar(b.rememberComposableLambda(-701303430, true, new W(14, o0, l0), o2, 54), o2, 6);
        }
        else {
            ((s)o2).skipToGroupEnd();
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new h(o0, l0, v, 1));
        }
    }

    public static final void a(o o0, l l0, androidx.compose.runtime.o o1, int v) {
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0xC2EB0F39);
        int v1 = (v & 6) == 0 ? (((s)o2).changed(o0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o2).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o2).getSkipping()) {
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(16.0f), g.Companion.getTop(), o2, 6);
            boolean z = false;
            int v2 = k.getCurrentCompositeKeyHash(o2, 0);
            F f0 = ((s)o2).getCurrentCompositionLocalMap();
            androidx.compose.ui.w w0 = n.materializeModifier(((s)o2), androidx.compose.ui.w.Companion);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o2).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o2).startReusableNode();
            if(((s)o2).getInserting()) {
                ((s)o2).createNode(a0);
            }
            else {
                ((s)o2).useNode();
            }
            androidx.compose.runtime.o o3 = Updater.constructor-impl(((s)o2));
            p p0 = z.e(f1, o3, n00, o3, f0);
            if(((s)o3).getInserting() || !A.areEqual(((s)o3).rememberedValue(), v2)) {
                z.w(v2, ((s)o3), v2, p0);
            }
            Updater.set-impl(((s)o3), w0, f1.getSetModifier());
            Painter painter0 = Z.g.painterResource(S0.ic_nav_44_arrow_back, ((s)o2), 0);
            boolean z1 = o0.getBackButtonEnabled();
            Object object0 = ((s)o2).rememberedValue();
            if((v1 & 0x70) == 0x20 || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object0 = new net.daum.android.cafe.v5.presentation.screen.otable.search.composable.z(l0, 19);
                ((s)o2).updateRememberedValue(object0);
            }
            w.CafeBottomIconButton-nBX6wN0(null, painter0, z1, "", 0L, 0L, ((a)object0), ((s)o2), 0xC00, 49);
            Painter painter1 = Z.g.painterResource(S0.ic_nav_44_arrow_forward, ((s)o2), 0);
            boolean z2 = o0.getForwardButtonEnabled();
            Object object1 = ((s)o2).rememberedValue();
            if((v1 & 0x70) == 0x20 || object1 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object1 = new net.daum.android.cafe.v5.presentation.screen.otable.search.composable.z(l0, 20);
                ((s)o2).updateRememberedValue(object1);
            }
            w.CafeBottomIconButton-nBX6wN0(null, painter1, z2, "", 0L, 0L, ((a)object1), ((s)o2), 0xC00, 49);
            Painter painter2 = Z.g.painterResource(S0.ic_nav_44_refresh, ((s)o2), 0);
            Object object2 = ((s)o2).rememberedValue();
            if((v1 & 0x70) == 0x20 || object2 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object2 = new net.daum.android.cafe.v5.presentation.screen.otable.search.composable.z(l0, 21);
                ((s)o2).updateRememberedValue(object2);
            }
            w.CafeBottomIconButton-nBX6wN0(null, painter2, false, "", 0L, 0L, ((a)object2), ((s)o2), 0xC00, 53);
            Painter painter3 = Z.g.painterResource(S0.ic_nav_44_share, ((s)o2), 0);
            if((v1 & 0x70) == 0x20) {
                z = true;
            }
            Object object3 = ((s)o2).rememberedValue();
            if(z || object3 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object3 = new net.daum.android.cafe.v5.presentation.screen.otable.search.composable.z(l0, 22);
                ((s)o2).updateRememberedValue(object3);
            }
            w.CafeBottomIconButton-nBX6wN0(null, painter3, false, "", 0L, 0L, ((a)object3), ((s)o2), 0xC00, 53);
            ((s)o2).endNode();
        }
        else {
            ((s)o2).skipToGroupEnd();
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new h(o0, l0, v, 0));
        }
    }

    public static final void b(a a0, androidx.compose.runtime.o o0, int v) {
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(0x724603D7);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            t t0 = androidx.compose.ui.w.Companion;
            androidx.compose.ui.w w0 = I.buttonClickable-Vn3bF5k$default(t0, null, null, a0, 3, null);
            c c0 = c.INSTANCE;
            androidx.compose.ui.w w1 = BackgroundKt.background-bw27NRU(w0, c0.getColors(o1, 6).getBtnRed(o1, 0), B.k.RoundedCornerShape-0680j_4(2.0f));
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v1 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            androidx.compose.ui.w w2 = n.materializeModifier(((s)o1), w1);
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
            androidx.compose.runtime.o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v1)) {
                z.w(v1, ((s)o2), v1, p0);
            }
            Updater.set-impl(((s)o2), w2, f1.getSetModifier());
            androidx.compose.ui.w w3 = PaddingKt.padding-VpY3zN4(t0, 12.0f, 5.0f);
            TextKt.Text--4IGK_g(Z.k.stringResource(Z0.close, ((s)o1), 0), w3, c0.getColors(((s)o1), 6).getTypeOnlyWhite(((s)o1), 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c0.getTypography(((s)o1), 6).getBody5(), ((s)o1), 0x30, 0, 0xFFF8);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new G(a0, v, 5));
        }
    }

    public static final void c(String s, boolean z, a a0, androidx.compose.runtime.o o0, int v) {
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(0x7F3DB949);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            t t0 = androidx.compose.ui.w.Companion;
            androidx.compose.ui.w w0 = I.buttonSelectable-Vn3bF5k$default(t0, z, null, a0, 2, null);
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(5.0f), g.Companion.getCenterVertically(), o1, 54);
            int v2 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            androidx.compose.ui.w w1 = n.materializeModifier(((s)o1), w0);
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
            androidx.compose.runtime.o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p0);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            androidx.compose.ui.w w2 = SizeKt.size-3ABfNKs(t0, 24.0f);
            ImageKt.Image(Z.g.painterResource((z ? S0.ico_24_check_on : S0.ico_24_check_off), ((s)o1), 0), "", w2, null, null, 0.0f, null, ((s)o1), 0x1B0, 120);
            TextKt.Text--4IGK_g(s, null, c.INSTANCE.getColors(((s)o1), 6).getType1(((s)o1), 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c.INSTANCE.getTypography(((s)o1), 6).getBody4(), ((s)o1), v1 & 14, 0, 0xFFFA);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Vc.g(s, z, a0, v, 6));
        }
    }
}

