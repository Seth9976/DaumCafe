package net.daum.android.cafe.v5.presentation.screen.otable.details.composable;

import Tc.l;
import U7.a;
import Wc.m;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.w;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.composable.common.CafePullRefreshKt;
import net.daum.android.cafe.v5.presentation.screen.otable.details.v;

public abstract class c {
    public static final void OtableSuspendProfileListContent(w w0, l l0, LazyListState lazyListState0, a a0, U7.l l1, U7.l l2, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(l0, "suspendProfileList");
        A.checkNotNullParameter(lazyListState0, "listState");
        A.checkNotNullParameter(a0, "onRefresh");
        A.checkNotNullParameter(l1, "onClickProfileItem");
        A.checkNotNullParameter(l2, "onClickUnsuspend");
        o o1 = ((s)o0).startRestartGroup(20435691);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(l0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(lazyListState0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(l1) ? 0x4000 : 0x2000);
        }
        if((v & 0x30000) == 0) {
            v2 |= (((s)o1).changedInstance(l2) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            CafePullRefreshKt.CafePullRefreshContent(w2, false, l0.isLoading(), a0, null, b.rememberComposableLambda(0x8F2255D4, true, new m(lazyListState0, l0, l1, l2, 5), o1, 54), o1, v2 & 14 | 0x30000 | v2 & 0x1C00, 18);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new hd.a(w1, l0, lazyListState0, a0, l1, l2, v, v1, 6));
        }
    }

    public static final void OtableSuspendProfileListScreen(w w0, v v0, LazyListState lazyListState0, a a0, U7.l l0, U7.l l1, o o0, int v1, int v2) {
        w w1;
        int v3;
        A.checkNotNullParameter(v0, "uiState");
        A.checkNotNullParameter(lazyListState0, "listState");
        A.checkNotNullParameter(a0, "onRefresh");
        A.checkNotNullParameter(l0, "onClickProfileItem");
        A.checkNotNullParameter(l1, "onClickUnsuspend");
        o o1 = ((s)o0).startRestartGroup(0x2DC13DCC);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(v0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(lazyListState0) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(l1) ? 0x20000 : 0x10000);
        }
        if((74899 & v3) != 74898 || !((s)o1).getSkipping()) {
            w1 = (v2 & 1) == 0 ? w0 : w.Companion;
            c.OtableSuspendProfileListContent(w1, v0.getSuspendProfileList(), lazyListState0, a0, l0, l1, o1, v3 & 0x7FF8E, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new hd.a(w1, v0, lazyListState0, a0, l0, l1, v1, v2, 5));
        }
    }
}

