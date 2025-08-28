package net.daum.android.cafe.v5.presentation.screen.composable.common;

import Fa.f;
import U7.a;
import U7.q;
import Vc.k;
import Z.h;
import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.material3.J0;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.n;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.m1;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.k0;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.domain.feature.d;
import ud.c;
import ud.i;

public abstract class w {
    public static final void CafeBottomBar(q q0, o o0, int v) {
        A.checkNotNullParameter(q0, "content");
        o o1 = ((s)o0).startRestartGroup(0xD68DA612);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(q0) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            w.a(c.INSTANCE.getColors(o1, 6).getBtnWhite(o1, 0), c.INSTANCE.getColors(o1, 6).getType1(o1, 0), 0.0f, false, b.rememberComposableLambda(0x988CCDF8, true, new p(q0, 0), o1, 54), o1, 0x6C00, 4);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new k(q0, v, 1));
        }
    }

    public static final void CafeBottomIconButton-nBX6wN0(androidx.compose.ui.w w0, Painter painter0, boolean z, String s, long v, long v1, a a0, o o0, int v2, int v3) {
        long v8;
        long v7;
        boolean z2;
        androidx.compose.ui.w w1;
        androidx.compose.ui.w w2;
        long v10;
        boolean z3;
        long v9;
        int v6;
        long v5;
        boolean z1;
        int v4;
        A.checkNotNullParameter(painter0, "painter");
        A.checkNotNullParameter(a0, "onClick");
        o o1 = ((s)o0).startRestartGroup(0xA7F642B5);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v2 & 0x30) == 0) {
            v4 |= (((s)o1).changedInstance(painter0) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
            z1 = z;
        }
        else if((v2 & 0x180) == 0) {
            z1 = z;
            v4 |= (((s)o1).changed(z1) ? 0x100 : 0x80);
        }
        else {
            z1 = z;
        }
        if((v2 & 0xC00) == 0) {
            v4 |= (((s)o1).changed(s) ? 0x800 : 0x400);
        }
        if((v2 & 0x6000) == 0) {
            if((v3 & 16) == 0) {
                v5 = v;
                v6 = ((s)o1).changed(v5) ? 0x4000 : 0x2000;
            }
            else {
                v5 = v;
                v6 = 0x2000;
            }
            v4 |= v6;
        }
        else {
            v5 = v;
        }
        if((0x30000 & v2) == 0) {
            v4 |= ((v3 & 0x20) != 0 || !((s)o1).changed(v1) ? 0x10000 : 0x20000);
        }
        if((0x180000 & v2) == 0) {
            v4 |= (((s)o1).changedInstance(a0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v4) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                androidx.compose.ui.w w3 = (v3 & 1) == 0 ? w0 : androidx.compose.ui.w.Companion;
                if((v3 & 4) != 0) {
                    z1 = true;
                }
                if((v3 & 16) != 0) {
                    v5 = c.INSTANCE.getColors(((s)o1), 6).getIc1(((s)o1), 0);
                    v4 &= 0xFFFF1FFF;
                }
                if((v3 & 0x20) == 0) {
                    w2 = w3;
                label_70:
                    z3 = z1;
                    v10 = v5;
                    v9 = v1;
                }
                else {
                    v4 &= 0xFFF8FFFF;
                    w2 = w3;
                    v9 = c.INSTANCE.getColors(((s)o1), 6).getIcDisable(((s)o1), 0);
                    z3 = z1;
                    v10 = v5;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v3 & 16) != 0) {
                    v4 &= 0xFFFF1FFF;
                }
                if((v3 & 0x20) != 0) {
                    v4 &= 0xFFF8FFFF;
                }
                w2 = w0;
                goto label_70;
            }
            ((s)o1).endDefaults();
            D.CafeIconButton(w2, painter0, z3, s, J0.INSTANCE.iconButtonColors-ro_MJ88(0L, v10, 0L, v9, ((s)o1), v4 >> 9 & 0x70 | v4 >> 6 & 0x1C00 | J0.$stable << 12, 5), a0, ((s)o1), v4 & 0x1FFE | v4 >> 3 & 0x70000, 0);
            w1 = w2;
            z2 = z3;
            v7 = v10;
            v8 = v9;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            z2 = z1;
            v7 = v5;
            v8 = v1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new u(w1, painter0, z2, s, v7, v8, a0, v2, v3));
        }
    }

    public static final void CafeBottomIconTextButton(X0 x00, androidx.compose.ui.w w0, Painter painter0, String s, boolean z, a a0, o o0, int v, int v1) {
        boolean z1;
        androidx.compose.ui.w w1;
        A.checkNotNullParameter(x00, "<this>");
        A.checkNotNullParameter(painter0, "painter");
        A.checkNotNullParameter(s, "text");
        A.checkNotNullParameter(a0, "onClick");
        o o1 = ((s)o0).startRestartGroup(1708985510);
        int v2 = (v & 6) == 0 ? (((s)o1).changed(x00) ? 4 : 2) | v : v;
        if((v1 & 1) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(painter0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x800 : 0x400);
        }
        if((v1 & 8) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            androidx.compose.ui.w w2 = (v1 & 1) == 0 ? w0 : androidx.compose.ui.w.Companion;
            boolean z2 = (v1 & 8) == 0 ? z : true;
            w.CafeBottomTabBarButton(x00, w2, z2, null, null, null, a0, b.rememberComposableLambda(0x4F0EA073, true, new g(painter0, s, 1), o1, 54), o1, v2 & 14 | 0xC00000 | v2 & 0x70 | v2 >> 6 & 0x380 | v2 << 3 & 0x380000, 28);
            w1 = w2;
            z1 = z2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            z1 = z;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new t(x00, w1, painter0, s, z1, a0, v, v1));
        }
    }

    public static final void CafeBottomTabBar(q q0, o o0, int v) {
        A.checkNotNullParameter(q0, "content");
        o o1 = ((s)o0).startRestartGroup(-893765605);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(q0) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            w.a(0L, 0L, 0.0f, false, b.rememberComposableLambda(0x667E3E75, true, new p(q0, 1), o1, 54), o1, 0x6000, 15);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new k(q0, v, 2));
        }
    }

    public static final void CafeBottomTabBar(d d0, a a0, q q0, o o0, int v) {
        A.checkNotNullParameter(d0, "mainTabBarState");
        A.checkNotNullParameter(a0, "onQuickClick");
        A.checkNotNullParameter(q0, "subContent");
        o o1 = ((s)o0).startRestartGroup(0xD3649DA1);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(d0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(q0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w.a(0L, 0L, 0.0f, false, b.rememberComposableLambda(0x8F0D077B, true, new v(0, d0, ((Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext())), a0, q0), ((s)o1), 54), ((s)o1), 0x6000, 15);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new V8.a(d0, a0, q0, v));
        }
    }

    public static final void CafeBottomTabBarButton(X0 x00, androidx.compose.ui.w w0, boolean z, n n0, O0 o00, k0 k00, a a0, q q0, o o0, int v, int v1) {
        k0 k01;
        O0 o02;
        n n2;
        boolean z2;
        androidx.compose.ui.w w1;
        androidx.compose.ui.w w2;
        O0 o03;
        n n3;
        boolean z3;
        O0 o01;
        int v3;
        n n1;
        boolean z1;
        A.checkNotNullParameter(x00, "<this>");
        A.checkNotNullParameter(a0, "onClick");
        A.checkNotNullParameter(q0, "content");
        o o1 = ((s)o0).startRestartGroup(1515504311);
        int v2 = (v & 6) == 0 ? (((s)o1).changed(x00) ? 4 : 2) | v : v;
        if((v1 & 1) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v1 & 2) != 0) {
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
            if((v1 & 4) == 0) {
                n1 = n0;
                v3 = ((s)o1).changed(n1) ? 0x800 : 0x400;
            }
            else {
                n1 = n0;
                v3 = 0x400;
            }
            v2 |= v3;
        }
        else {
            n1 = n0;
        }
        if((v1 & 8) != 0) {
            v2 |= 0x6000;
            o01 = o00;
        }
        else if((v & 0x6000) == 0) {
            o01 = o00;
            v2 |= (((s)o1).changed(o01) ? 0x4000 : 0x2000);
        }
        else {
            o01 = o00;
        }
        if((0x30000 & v) == 0) {
            v2 |= ((v1 & 16) != 0 || !((s)o1).changed(k00) ? 0x10000 : 0x20000);
        }
        if((0x180000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v2) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                androidx.compose.ui.w w3 = (v1 & 1) == 0 ? w0 : androidx.compose.ui.w.Companion;
                if((v1 & 2) != 0) {
                    z1 = true;
                }
                if((v1 & 4) != 0) {
                    v2 &= 0xFFFFE3FF;
                    n1 = net.daum.android.cafe.v5.presentation.screen.composable.common.n.INSTANCE.buttonColors-ro_MJ88(0L, 0L, 0L, 0L, ((s)o1), 0x6000, 15);
                }
                if((v1 & 8) != 0) {
                    o01 = PaddingKt.PaddingValues-0680j_4(0.0f);
                }
                if((v1 & 16) == 0) {
                    w2 = w3;
                label_84:
                    z3 = z1;
                    n3 = n1;
                    o03 = o01;
                    k01 = k00;
                }
                else {
                    v2 &= 0xFFF8FFFF;
                    w2 = w3;
                    k01 = (k0)((s)o1).consume(TextKt.getLocalTextStyle());
                    z3 = z1;
                    n3 = n1;
                    o03 = o01;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 4) != 0) {
                    v2 &= 0xFFFFE3FF;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                w2 = w0;
                goto label_84;
            }
            ((s)o1).endDefaults();
            D.CafeButton-Fsagccs(SizeKt.fillMaxHeight$default(X0.weight$default(x00, w2, 1.0f, false, 2, null), 0.0f, 1, null), z3, m1.getRectangleShape(), null, 0.0f, n3, o03, k01, a0, q0, ((s)o1), v2 >> 3 & 0x70 | 0x180 | 0x70000 & v2 << 6 | 0x380000 & v2 << 6 | 0x1C00000 & v2 << 6 | 0xE000000 & v2 << 6 | v2 << 6 & 0x70000000, 24);
            w1 = w2;
            z2 = z3;
            n2 = n3;
            o02 = o03;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            z2 = z1;
            n2 = n1;
            o02 = o01;
            k01 = k00;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new bd.c(x00, w1, z2, n2, o02, k01, a0, q0, v, v1));
        }
    }

    public static final void CafeBottomTabBarPreview(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xC7CEB39F);
        if(v != 0 || !((s)o1).getSkipping()) {
            i.CafeTheme(false, false, U0.INSTANCE.getLambda$1733270814$app_prodRelease(), o1, 0x180, 3);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new f(v, 7));
        }
    }

    public static final void CafeBottomTextButton(X0 x00, androidx.compose.ui.w w0, String s, boolean z, n n0, O0 o00, k0 k00, a a0, o o0, int v, int v1) {
        k0 k01;
        O0 o02;
        n n2;
        boolean z2;
        androidx.compose.ui.w w1;
        androidx.compose.ui.w w2;
        O0 o03;
        n n3;
        boolean z3;
        k0 k02;
        O0 o01;
        int v3;
        n n1;
        boolean z1;
        A.checkNotNullParameter(x00, "<this>");
        A.checkNotNullParameter(s, "text");
        A.checkNotNullParameter(a0, "onClick");
        o o1 = ((s)o0).startRestartGroup(0xB3B26B21);
        int v2 = (v & 6) == 0 ? (((s)o1).changed(x00) ? 4 : 2) | v : v;
        if((v1 & 1) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x100 : 0x80);
        }
        if((v1 & 4) != 0) {
            v2 |= 0xC00;
            z1 = z;
        }
        else if((v & 0xC00) == 0) {
            z1 = z;
            v2 |= (((s)o1).changed(z1) ? 0x800 : 0x400);
        }
        else {
            z1 = z;
        }
        if((v & 0x6000) == 0) {
            if((v1 & 8) == 0) {
                n1 = n0;
                v3 = ((s)o1).changed(n1) ? 0x4000 : 0x2000;
            }
            else {
                n1 = n0;
                v3 = 0x2000;
            }
            v2 |= v3;
        }
        else {
            n1 = n0;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x30000;
            o01 = o00;
        }
        else if((0x30000 & v) == 0) {
            o01 = o00;
            v2 |= (((s)o1).changed(o01) ? 0x20000 : 0x10000);
        }
        else {
            o01 = o00;
        }
        if((0x180000 & v) == 0) {
            v2 |= ((v1 & 0x20) != 0 || !((s)o1).changed(k00) ? 0x80000 : 0x100000);
        }
        if((v & 0xC00000) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v2) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                androidx.compose.ui.w w3 = (v1 & 1) == 0 ? w0 : androidx.compose.ui.w.Companion;
                if((v1 & 4) != 0) {
                    z1 = true;
                }
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFF1FFF;
                    n1 = net.daum.android.cafe.v5.presentation.screen.composable.common.n.INSTANCE.buttonColors-ro_MJ88(0L, 0L, 0L, 0L, ((s)o1), 0x6000, 15);
                }
                if((v1 & 16) != 0) {
                    o01 = PaddingKt.PaddingValues-0680j_4(0.0f);
                }
                if((v1 & 0x20) == 0) {
                    w2 = w3;
                label_84:
                    z3 = z1;
                    n3 = n1;
                    o03 = o01;
                    k02 = k00;
                }
                else {
                    v2 &= 0xFFC7FFFF;
                    w2 = w3;
                    k02 = (k0)((s)o1).consume(TextKt.getLocalTextStyle());
                    z3 = z1;
                    n3 = n1;
                    o03 = o01;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                w2 = w0;
                goto label_84;
            }
            ((s)o1).endDefaults();
            w.CafeBottomTabBarButton(x00, w2, z3, n3, o03, k02, a0, b.rememberComposableLambda(0x1963C7F4, true, new net.daum.android.cafe.v5.presentation.screen.composable.common.q(s, 0), ((s)o1), 54), ((s)o1), v2 & 14 | 0xC00000 | v2 & 0x70 | v2 >> 3 & 0x380 | v2 >> 3 & 0x1C00 | 0xE000 & v2 >> 3 | 0x70000 & v2 >> 3 | v2 >> 3 & 0x380000, 0);
            w1 = w2;
            z2 = z3;
            n2 = n3;
            o02 = o03;
            k01 = k02;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            z2 = z1;
            n2 = n1;
            o02 = o01;
            k01 = k00;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new bd.c(x00, w1, s, z2, n2, o02, k01, a0, v, v1));
        }
    }

    public static final void a(long v, long v1, float f, boolean z, androidx.compose.runtime.internal.a a0, o o0, int v2, int v3) {
        boolean z1;
        long v11;
        long v10;
        float f1;
        int v12;
        boolean z2;
        int v8;
        long v7;
        int v6;
        int v5;
        long v4;
        o o1 = ((s)o0).startRestartGroup(0x6F8044E9);
        if((v2 & 6) == 0) {
            if((v3 & 1) == 0) {
                v4 = v;
                v5 = ((s)o1).changed(v4) ? 4 : 2;
            }
            else {
                v4 = v;
                v5 = 2;
            }
            v6 = v5 | v2;
        }
        else {
            v4 = v;
            v6 = v2;
        }
        if((v2 & 0x30) == 0) {
            if((v3 & 2) == 0) {
                v7 = v1;
                v8 = ((s)o1).changed(v7) ? 0x20 : 16;
            }
            else {
                v7 = v1;
                v8 = 16;
            }
            v6 |= v8;
        }
        else {
            v7 = v1;
        }
        int v9 = v6 | 0x180;
        if((v3 & 8) != 0) {
            v9 = v6 | 0xD80;
        }
        else if((v2 & 0xC00) == 0) {
            v9 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v2 & 0x6000) == 0) {
            v9 |= (((s)o1).changedInstance(a0) ? 0x4000 : 0x2000);
        }
        if((v9 & 9363) != 9362 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v3 & 1) != 0) {
                    v4 = c.INSTANCE.getColors(((s)o1), 6).getTabbarSubBg(((s)o1), 0);
                    v9 &= -15;
                }
                if((v3 & 2) != 0) {
                    v7 = c.INSTANCE.getColors(((s)o1), 6).getType1(((s)o1), 0);
                    v9 &= 0xFFFFFF8F;
                }
                z2 = (v3 & 8) == 0 ? z : true;
                v12 = v9;
                f1 = net.daum.android.cafe.v5.presentation.screen.composable.common.o.INSTANCE.getElevation-D9Ej5fM();
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v3 & 1) != 0) {
                    v9 &= -15;
                }
                if((v3 & 2) != 0) {
                    v9 &= 0xFFFFFF8F;
                }
                z2 = z;
                v12 = v9;
                f1 = f;
            }
            ((s)o1).endDefaults();
            Ca.a a1 = new Ca.a(24);
            SurfaceKt.Surface-T9BRK9s(I.conditional(androidx.compose.ui.w.Companion, z2, a1, ((s)o1), 6 | v12 >> 6 & 0x70), null, v4, v7, 0.0f, f1, null, a0, ((s)o1), v12 << 6 & 0x1F80 | 0x70000 & v12 << 9 | v12 << 9 & 0x1C00000, 82);
            v10 = v4;
            v11 = v7;
            z1 = z2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            f1 = f;
            v10 = v4;
            v11 = v7;
            z1 = z;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new r(v10, v11, f1, z1, a0, v2, v3));
        }
    }

    public static final void b(O0 o00, q q0, o o0, int v, int v1) {
        o o1 = ((s)o0).startRestartGroup(0x4AFFECA6);
        int v2 = (v & 6) == 0 ? ((v1 & 1) != 0 || !((s)o1).changed(o00) ? 2 : 4) | v : v;
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20 : 16);
        }
        if((v2 & 19) != 18 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) != 0 && !((s)o1).getDefaultsInvalid()) {
                ((s)o1).skipToGroupEnd();
            }
            else if((v1 & 1) != 0) {
                o00 = net.daum.android.cafe.v5.presentation.screen.composable.common.o.INSTANCE.getContentPadding(((s)o1), 6);
            }
            ((s)o1).endDefaults();
            androidx.compose.ui.w w0 = PaddingKt.padding(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(androidx.compose.ui.w.Companion, 0.0f, 1, null), h.dimensionResource(R0.tab_bar_height_default, ((s)o1), 0)), o00);
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), androidx.compose.ui.g.Companion.getCenterVertically(), ((s)o1), 0x30);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((s)o1), 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            androidx.compose.ui.w w1 = androidx.compose.ui.n.materializeModifier(((s)o1), w0);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            U7.p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            TextKt.ProvideTextStyle(c.INSTANCE.getTypography(((s)o1), 6).getBody2(), b.rememberComposableLambda(0x72853431, true, new net.daum.android.cafe.v5.presentation.screen.composable.common.s(0, q0, Y0.INSTANCE), ((s)o1), 54), ((s)o1), 0x30);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Fa.k(o00, q0, v, v1, 8));
        }
    }
}

