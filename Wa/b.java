package wa;

import U7.a;
import Va.i;
import Vc.v0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import net.daum.android.cafe.v5.presentation.screen.composable.common.o0;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.n;

public abstract class b {
    public static final void MyHomeNavigationBar(boolean z, a a0, a a1, o o0, int v, int v1) {
        a a3;
        a a2;
        a a5;
        a a4;
        o o1 = ((s)o0).startRestartGroup(1668090945);
        int v2 = (v & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(a1) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            if((v1 & 2) == 0) {
                a4 = a0;
            }
            else {
                Object object0 = ((s)o1).rememberedValue();
                if(object0 == o.Companion.getEmpty()) {
                    object0 = new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.a(13);
                    ((s)o1).updateRememberedValue(object0);
                }
                a4 = (a)object0;
            }
            if((v1 & 4) == 0) {
                a5 = a1;
            }
            else {
                Object object1 = ((s)o1).rememberedValue();
                if(object1 == o.Companion.getEmpty()) {
                    object1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.a(14);
                    ((s)o1).updateRememberedValue(object1);
                }
                a5 = (a)object1;
            }
            a3 = a5;
            o0.CafeNavigationBar-zij-EGk(0L, 0L, null, false, false, true, false, 0.0f, androidx.compose.runtime.internal.b.rememberComposableLambda(952788072, true, new i(a4, 6), o1, 54), androidx.compose.runtime.internal.b.rememberComposableLambda(0x49C93887, true, new v0(z, a5, 6), o1, 54), wa.a.INSTANCE.getLambda$1440817$app_prodRelease(), o1, 0x36030000, 6, 0xDF);
            a2 = a4;
        }
        else {
            ((s)o1).skipToGroupEnd();
            a2 = a0;
            a3 = a1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new n(z, a2, a3, v, v1));
        }
    }
}

