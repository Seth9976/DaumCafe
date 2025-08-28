package kd;

import U7.a;
import U7.l;
import Vc.W;
import Vc.i;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.feature.d;
import net.daum.android.cafe.v5.presentation.screen.composable.common.w;

public abstract class b {
    public static final void OtableHomeBottomTabBar(net.daum.android.cafe.v5.presentation.screen.otable.home.b b0, d d0, l l0, o o0, int v) {
        A.checkNotNullParameter(b0, "state");
        A.checkNotNullParameter(d0, "mainTabBarState");
        A.checkNotNullParameter(l0, "onTabAction");
        o o1 = ((s)o0).startRestartGroup(1750400483);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(b0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(d0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            if((v1 & 0x380) == 0x100 || object0 == o.Companion.getEmpty()) {
                object0 = new i(l0, 12);
                ((s)o1).updateRememberedValue(object0);
            }
            w.CafeBottomTabBar(d0, ((a)object0), androidx.compose.runtime.internal.b.rememberComposableLambda(0xFD9FA2C6, true, new W(2, b0, l0), ((s)o1), 54), ((s)o1), v1 >> 3 & 14 | 0x180);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new V8.a(b0, d0, l0, v, 4));
        }
    }
}

