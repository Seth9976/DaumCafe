package U9;

import U7.a;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.composable.common.w;

public abstract class c {
    public static final void CommentFindMoveBottomBar(int v, int v1, a a0, a a1, o o0, int v2) {
        A.checkNotNullParameter(a0, "onMovePrev");
        A.checkNotNullParameter(a1, "onMoveNext");
        o o1 = ((s)o0).startRestartGroup(0xEAC5A3C8);
        int v3 = (v2 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v3 |= (((s)o1).changed(v1) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v3 |= (((s)o1).changedInstance(a1) ? 0x800 : 0x400);
        }
        if((v3 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w.CafeBottomTabBar(b.rememberComposableLambda(0xD99AE143, true, new U9.a(a1, a0, v1, v), o1, 54), o1, 6);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U9.b(v, v1, a0, a1, v2));
        }
    }
}

