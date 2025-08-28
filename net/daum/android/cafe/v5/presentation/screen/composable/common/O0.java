package net.daum.android.cafe.v5.presentation.screen.composable.common;

import Fa.F;
import U7.l;
import U7.p;
import Wc.q;
import Z.h;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.M0;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.util.setting.a;
import net.daum.android.cafe.v5.presentation.screen.composable.cafe.j;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public abstract class o0 {
    public static final void CafeNavigationBar(w w0, NavigationBarTemplate navigationBarTemplate0, l l0, e e0, o o0, int v, int v1) {
        w w1;
        w w2;
        int v3;
        l l1;
        int v2;
        A.checkNotNullParameter(navigationBarTemplate0, "template");
        A.checkNotNullParameter(e0, "onNavigationClick");
        o o1 = ((s)o0).startRestartGroup(0x649A3849);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(navigationBarTemplate0.ordinal()) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            if((v1 & 4) == 0) {
                l1 = l0;
                v3 = ((s)o1).changedInstance(l1) ? 0x100 : 0x80;
            }
            else {
                l1 = l0;
                v3 = 0x80;
            }
            v2 |= v3;
        }
        else {
            l1 = l0;
        }
        if((v & 0xC00) == 0) {
            v2 |= (((v & 0x1000) == 0 ? ((s)o1).changed(e0) : ((s)o1).changedInstance(e0)) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v1 & 1) == 0 ? w0 : w.Companion;
                if((v1 & 4) != 0) {
                    v2 &= -897;
                    l1 = AndroidView_androidKt.getNoOpUpdate();
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 4) != 0) {
                    v2 &= -897;
                }
                w2 = w0;
            }
            ((s)o1).endDefaults();
            if(((Boolean)((s)o1).consume(M0.getLocalInspectionMode())).booleanValue()) {
                ((s)o1).startReplaceGroup(0x365EFAF9);
            }
            else {
                ((s)o1).startReplaceGroup(0x36C0DB92);
                int v4 = (v2 & 0x1C00) != 0x800 && ((v2 & 0x1000) == 0 || !((s)o1).changedInstance(e0)) ? 0 : 1;
                Object object0 = ((s)o1).rememberedValue();
                if((((v2 & 0x70) == 0x20 ? 1 : 0) | v4) != 0 || object0 == o.Companion.getEmpty()) {
                    object0 = new c(1, navigationBarTemplate0, e0);
                    ((s)o1).updateRememberedValue(object0);
                }
                AndroidView_androidKt.AndroidView(((l)object0), w2, l1, ((s)o1), v2 << 3 & 0x70 | v2 & 0x380, 0);
            }
            ((s)o1).endReplaceGroup();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new q(w1, navigationBarTemplate0, l1, e0, v, v1, 8));
        }
    }

    public static final void CafeNavigationBar-zij-EGk(long v, long v1, O0 o00, boolean z, boolean z1, boolean z2, boolean z3, float f, U7.q q0, U7.q q1, U7.q q2, o o0, int v2, int v3, int v4) {
        U7.q q4;
        U7.q q3;
        float f1;
        boolean z9;
        boolean z8;
        O0 o01;
        boolean z7;
        boolean z6;
        long v9;
        long v8;
        O0 o02;
        U7.q q6;
        U7.q q5;
        float f2;
        boolean z11;
        long v11;
        long v10;
        int v7;
        boolean z5;
        int v6;
        boolean z4;
        A.checkNotNullParameter(q2, "title");
        o o1 = ((s)o0).startRestartGroup(-1031973938);
        int v5 = (v2 & 6) == 0 ? ((v4 & 1) != 0 || !((s)o1).changed(v) ? 2 : 4) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v5 |= ((v4 & 2) != 0 || !((s)o1).changed(v1) ? 16 : 0x20);
        }
        if((v2 & 0x180) == 0) {
            v5 |= ((v4 & 4) != 0 || !((s)o1).changed(o00) ? 0x80 : 0x100);
        }
        if((v2 & 0xC00) == 0) {
            if((v4 & 8) == 0) {
                z4 = z;
                v6 = ((s)o1).changed(z4) ? 0x800 : 0x400;
            }
            else {
                z4 = z;
                v6 = 0x400;
            }
            v5 |= v6;
        }
        else {
            z4 = z;
        }
        if((v2 & 0x6000) == 0) {
            if((v4 & 16) == 0) {
                z5 = z1;
                v7 = ((s)o1).changed(z5) ? 0x4000 : 0x2000;
            }
            else {
                z5 = z1;
                v7 = 0x2000;
            }
            v5 |= v7;
        }
        else {
            z5 = z1;
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((v2 & 0x30000) == 0) {
            v5 |= (((s)o1).changed(z2) ? 0x20000 : 0x10000);
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v5 |= (((s)o1).changed(z3) ? 0x100000 : 0x80000);
        }
        if((v4 & 0x80) != 0) {
            v5 |= 0xC00000;
        }
        else if((v2 & 0xC00000) == 0) {
            v5 |= (((s)o1).changed(f) ? 0x800000 : 0x400000);
        }
        if((v4 & 0x100) != 0) {
            v5 |= 0x6000000;
        }
        else if((0x6000000 & v2) == 0) {
            v5 |= (((s)o1).changedInstance(q0) ? 0x4000000 : 0x2000000);
        }
        if((v4 & 0x200) != 0) {
            v5 |= 0x30000000;
        }
        else if((v2 & 0x30000000) == 0) {
            v5 |= (((s)o1).changedInstance(q1) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v5) != 306783378 || (((v3 & 6) == 0 ? v3 | (((s)o1).changedInstance(q2) ? 4 : 2) : v3) & 3) != 2 || !((s)o1).getSkipping()) {
            boolean z10 = false;
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v4 & 1) == 0) {
                    v10 = v;
                }
                else {
                    v5 &= -15;
                    v10 = ud.c.INSTANCE.getColors(((s)o1), 6).getBtnWhite(((s)o1), 0);
                }
                if((v4 & 2) == 0) {
                    v11 = v1;
                }
                else {
                    v5 &= 0xFFFFFF8F;
                    v11 = ud.c.INSTANCE.getColors(((s)o1), 6).getType1(((s)o1), 0);
                }
                if((v4 & 4) == 0) {
                    o02 = o00;
                }
                else {
                    o02 = e0.INSTANCE.contentPadding-ixp7dh8(0.0f, 0.0f, ((s)o1), 0x180, 3);
                    v5 &= -897;
                }
                if((v4 & 8) == 0) {
                    z4 = z;
                }
                else {
                    z4 = a.INSTANCE.isBeta();
                    v5 &= 0xFFFFE3FF;
                }
                if((v4 & 16) != 0) {
                    z5 = a.INSTANCE.isDevOrInhouse();
                    v5 &= 0xFFFF1FFF;
                }
                z11 = (v4 & 0x20) == 0 ? z2 : false;
                if((v4 & 0x40) == 0) {
                    z10 = z3;
                }
                f2 = (v4 & 0x80) == 0 ? f : 4.0f;
                q5 = (v4 & 0x100) == 0 ? q0 : X0.INSTANCE.getLambda$-338206728$app_prodRelease();
                q6 = (v4 & 0x200) == 0 ? q1 : X0.INSTANCE.getLambda$-1891859133$app_prodRelease();
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v4 & 1) != 0) {
                    v5 &= -15;
                }
                if((v4 & 2) != 0) {
                    v5 &= 0xFFFFFF8F;
                }
                if((v4 & 4) != 0) {
                    v5 &= -897;
                }
                if((v4 & 8) != 0) {
                    v5 &= 0xFFFFE3FF;
                }
                if((v4 & 16) != 0) {
                    v5 &= 0xFFFF1FFF;
                }
                v10 = v;
                v11 = v1;
                z11 = z2;
                f2 = f;
                q5 = q0;
                q6 = q1;
                o02 = o00;
                z10 = z3;
            }
            ((s)o1).endDefaults();
            o0.a(v10, v11, o02, z4, z5, z11, z10, b.rememberComposableLambda(-1456199304, true, new f0(f2, q5, q6, q2), ((s)o1), 54), ((s)o1), v5 & 0x380000 | (v5 & 14 | 0xC00000 | v5 & 0x70 | v5 & 0x380 | v5 & 0x1C00 | 0xE000 & v5 | 0x70000 & v5));
            z6 = z11;
            o01 = o02;
            z7 = z10;
            z8 = z4;
            z9 = z5;
            f1 = f2;
            v8 = v10;
            q3 = q5;
            q4 = q6;
            v9 = v11;
        }
        else {
            ((s)o1).skipToGroupEnd();
            v8 = v;
            v9 = v1;
            z6 = z2;
            z7 = z3;
            o01 = o00;
            z8 = z4;
            z9 = z5;
            f1 = f;
            q3 = q0;
            q4 = q1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new j0(v8, v9, o01, z8, z9, z6, z7, f1, q3, q4, q2, v2, v3, v4));
        }
    }

    public static final void CafeNavigationButton-T042LqI(w w0, boolean z, long v, U7.a a0, U7.q q0, o o0, int v1, int v2) {
        U7.q q2;
        long v6;
        boolean z2;
        w w1;
        w w6;
        w w2;
        U7.q q1;
        int v5;
        long v4;
        boolean z1;
        int v3;
        A.checkNotNullParameter(a0, "onClick");
        o o1 = ((s)o0).startRestartGroup(0xFE3E2AC0);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
            z1 = z;
        }
        else if((v1 & 0x30) == 0) {
            z1 = z;
            v3 |= (((s)o1).changed(z1) ? 0x20 : 16);
        }
        else {
            z1 = z;
        }
        if((v1 & 0x180) == 0) {
            if((v2 & 4) == 0) {
                v4 = v;
                v5 = ((s)o1).changed(v4) ? 0x100 : 0x80;
            }
            else {
                v4 = v;
                v5 = 0x80;
            }
            v3 |= v5;
        }
        else {
            v4 = v;
        }
        if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
            q1 = q0;
        }
        else if((v1 & 0x6000) == 0) {
            q1 = q0;
            v3 |= (((s)o1).changedInstance(q1) ? 0x4000 : 0x2000);
        }
        else {
            q1 = q0;
        }
        if((v3 & 9363) != 9362 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startDefaults();
            if((v1 & 1) == 0 || s0.getDefaultsInvalid()) {
                w2 = (v2 & 1) == 0 ? w0 : w.Companion;
                if((v2 & 2) != 0) {
                    z1 = false;
                }
                if((v2 & 4) != 0) {
                    v4 = ud.c.INSTANCE.getColors(s0, 6).getIcRed(s0, 0);
                    v3 &= -897;
                }
                if((v2 & 16) != 0) {
                    q1 = X0.INSTANCE.getLambda$-1023701884$app_prodRelease();
                }
            }
            else {
                s0.skipToGroupEnd();
                if((v2 & 4) != 0) {
                    v3 &= -897;
                }
                w2 = w0;
            }
            s0.endDefaults();
            w w3 = SizeKt.size-3ABfNKs(w2, h.dimensionResource(R0.navigation_bar_button_size, s0, 0));
            Object object0 = s0.rememberedValue();
            if((v3 & 0x1C00) == 0x800 || object0 == o.Companion.getEmpty()) {
                object0 = new F(a0, 13);
                s0.updateRememberedValue(object0);
            }
            w w4 = I.conditional(I.noRippleClickable-XHw0xAI$default(w3, null, null, null, ((U7.a)object0), 7, null), z1, new m0(v4), s0, v3 & 0x70);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
            int v7 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w5 = n.materializeModifier(s0, w4);
            f f1 = androidx.compose.ui.node.g.Companion;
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
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting()) {
                w6 = w2;
                z.w(v7, s0, v7, p0);
            }
            else {
                w6 = w2;
                if(!A.areEqual(s0.rememberedValue(), v7)) {
                    z.w(v7, s0, v7, p0);
                }
            }
            Updater.set-impl(s0, w5, f1.getSetModifier());
            q1.invoke(BoxScopeInstance.INSTANCE, s0, ((int)(v3 >> 9 & 0x70 | 6)));
            s0.endNode();
            z2 = z1;
            v6 = v4;
            q2 = q1;
            w1 = w6;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            z2 = z1;
            v6 = v4;
            q2 = q1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.common.n0(w1, z2, v6, a0, q2, v1, v2));
        }
    }

    public static final void CafeNavigationIconButton-sTxsimY(w w0, Painter painter0, String s, boolean z, long v, long v1, long v2, boolean z1, U7.a a0, o o0, int v3, int v4) {
        long v10;
        w w1;
        long v9;
        boolean z4;
        boolean z3;
        long v8;
        boolean z6;
        w w2;
        boolean z5;
        long v12;
        long v11;
        long v14;
        long v13;
        int v7;
        long v6;
        boolean z2;
        int v5;
        A.checkNotNullParameter(painter0, "painter");
        A.checkNotNullParameter(s, "contentDescription");
        A.checkNotNullParameter(a0, "onClick");
        o o1 = ((s)o0).startRestartGroup(0x521E6D45);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v3 & 0x30) == 0) {
            v5 |= (((s)o1).changedInstance(painter0) ? 0x20 : 16);
        }
        if((v3 & 0x180) == 0) {
            v5 |= (((s)o1).changed(s) ? 0x100 : 0x80);
        }
        if((v4 & 8) != 0) {
            v5 |= 0xC00;
            z2 = z;
        }
        else if((v3 & 0xC00) == 0) {
            z2 = z;
            v5 |= (((s)o1).changed(z2) ? 0x800 : 0x400);
        }
        else {
            z2 = z;
        }
        if((v3 & 0x6000) == 0) {
            if((v4 & 16) == 0) {
                v6 = v;
                v7 = ((s)o1).changed(v6) ? 0x4000 : 0x2000;
            }
            else {
                v6 = v;
                v7 = 0x2000;
            }
            v5 |= v7;
        }
        else {
            v6 = v;
        }
        if((0x30000 & v3) == 0) {
            v5 |= ((v4 & 0x20) != 0 || !((s)o1).changed(v1) ? 0x10000 : 0x20000);
        }
        if((0x180000 & v3) == 0) {
            v5 |= ((v4 & 0x40) != 0 || !((s)o1).changed(v2) ? 0x80000 : 0x100000);
        }
        if((v4 & 0x80) != 0) {
            v5 |= 0xC00000;
        }
        else if((0xC00000 & v3) == 0) {
            v5 |= (((s)o1).changed(z1) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v3) == 0) {
            v5 |= (((s)o1).changedInstance(a0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v5) != 0x2492492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v3 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v4 & 1) == 0 ? w0 : w.Companion;
                if((v4 & 8) != 0) {
                    z2 = true;
                }
                if((v4 & 16) != 0) {
                    v6 = ud.c.INSTANCE.getColors(((s)o1), 6).getIc1(((s)o1), 0);
                    v5 &= 0xFFFF1FFF;
                }
                if((v4 & 0x20) == 0) {
                    v13 = v1;
                }
                else {
                    v13 = ud.c.INSTANCE.getColors(((s)o1), 6).getIcDisable(((s)o1), 0);
                    v5 &= 0xFFF8FFFF;
                }
                if((v4 & 0x40) == 0) {
                    v14 = v2;
                }
                else {
                    v14 = ud.c.INSTANCE.getColors(((s)o1), 6).getIcRed(((s)o1), 0);
                    v5 &= 0xFFC7FFFF;
                }
                if((v4 & 0x80) == 0) {
                    z5 = z1;
                    w2 = w3;
                }
                else {
                    w2 = w3;
                    z5 = false;
                }
                z6 = z2;
                v12 = v14;
                v11 = v13;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v4 & 16) != 0) {
                    v5 &= 0xFFFF1FFF;
                }
                if((v4 & 0x20) != 0) {
                    v5 &= 0xFFF8FFFF;
                }
                if((v4 & 0x40) != 0) {
                    v5 &= 0xFFC7FFFF;
                }
                v11 = v1;
                v12 = v2;
                z5 = z1;
                w2 = w0;
                z6 = z2;
            }
            ((s)o1).endDefaults();
            o0.CafeNavigationButton-T042LqI(w2, z5, v12, a0, b.rememberComposableLambda(0x1E9C3C1A, true, new k0(z6, v6, v11, painter0, s), ((s)o1), 54), ((s)o1), v5 & 14 | 0x6000 | v5 >> 18 & 0x70 | v5 >> 12 & 0x380 | v5 >> 15 & 0x1C00, 0);
            w1 = w2;
            z3 = z6;
            v10 = v6;
            v8 = v11;
            v9 = v12;
            z4 = z5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            v8 = v1;
            z3 = z2;
            z4 = z1;
            v9 = v2;
            w1 = w0;
            v10 = v6;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new l0(w1, painter0, s, z3, v10, v8, v9, z4, a0, v3, v4));
        }
    }

    public static final void CafeNavigationImageButton-FHprtrg(w w0, Painter painter0, String s, boolean z, long v, U7.a a0, o o0, int v1, int v2) {
        long v4;
        boolean z2;
        w w2;
        boolean z3;
        long v5;
        w w3;
        boolean z1;
        w w1;
        int v3;
        A.checkNotNullParameter(painter0, "painter");
        A.checkNotNullParameter(s, "contentDescription");
        A.checkNotNullParameter(a0, "onClick");
        o o1 = ((s)o0).startRestartGroup(0x7A71CDFF);
        if((v2 & 1) != 0) {
            v3 = v1 | 6;
            w1 = w0;
        }
        else if((v1 & 6) == 0) {
            w1 = w0;
            v3 = (((s)o1).changed(w1) ? 4 : 2) | v1;
        }
        else {
            w1 = w0;
            v3 = v1;
        }
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changedInstance(painter0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(s) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
            z1 = z;
        }
        else if((v1 & 0xC00) == 0) {
            z1 = z;
            v3 |= (((s)o1).changed(z1) ? 0x800 : 0x400);
        }
        else {
            z1 = z;
        }
        if((v1 & 0x6000) == 0) {
            v3 |= ((v2 & 16) != 0 || !((s)o1).changed(v) ? 0x2000 : 0x4000);
        }
        if((0x30000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x20000 : 0x10000);
        }
        if((74899 & v3) != 74898 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v2 & 1) != 0) {
                    w1 = w.Companion;
                }
                if((v2 & 8) != 0) {
                    z1 = false;
                }
                if((v2 & 16) == 0) {
                label_53:
                    w3 = w1;
                    z3 = z1;
                    v5 = v;
                }
                else {
                    v3 &= 0xFFFF1FFF;
                    w3 = w1;
                    v5 = ud.c.INSTANCE.getColors(((s)o1), 6).getIcRed(((s)o1), 0);
                    z3 = z1;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 16) != 0) {
                    v3 &= 0xFFFF1FFF;
                }
                goto label_53;
            }
            ((s)o1).endDefaults();
            o0.CafeNavigationButton-T042LqI(w3, z3, v5, a0, b.rememberComposableLambda(0x2EE36D4A, true, new net.daum.android.cafe.v5.presentation.screen.composable.common.g(painter0, s, 2), ((s)o1), 54), ((s)o1), v3 & 14 | 0x6000 | v3 >> 6 & 0x70 | v3 >> 6 & 0x380 | v3 >> 6 & 0x1C00, 0);
            w2 = w3;
            z2 = z3;
            v4 = v5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
            z2 = z1;
            v4 = v;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new j(w2, painter0, s, z2, v4, a0, v1, v2));
        }
    }

    public static final void a(long v, long v1, O0 o00, boolean z, boolean z1, boolean z2, boolean z3, androidx.compose.runtime.internal.a a0, o o0, int v2) {
        o o1 = ((s)o0).startRestartGroup(-581520851);
        int v3 = (v2 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v3 |= (((s)o1).changed(v1) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v3 |= (((s)o1).changed(o00) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v2 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(z1) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v2) == 0) {
            v3 |= (((s)o1).changed(z2) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v2) == 0) {
            v3 |= (((s)o1).changed(z3) ? 0x100000 : 0x80000);
        }
        if((v2 & 0xC00000) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v3) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) != 0 && !((s)o1).getDefaultsInvalid()) {
                ((s)o1).skipToGroupEnd();
            }
            ((s)o1).endDefaults();
            SurfaceKt.Surface-T9BRK9s(null, null, v, v1, 0.0f, 0.0f, null, b.rememberComposableLambda(465022024, true, new g0(z2, z3, o00, a0, z1, z), ((s)o1), 54), ((s)o1), v3 << 6 & 0x380 | 0xC00000 | v3 << 6 & 0x1C00, 0x73);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new h0(v, v1, o00, z, z1, z2, z3, a0, v2));
        }
    }
}

