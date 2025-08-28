package net.daum.android.cafe.v5.presentation.screen.home;

import U7.a;
import android.os.Build.VERSION;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.U2;
import androidx.compose.material3.W2;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import androidx.compose.ui.draw.i;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import dev.chrisbanes.haze.d;
import dev.chrisbanes.haze.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.e;
import net.daum.android.cafe.v5.presentation.screen.composable.common.t0;
import ud.c;

public abstract class l {
    public static final void HomeScreen(s s0, W2 w20, LazyListState lazyListState0, U7.l l0, U7.l l1, U7.l l2, o o0, int v) {
        w w0;
        androidx.compose.runtime.s s1;
        A.checkNotNullParameter(s0, "uiState");
        A.checkNotNullParameter(w20, "topAppBarState");
        A.checkNotNullParameter(lazyListState0, "lazyListState");
        A.checkNotNullParameter(l0, "onHomeTopThemeChanged");
        A.checkNotNullParameter(l1, "onHomeNavigationAction");
        A.checkNotNullParameter(l2, "onHomeListAction");
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(-748903748);
        int v1 = (v & 6) == 0 ? (((androidx.compose.runtime.s)o1).changedInstance(s0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((androidx.compose.runtime.s)o1).changed(w20) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((androidx.compose.runtime.s)o1).changed(lazyListState0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((androidx.compose.runtime.s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((androidx.compose.runtime.s)o1).changedInstance(l1) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v1 |= (((androidx.compose.runtime.s)o1).changedInstance(l2) ? 0x20000 : 0x10000);
        }
        if((74899 & v1) != 74898 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            Object object0 = ((androidx.compose.runtime.s)o1).consume(TiaraSectionKt.getLocalTiaraSection());
            Object object1 = ((androidx.compose.runtime.s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object1 == n0.getEmpty()) {
                object1 = new h();
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object1);
            }
            int v2 = v1 >> 3 & 14;
            net.daum.android.cafe.v5.presentation.screen.home.o o2 = HomeStateKt.rememberHomeState-T042LqI(w20, ((h)object1), c.INSTANCE.getColors(((androidx.compose.runtime.s)o1), 6).getBg1White(((androidx.compose.runtime.s)o1), 0), s0.isSystemThemeNight(), s0.isTopThemeNight(), l0, ((androidx.compose.runtime.s)o1), v2 | 0x30 | v1 << 6 & 0x70000);
            TopAppBarDefaults topAppBarDefaults0 = TopAppBarDefaults.INSTANCE;
            Object object2 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if(object2 == n0.getEmpty()) {
                object2 = new e(10);
                s1 = (androidx.compose.runtime.s)o1;
                s1.updateRememberedValue(object2);
            }
            else {
                s1 = (androidx.compose.runtime.s)o1;
            }
            U2 u20 = topAppBarDefaults0.exitUntilCollapsedScrollBehavior(w20, ((a)object2), null, null, s1, v2 | 0x1B0 | TopAppBarDefaults.$stable << 12, 8);
            if(Build.VERSION.SDK_INT < 0x1F || !o2.getHazeEnabled()) {
                s1.startReplaceGroup(0x692DDF93);
                t t0 = w.Companion;
                boolean z = s1.changed(o2);
                Object object3 = s1.rememberedValue();
                if(z || object3 == n0.getEmpty()) {
                    object3 = new v(o2, 3);
                    s1.updateRememberedValue(object3);
                }
                w0 = i.drawBehind(t0, ((U7.l)object3));
                s1.endReplaceGroup();
            }
            else {
                s1.startReplaceGroup(0x692CD1C7);
                s1.endReplaceGroup();
                w0 = d.hazeChild$default(w.Companion, o2.getHazeState(), null, null, 6, null);
            }
            t0.CafeScaffold-DTcfvLk(SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null), 0L, 0L, b.rememberComposableLambda(0xF809A0BF, true, new net.daum.android.cafe.v5.presentation.screen.home.i(u20), s1, 54), b.rememberComposableLambda(0x8DC72A83, true, new j(o2, w0, s0, l1, ((net.daum.android.cafe.external.tiara.n)object0), u20, lazyListState0, l2), s1, 54), s1, 0x6C06, 6);
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new k(s0, w20, lazyListState0, l0, l1, l2, v));
        }
    }
}

