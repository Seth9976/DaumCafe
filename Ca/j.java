package Ca;

import U7.a;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.notice.B;
import net.daum.android.cafe.v5.presentation.screen.composable.common.o0;

public abstract class j {
    public static final void MyNoticeNavigationBar(B b0, a a0, a a1, o o0, int v) {
        A.checkNotNullParameter(b0, "state");
        A.checkNotNullParameter(a0, "onBackClick");
        A.checkNotNullParameter(a1, "onEditClick");
        o o1 = ((s)o0).startRestartGroup(0xD855B199);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(b0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(a1) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            o0.CafeNavigationBar-zij-EGk(0L, 0L, null, false, false, true, false, 0.0f, b.rememberComposableLambda(0xA9BC4500, true, new i(b0, a0, 0), o1, 54), b.rememberComposableLambda(0x80F3BE5F, true, new i(b0, a1, 1), o1, 54), d.INSTANCE.getLambda$-599296631$app_prodRelease(), o1, 0x36030000, 6, 0xDF);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new e(b0, a0, a1, v, 1));
        }
    }
}

