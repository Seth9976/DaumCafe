package cd;

import U7.a;
import U7.l;
import Z.h;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.U2;
import androidx.compose.material3.W2;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.w;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.activity.popular.read.b;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.e;
import net.daum.android.cafe.v5.presentation.screen.composable.common.S0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.t0;
import net.daum.android.cafe.v5.presentation.screen.ocafe.t;
import ud.c;

public abstract class u {
    public static final void OcafeMainScreen(t t0, W2 w20, LazyListState lazyListState0, b b0, a a0, a a1, a a2, l l0, l l1, o o0, int v) {
        A.checkNotNullParameter(t0, "uiState");
        A.checkNotNullParameter(w20, "topAppBarState");
        A.checkNotNullParameter(lazyListState0, "lazyListState");
        A.checkNotNullParameter(b0, "readState");
        A.checkNotNullParameter(a0, "onRefresh");
        A.checkNotNullParameter(a1, "onLoadMore");
        A.checkNotNullParameter(a2, "onRetry");
        A.checkNotNullParameter(l0, "onMainListAction");
        A.checkNotNullParameter(l1, "onMainNavigationAction");
        o o1 = ((s)o0).startRestartGroup(0xF72F097A);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(t0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(w20) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(lazyListState0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changed(b0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(a1) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(a2) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(l1) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v1) != 0x2492492 || !((s)o1).getSkipping()) {
            TopAppBarDefaults topAppBarDefaults0 = TopAppBarDefaults.INSTANCE;
            Object object0 = ((s)o1).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = new e(10);
                ((s)o1).updateRememberedValue(object0);
            }
            U2 u20 = topAppBarDefaults0.exitUntilCollapsedScrollBehavior(w20, ((a)object0), null, null, ((s)o1), v1 >> 3 & 14 | 0x1B0 | TopAppBarDefaults.$stable << 12, 8);
            float f = S0.getProgress(w20);
            t0.CafeScaffold-DTcfvLk(SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null), c.INSTANCE.getColors(((s)o1), 6).getBgFeed(((s)o1), 0), 0L, androidx.compose.runtime.internal.b.rememberComposableLambda(2109151895, true, new A9.c(t0, 2, u20, l1), ((s)o1), 54), androidx.compose.runtime.internal.b.rememberComposableLambda(-984800685, true, new n(f, w20, u20, lazyListState0, t0, b0, a0, a1, a2, l0), ((s)o1), 54), ((s)o1), 0x6C06, 4);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new cd.o(t0, w20, lazyListState0, b0, a0, a1, a2, l0, l1, v));
        }
    }

    public static final void OcafeMainTopBar(w w0, U2 u20, net.daum.android.cafe.v5.presentation.screen.view.t t0, boolean z, boolean z1, l l0, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(u20, "scrollBehavior");
        A.checkNotNullParameter(l0, "onNavigationAction");
        o o1 = ((s)o0).startRestartGroup(0x80FA3416);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(u20) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(t0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(z1) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            ((s)o1).startReplaceGroup(0x2B3DADCC);
            float f = ((g0.e)((s)o1).consume(CompositionLocalsKt.getLocalDensity())).toPx-0680j_4(h.dimensionResource(R0.navigation_bar_height, ((s)o1), 0));
            ((s)o1).endReplaceGroup();
            float f1 = S0.getProgress(u20);
            S0.CafeTopBar(w2, u20, false, false, androidx.compose.runtime.internal.b.rememberComposableLambda(1596500362, true, new p(t0, z, z1, f1, l0), ((s)o1), 54), androidx.compose.runtime.internal.b.rememberComposableLambda(0x572317E9, true, new q(f1, f, l0), ((s)o1), 54), ((s)o1), v2 & 14 | 0x36000 | v2 & 0x70, 12);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new r(w1, u20, t0, z, z1, l0, v, v1, 0));
        }
    }
}

