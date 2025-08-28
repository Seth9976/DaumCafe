package id;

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

public abstract class a {
    public static final void CommentsBottomTabBar(b b0, d d0, l l0, o o0, int v) {
        s s0;
        A.checkNotNullParameter(b0, "state");
        A.checkNotNullParameter(d0, "mainTabBarState");
        A.checkNotNullParameter(l0, "onTabAction");
        o o1 = ((s)o0).startRestartGroup(-1897613205);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(b0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(d0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            if(b0.isVisible()) {
                s0 = (s)o1;
                s0.startReplaceGroup(0xAA744E81);
                Object object0 = s0.rememberedValue();
                if((v1 & 0x380) == 0x100 || object0 == o.Companion.getEmpty()) {
                    object0 = new i(l0, 7);
                    s0.updateRememberedValue(object0);
                }
                w.CafeBottomTabBar(d0, ((U7.a)object0), androidx.compose.runtime.internal.b.rememberComposableLambda(0x4E6F0103, true, new W(1, b0, l0), s0, 54), s0, v1 >> 3 & 14 | 0x180);
            }
            else {
                s0 = (s)o1;
                s0.startReplaceGroup(-1436099881);
            }
            s0.endReplaceGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new V8.a(b0, d0, l0, v, 3));
        }
    }
}

