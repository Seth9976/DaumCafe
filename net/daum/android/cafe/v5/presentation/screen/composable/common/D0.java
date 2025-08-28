package net.daum.android.cafe.v5.presentation.screen.composable.common;

import Fa.f;
import U7.p;
import Z.g;
import Z.h;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.NavigationBarKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.w;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.v5.domain.feature.d;
import ud.i;

public abstract class d0 {
    public static final void CafeMainTabBar(w w0, d d0, p p0, o o0, int v, int v1) {
        p p1;
        w w1;
        s s0;
        int v2;
        A.checkNotNullParameter(d0, "state");
        o o1 = ((s)o0).startRestartGroup(-448043188);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(d0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            p1 = (v1 & 4) == 0 ? p0 : null;
            if(d0.isVisible()) {
                s0 = (s)o1;
                s0.startReplaceGroup(1103969771);
                NavigationBarKt.NavigationBar-HsRjFd4(SizeKt.height-3ABfNKs(w2, h.dimensionResource(R0.tab_bar_height_default, s0, 0)), a0.INSTANCE.getContainerColor(s0, 6), 0L, 0.0f, a0.INSTANCE.getWindowInsets(), b.rememberComposableLambda(-1490376630, true, new k(3, d0, p1), s0, 54), s0, 0x30000, 12);
            }
            else {
                s0 = (s)o1;
                s0.startReplaceGroup(1102602454);
            }
            s0.endReplaceGroup();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            p1 = p0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new hd.s(v, w1, v1, d0, 5, p1));
        }
    }

    public static final void CafeMainTabBarPreview(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x5553EC83);
        if(v != 0 || !((s)o1).getSkipping()) {
            i.CafeTheme(false, false, W0.INSTANCE.getLambda$1317760386$app_prodRelease(), o1, 0x180, 3);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new f(v, 8));
        }
    }

    public static final void CafeMainTabIcon(w w0, int v, String s, boolean z, o o0, int v1, int v2) {
        int v3;
        A.checkNotNullParameter(s, "contentDescription");
        o o1 = ((s)o0).startRestartGroup(0x78154E04);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(s) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v3 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            if((v2 & 1) != 0) {
                w0 = w.Companion;
            }
            net.daum.android.cafe.v5.presentation.screen.composable.common.i.CafeBadgedIcon(w0, g.painterResource(v, o1, v3 >> 3 & 14), s, z, PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 8.0f, 6.0f, 0.0f, 9, null), o1, v3 & 14 | 0x6000 | v3 & 0x380 | v3 & 0x1C00, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new S(w0, v, s, z, v1, v2));
        }
    }
}

