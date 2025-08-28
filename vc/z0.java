package Vc;

import Ad.b;
import Ca.g;
import Fa.W;
import U7.a;
import U7.p;
import U7.q;
import androidx.compose.animation.j0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.U2;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.BackgroundColor;
import net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.LoggedIn;
import net.daum.android.cafe.v5.presentation.model.home.HomeTopItem;
import net.daum.android.cafe.v5.presentation.screen.composable.common.S0;
import ud.c;

public abstract class z0 {
    public static final float a;
    public static final float b;
    public static final float c;

    static {
        z0.a = 206.0f;
        z0.b = 180.0f;
        z0.c = 26.0f;
    }

    public static final void HomeTopBar(U2 u20, o o0, int v) {
        A.checkNotNullParameter(u20, "scrollBehavior");
        o o1 = ((s)o0).startRestartGroup(0x1CCC1DFD);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(u20) ? 4 : 2) | v : v;
        if((v1 & 3) != 2 || !((s)o1).getSkipping()) {
            S0.CafeTopBar(null, u20, false, false, null, d.INSTANCE.getLambda$1815780490$app_prodRelease(), o1, v1 << 3 & 0x70 | 0x30C00, 21);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new b(u20, v, 3));
        }
    }

    public static final void HomeTopContent(HomeTopItem homeTopItem0, boolean z, boolean z1, a a0, o o0, int v) {
        long v3;
        A.checkNotNullParameter(homeTopItem0, "item");
        A.checkNotNullParameter(a0, "onLoginClick");
        o o1 = ((s)o0).startRestartGroup(0xE47E3C50);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(homeTopItem0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(z1) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v1 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w w0 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), z0.a);
            long v2 = z0.backgroundColor(homeTopItem0, z, o1, v1 & 0x7E);
            if(z) {
                ((s)o1).startReplaceGroup(584737400);
                v3 = c.INSTANCE.getColors(((s)o1), 6).getTypeOnlyWhite(((s)o1), 0);
            }
            else {
                ((s)o1).startReplaceGroup(0x22DA66F8);
                v3 = c.INSTANCE.getColors(((s)o1), 6).getTypeOnlyBlack(((s)o1), 0);
            }
            ((s)o1).endReplaceGroup();
            SurfaceKt.Surface-T9BRK9s(w0, null, v2, v3, 0.0f, 0.0f, null, androidx.compose.runtime.internal.b.rememberComposableLambda(-1870499093, true, new q0(homeTopItem0, z1, z, a0), o1, 54), o1, 0xC00006, 0x72);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new g(homeTopItem0, z, z1, a0, v));
        }
    }

    public static final void HomeTopLoggedIn(LoggedIn homeTopItem$LoggedIn0, boolean z, o o0, int v) {
        androidx.compose.runtime.internal.a a0;
        A.checkNotNullParameter(homeTopItem$LoggedIn0, "item");
        o o1 = ((s)o0).startRestartGroup(0xA913202A);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(homeTopItem$LoggedIn0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            w w0 = SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null);
            String s = homeTopItem$LoggedIn0.getBgAnimationUrl();
            if(s == null) {
                ((s)o1).startReplaceGroup(0x68AF8F6B);
                ((s)o1).endReplaceGroup();
                a0 = null;
            }
            else {
                ((s)o1).startReplaceGroup(0x68AF8F6C);
                a0 = androidx.compose.runtime.internal.b.rememberComposableLambda(0x93B3C889, true, new t0(s, z), ((s)o1), 54);
                ((s)o1).endReplaceGroup();
            }
            z0.a(w0, a0, androidx.compose.runtime.internal.b.rememberComposableLambda(0x9B1093C6, true, new u0(homeTopItem$LoggedIn0, 0), o1, 54), androidx.compose.runtime.internal.b.rememberComposableLambda(0x5DF968B4, true, new v0(homeTopItem$LoggedIn0, z, 0), o1, 54), null, o1, 0xD86, 16);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new w0(homeTopItem$LoggedIn0, z, v, 0));
        }
    }

    public static final void HomeTopLoggedOut(boolean z, boolean z1, a a0, o o0, int v) {
        A.checkNotNullParameter(a0, "onLoginClick");
        o o1 = ((s)o0).startRestartGroup(0xF246107A);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(z1) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            z0.a(SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null), null, d.INSTANCE.getLambda$-1012092650$app_prodRelease(), androidx.compose.runtime.internal.b.rememberComposableLambda(0xD53AB484, true, new p0(0, z1, z), o1, 54), androidx.compose.runtime.internal.b.rememberComposableLambda(970536203, true, new W(a0, 2), o1, 54), o1, 28038, 2);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new s0(z, z1, a0, v, 0));
        }
    }

    public static final void HomeTopUnknown(boolean z, boolean z1, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xB5646668);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(z1) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            z0.a(SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null), null, null, androidx.compose.runtime.internal.b.rememberComposableLambda(-1552463502, true, new p0(1, z1, z), o1, 54), null, o1, 0xC06, 22);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new x0(v, z, z1));
        }
    }

    public static final void a(w w0, p p0, q q0, androidx.compose.runtime.internal.a a0, p p1, o o0, int v, int v1) {
        p p3;
        q q1;
        p p2;
        o o1 = ((s)o0).startRestartGroup(0xB6C1165B);
        int v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v1 & 2) != 0) {
            v2 |= 0x30;
            p2 = p0;
        }
        else if((v & 0x30) == 0) {
            p2 = p0;
            v2 |= (((s)o1).changedInstance(p2) ? 0x20 : 16);
        }
        else {
            p2 = p0;
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            q1 = q0;
        }
        else if((v & 0x180) == 0) {
            q1 = q0;
            v2 |= (((s)o1).changedInstance(q1) ? 0x100 : 0x80);
        }
        else {
            q1 = q0;
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            p3 = p1;
        }
        else if((v & 0x6000) == 0) {
            p3 = p1;
            v2 |= (((s)o1).changedInstance(p3) ? 0x4000 : 0x2000);
        }
        else {
            p3 = p1;
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            if((v1 & 2) != 0) {
                p2 = null;
            }
            if((v1 & 4) != 0) {
                q1 = null;
            }
            if((v1 & 16) != 0) {
                p3 = null;
            }
            androidx.compose.ui.d d0 = androidx.compose.ui.g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getBottomStart(), false);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            s s0 = (s)o1;
            F f0 = s0.getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(s0, w0);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a1 = f1.getConstructor();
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
            p p4 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p4);
            }
            Updater.set-impl(s0, w1, f1.getSetModifier());
            if(p2 == null) {
                s0.startReplaceGroup(0xAE21AA81);
            }
            else {
                s0.startReplaceGroup(0xAEA7479D);
                p2.invoke(s0, ((int)(v2 >> 3 & 14)));
            }
            s0.endReplaceGroup();
            w w2 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(w.Companion, 18.0f, 0.0f, 18.0f, z0.c, 2, null), 0.0f, 1, null), 80.0f);
            n0 n01 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getSpaceBetween(), d0.getCenterVertically(), s0, 54);
            int v4 = k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(s0, w2);
            a a2 = f1.getConstructor();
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
            p p5 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p5);
            }
            Updater.set-impl(s0, w3, f1.getSetModifier());
            c c0 = c.INSTANCE;
            TextKt.ProvideTextStyle(ud.k.nonScaledSp(c0.getTypography(s0, 6).getBody1(), false, s0, 0, 1), androidx.compose.runtime.internal.b.rememberComposableLambda(0x4760BA76, true, new A9.c(q1, 1, Y0.INSTANCE, a0), s0, 54), s0, 0x30);
            if(p3 == null) {
                s0.startReplaceGroup(-678704259);
            }
            else {
                s0.startReplaceGroup(0xD81CFA4F);
                TextKt.ProvideTextStyle(ud.k.nonScaledSp(c0.getTypography(s0, 6).getBody2(), false, s0, 0, 1), p3, s0, v2 >> 9 & 0x70);
            }
            s0.endReplaceGroup();
            boolean z = !j0.B(s0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new r0(w0, p2, q1, a0, p3, v, v1));
        }
    }

    public static final long backgroundColor(HomeTopItem homeTopItem0, boolean z, o o0, int v) {
        A.checkNotNullParameter(homeTopItem0, "<this>");
        if(homeTopItem0 instanceof LoggedIn) {
            ((s)o0).startReplaceGroup(0x7BF530AF);
            ((s)o0).endReplaceGroup();
            BackgroundColor homeTopItem$BackgroundColor0 = ((LoggedIn)homeTopItem0).getBgColor();
            return z ? e0.Color(homeTopItem$BackgroundColor0.getDark()) : e0.Color(homeTopItem$BackgroundColor0.getLight());
        }
        ((s)o0).startReplaceGroup(0x7BF53BFE);
        long v1 = c.INSTANCE.getColors(((s)o0), 6).getBgHomeTop(((s)o0), 0);
        ((s)o0).endReplaceGroup();
        return v1;
    }

    public static final float getDefaultTopContentHeight() {
        return z0.a;
    }

    public static final float getDefaultTopContentPadding() {
        return z0.c;
    }

    public static final float getDefaultTopExpendedHeight() {
        return z0.b;
    }
}

