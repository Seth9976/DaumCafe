package rd;

import U7.l;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.feature.d;
import net.daum.android.cafe.v5.presentation.screen.otable.home.b;

public abstract class a {
    public static final void OtableRestrictedHomeBottomTabBar(d d0, o o0, int v) {
        A.checkNotNullParameter(d0, "mainTabBarState");
        o o1 = ((s)o0).startRestartGroup(-2040157868);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(d0) ? 4 : 2) | v : v;
        if((v1 & 3) != 2 || !((s)o1).getSkipping()) {
            b b0 = new b(false, false, false, false);
            Object object0 = ((s)o1).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = new net.daum.android.cafe.v5.presentation.screen.otable.shot.a(10);
                ((s)o1).updateRememberedValue(object0);
            }
            kd.b.OtableHomeBottomTabBar(b0, d0, ((l)object0), ((s)o1), v1 << 3 & 0x70 | 0x180);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.o(d0, v, 12));
        }
    }
}

