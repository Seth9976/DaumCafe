package od;

import U7.l;
import Vc.S;
import Vc.U;
import Vc.g;
import Z.k;
import ad.a;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.w;
import net.daum.android.cafe.v5.presentation.screen.otable.post.n0;
import net.daum.android.cafe.v5.presentation.screen.otable.post.p0;
import net.daum.android.cafe.v5.presentation.screen.otable.post.w0;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.z;

public abstract class c {
    public static final void OpenSearchPostBottomTabBar(String s, boolean z, l l0, o o0, int v) {
        A.checkNotNullParameter(s, "visitText");
        A.checkNotNullParameter(l0, "onTabAction");
        o o1 = ((s)o0).startRestartGroup(0x462EE90A);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w.CafeBottomTabBar(b.rememberComposableLambda(-1633990331, true, new a(s, z, l0), o1, 54), o1, 6);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new g(s, z, l0, v, 5));
        }
    }

    public static final void OtablePostBottomTabBar(d d0, net.daum.android.cafe.v5.domain.feature.d d1, l l0, o o0, int v) {
        s s0;
        A.checkNotNullParameter(d0, "state");
        A.checkNotNullParameter(d1, "mainTabBarState");
        A.checkNotNullParameter(l0, "onTabAction");
        o o1 = ((s)o0).startRestartGroup(0xB508FA3);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(d0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(d1) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            if(d0.isVisible()) {
                s0 = (s)o1;
                s0.startReplaceGroup(0xB3FE8AF4);
                w0 w00 = d0.getType();
                if(w00 instanceof n0) {
                    s0.startReplaceGroup(0xB3FF823A);
                    c.OpenSearchPostBottomTabBar(k.stringResource(Z0.TabBar_button_visit_table, s0, 0), d0.getMoreEnabled(), l0, s0, v1 & 0x380);
                }
                else if(w00 instanceof p0) {
                    s0.startReplaceGroup(0xB4044566);
                    c.PopularPostBottomTabBar(l0, s0, v1 >> 6 & 14);
                }
                else {
                    s0.startReplaceGroup(0xB4068324);
                    c.OtablePostBottomTabBar(false, d0.getCommentCount(), false, d0.getMoreEnabled(), d1, l0, s0, v1 << 9 & 0x7E000, 5);
                }
                s0.endReplaceGroup();
            }
            else {
                s0 = (s)o1;
                s0.startReplaceGroup(0xB3F17D5F);
            }
            s0.endReplaceGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new V8.a(d0, d1, l0, v, 27));
        }
    }

    public static final void OtablePostBottomTabBar(boolean z, int v, boolean z1, boolean z2, net.daum.android.cafe.v5.domain.feature.d d0, l l0, o o0, int v1, int v2) {
        boolean z5;
        boolean z4;
        boolean z3;
        int v3;
        A.checkNotNullParameter(d0, "mainTabBarState");
        A.checkNotNullParameter(l0, "onTabAction");
        o o1 = ((s)o0).startRestartGroup(0xE0EFE79D);
        if((v2 & 1) != 0) {
            v3 = v1 | 6;
            z3 = z;
        }
        else if((v1 & 6) == 0) {
            z3 = z;
            v3 = (((s)o1).changed(z3) ? 4 : 2) | v1;
        }
        else {
            z3 = z;
            v3 = v1;
        }
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(z1) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(z2) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changedInstance(d0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x20000 : 0x10000);
        }
        if((74899 & v3) != 74898 || !((s)o1).getSkipping()) {
            if((v2 & 1) != 0) {
                z3 = true;
            }
            boolean z6 = (v2 & 4) == 0 ? z1 : true;
            Object object0 = ((s)o1).rememberedValue();
            if((0x70000 & v3) == 0x20000 || object0 == o.Companion.getEmpty()) {
                object0 = new z(l0, 8);
                ((s)o1).updateRememberedValue(object0);
            }
            w.CafeBottomTabBar(d0, ((U7.a)object0), b.rememberComposableLambda(0x763A8C80, true, new od.a(z3, l0, v, z6, z2), ((s)o1), 54), ((s)o1), v3 >> 12 & 14 | 0x180);
            z4 = z3;
            z5 = z6;
        }
        else {
            ((s)o1).skipToGroupEnd();
            z4 = z3;
            z5 = z1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new od.b(z4, v, z5, z2, d0, l0, v1, v2));
        }
    }

    public static final void PopularPostBottomTabBar(l l0, o o0, int v) {
        A.checkNotNullParameter(l0, "onTabAction");
        o o1 = ((s)o0).startRestartGroup(0x65310A76);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(l0) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            w.CafeBottomTabBar(b.rememberComposableLambda(0x4FA19371, true, new S(l0, 7), o1, 54), o1, 6);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U(v, 2, l0));
        }
    }
}

