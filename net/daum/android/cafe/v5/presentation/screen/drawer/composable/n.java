package net.daum.android.cafe.v5.presentation.screen.drawer.composable;

import Tc.t;
import Tc.v;
import U7.a;
import U7.l;
import Wc.c;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.w;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.OcafeSideMenuSection;
import net.daum.android.cafe.v5.presentation.model.UserSideMenu;
import net.daum.android.cafe.v5.presentation.screen.composable.common.CafePullRefreshKt;

public abstract class n {
    public static final void SideMenuItemList(w w0, UserSideMenu userSideMenu0, v v0, boolean z, Map map0, LazyListState lazyListState0, l l0, o o0, int v1, int v2) {
        LazyListState lazyListState1;
        w w1;
        int v4;
        w w2;
        int v3;
        A.checkNotNullParameter(userSideMenu0, "userSideMenuState");
        A.checkNotNullParameter(v0, "loadState");
        A.checkNotNullParameter(map0, "foldedStates");
        A.checkNotNullParameter(l0, "onDrawerAction");
        o o1 = ((s)o0).startRestartGroup(0xCF8B3086);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changedInstance(userSideMenu0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(v0) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changedInstance(map0) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x30000) == 0) {
            v3 |= ((v2 & 0x20) != 0 || !((s)o1).changed(lazyListState0) ? 0x10000 : 0x20000);
        }
        if((0x180000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v3) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            boolean z1 = false;
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v2 & 1) == 0 ? w0 : w.Companion;
                if((v2 & 0x20) == 0) {
                    w2 = w3;
                    lazyListState1 = lazyListState0;
                    v4 = v3;
                }
                else {
                    w2 = w3;
                    v4 = v3 & 0xFFF8FFFF;
                    lazyListState1 = LazyListStateKt.rememberLazyListState(0, 0, ((s)o1), 0, 3);
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 0x20) != 0) {
                    v3 &= 0xFFF8FFFF;
                }
                w2 = w0;
                lazyListState1 = lazyListState0;
                v4 = v3;
            }
            ((s)o1).endDefaults();
            boolean z2 = A.areEqual(v0, t.INSTANCE);
            if((0x380000 & v4) == 0x100000) {
                z1 = true;
            }
            Object object0 = ((s)o1).rememberedValue();
            if(z1 || object0 == o.Companion.getEmpty()) {
                object0 = new b(l0, 1);
                ((s)o1).updateRememberedValue(object0);
            }
            CafePullRefreshKt.CafePullRefreshContent(w2, false, z2, ((a)object0), null, androidx.compose.runtime.internal.b.rememberComposableLambda(0x35B9906F, true, new i(lazyListState1, userSideMenu0, map0, z, l0), ((s)o1), 54), ((s)o1), v4 & 14 | 0x30000, 18);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            lazyListState1 = lazyListState0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new c(w1, userSideMenu0, v0, z, map0, lazyListState1, l0, v1, v2, 6));
        }
    }

    public static final void a(LazyListScope lazyListScope0, OcafeSideMenuSection ocafeSideMenuSection0, List list0, boolean z, boolean z1, boolean z2, l l0) {
        LazyListScope.item$default(lazyListScope0, null, null, androidx.compose.runtime.internal.b.composableLambdaInstance(2093558762, true, new j(ocafeSideMenuSection0, z1, z, l0, list0, z2)), 3, null);
    }
}

