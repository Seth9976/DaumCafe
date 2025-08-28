package net.daum.android.cafe.v5.presentation.screen.composable.ad;

import Fa.f;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.w;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.k;

public abstract class b {
    public static final void AdPlaceHolder(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xEF73E003);
        if(v != 0 || !((s)o1).getSkipping()) {
            k.OcafeMainCard-vywBR7E(w.Companion, null, null, 0L, 0L, 0.0f, l.INSTANCE.getLambda$-738963729$app_prodRelease(), o1, 0x180006, 62);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new f(v, 6));
        }
    }
}

