package net.daum.android.cafe.v5.presentation.screen.composable.common;

import U7.p;
import U7.q;
import Vc.r0;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.w;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public abstract class c1 {
    public static final void NavigationScaffold(w w0, NavigationBarTemplate navigationBarTemplate0, e e0, p p0, q q0, o o0, int v, int v1) {
        p p1;
        A.checkNotNullParameter(w0, "modifier");
        A.checkNotNullParameter(navigationBarTemplate0, "topBarTemplate");
        A.checkNotNullParameter(e0, "onNavigationClick");
        A.checkNotNullParameter(q0, "content");
        o o1 = ((s)o0).startRestartGroup(0x8FDEF00B);
        int v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(navigationBarTemplate0.ordinal()) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((v & 0x200) == 0 ? ((s)o1).changed(e0) : ((s)o1).changedInstance(e0)) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            p1 = p0;
        }
        else if((v & 0xC00) == 0) {
            p1 = p0;
            v2 |= (((s)o1).changedInstance(p1) ? 0x800 : 0x400);
        }
        else {
            p1 = p0;
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x4000 : 0x2000);
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            p p2 = (v1 & 8) == 0 ? p1 : a1.INSTANCE.getLambda$-1929634193$app_prodRelease();
            ScaffoldKt.Scaffold-TvnljyQ(w0, b.rememberComposableLambda(0xD09C5BC7, true, new net.daum.android.cafe.v5.presentation.screen.composable.common.s(5, navigationBarTemplate0, e0), o1, 54), p2, null, null, 0, 0L, 0L, null, q0, o1, v2 & 14 | 0x30 | v2 >> 3 & 0x380 | v2 << 15 & 0x70000000, 504);
            p1 = p2;
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new r0(w0, navigationBarTemplate0, e0, p1, q0, v, v1));
        }
    }
}

