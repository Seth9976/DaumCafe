package na;

import Vc.g;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.myfeed.event.TabBar;
import net.daum.android.cafe.v5.presentation.screen.composable.common.w;

public abstract class a {
    public static final void BookmarkBottomBar(net.daum.android.cafe.activity.myfeed.bookmark.a a0, U7.a a1, U7.a a2, o o0, int v) {
        s s0;
        A.checkNotNullParameter(a0, "state");
        A.checkNotNullParameter(a1, "onClearClick");
        A.checkNotNullParameter(a2, "onReleaseClick");
        o o1 = ((s)o0).startRestartGroup(0xCDBD8BA1);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(a0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a1) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(a2) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            if(a0.getTabBar() == TabBar.EDIT_BOOKMARK) {
                s0 = (s)o1;
                s0.startReplaceGroup(1017027564);
                a.a(a0.getClearEnabled(), a1, a2, s0, v1 & 0x3F0);
            }
            else {
                s0 = (s)o1;
                s0.startReplaceGroup(1016031937);
            }
            s0.endReplaceGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new V8.a(a0, a1, a2, v, 5));
        }
    }

    public static final void a(boolean z, U7.a a0, U7.a a1, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x1AAC0438);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(a1) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w.CafeBottomBar(b.rememberComposableLambda(0x76CB8030, true, new ad.a(a0, a1, z), o1, 54), o1, 6);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new g(z, a0, a1, v));
        }
    }
}

