package Fa;

import U7.a;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.i;

public abstract class o {
    public static final void PopularAdNativeItem(i i0, a a0, a a1, androidx.compose.runtime.o o0, int v) {
        A.checkNotNullParameter(i0, "state");
        A.checkNotNullParameter(a0, "onClick");
        A.checkNotNullParameter(a1, "onReloadAd");
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(0x6EA6FA52);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(i0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(a1) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            y.PopularCard(null, b.rememberComposableLambda(0x6A1605C5, true, new d(i0, a0, a1, 1), o1, 54), o1, 0x30, 1);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new e(i0, a0, a1, v, 1));
        }
    }
}

