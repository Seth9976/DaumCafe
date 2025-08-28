package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.composable;

import Fa.X;
import Tc.l;
import U7.a;
import android.content.Context;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.w;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.k;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.v5.presentation.screen.composable.common.CafePullRefreshKt;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.z;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.d;
import u0.h;

public abstract class b {
    public static final void OcafeProfileCreatedTablesContent(w w0, l l0, int v, LazyListState lazyListState0, a a0, U7.l l1, o o0, int v1, int v2) {
        w w1;
        int v3;
        A.checkNotNullParameter(l0, "tableItems");
        A.checkNotNullParameter(lazyListState0, "listState");
        A.checkNotNullParameter(a0, "onRefresh");
        A.checkNotNullParameter(l1, "onClickTable");
        o o1 = ((s)o0).startRestartGroup(1450473520);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(l0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(lazyListState0) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x30000) == 0) {
            v3 |= (((s)o1).changedInstance(l1) ? 0x20000 : 0x10000);
        }
        if((74899 & v3) != 74898 || !((s)o1).getSkipping()) {
            w w2 = (v2 & 1) == 0 ? w0 : w.Companion;
            CafePullRefreshKt.CafePullRefreshContent(w2, false, l0.isLoading(), a0, null, androidx.compose.runtime.internal.b.rememberComposableLambda(2005348185, true, new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.composable.a(lazyListState0, l0, a0, l1, v, 1), o1, 54), o1, v3 & 14 | 0x30000 | v3 >> 3 & 0x1C00, 18);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.composable.b(w1, l0, v, lazyListState0, a0, l1, v1, v2, 1));
        }
    }

    public static final void OcafeProfileCreatedTablesScreen(d d0, LazyListState lazyListState0, a a0, U7.l l0, o o0, int v) {
        A.checkNotNullParameter(d0, "uiState");
        A.checkNotNullParameter(lazyListState0, "listState");
        A.checkNotNullParameter(a0, "onRefresh");
        A.checkNotNullParameter(l0, "onClickTable");
        o o1 = ((s)o0).startRestartGroup(0x2E61227);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(d0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(lazyListState0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v1 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            b.OcafeProfileCreatedTablesContent(null, d0.getTableItems(), d0.getTableCreateMaxCount(), lazyListState0, a0, l0, o1, v1 << 6 & 0x7FC00, 1);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new X(d0, lazyListState0, a0, l0, v, 11));
        }
    }

    public static final void a(int v, int v1, o o0, int v2) {
        o o1 = ((s)o0).startRestartGroup(1570660429);
        int v3 = (v2 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v3 |= (((s)o1).changed(v1) ? 0x20 : 16);
        }
        if((v3 & 19) != 18 || !((s)o1).getSkipping()) {
            Context context0 = (Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            z.OcafeSortingItem(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), null, U.toAnnotatedString(k.getTemplateMessage(context0, Z0.OcafeProfileInfoFragment_created_table_count, new String[]{x.toHexColor(h.getColor(context0, Q0.type_red)), x.getFormattedCount(v), x.getFormattedCount(v1)})), ((s)o1), 6, 2);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.activity.search.main.k(v, v1, v2, 3));
        }
    }
}

