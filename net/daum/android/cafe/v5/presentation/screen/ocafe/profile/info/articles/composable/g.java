package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.composable;

import Tc.n;
import U7.a;
import U7.l;
import android.content.Context;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.w;
import hd.p;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.k;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.v5.presentation.screen.composable.common.CafePullRefreshKt;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.G;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.z;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.d0;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.f;
import u0.h;

public abstract class g {
    public static final void OcafeProfilePostListContent(w w0, Integer integer0, n n0, LazyListState lazyListState0, a a0, a a1, l l0, l l1, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(n0, "postItems");
        A.checkNotNullParameter(lazyListState0, "listState");
        A.checkNotNullParameter(a0, "onRefresh");
        A.checkNotNullParameter(a1, "onLoadMore");
        A.checkNotNullParameter(l0, "onClickPost");
        A.checkNotNullParameter(l1, "onClickComment");
        o o1 = ((s)o0).startRestartGroup(-1515068569);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(integer0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(n0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(lazyListState0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x4000 : 0x2000);
        }
        if((v & 0x30000) == 0) {
            v2 |= (((s)o1).changedInstance(a1) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(l1) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v2) != 4793490 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            CafePullRefreshKt.CafePullRefreshContent(w2, false, n0.isLoading(), a0, null, b.rememberComposableLambda(0x26837C1E, true, new d0(lazyListState0, n0, a1, a0, l0, l1, integer0), o1, 54), o1, v2 & 14 | 0x30000 | v2 >> 3 & 0x1C00, 18);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, integer0, n0, lazyListState0, a0, a1, l0, l1, v, v1));
        }
    }

    public static final void OcafeProfilePostListScreen(w w0, f f0, LazyListState lazyListState0, a a0, a a1, l l0, l l1, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(f0, "uiState");
        A.checkNotNullParameter(lazyListState0, "listState");
        A.checkNotNullParameter(a0, "onRefresh");
        A.checkNotNullParameter(a1, "onLoadMore");
        A.checkNotNullParameter(l0, "onClickPost");
        A.checkNotNullParameter(l1, "onClickComment");
        o o1 = ((s)o0).startRestartGroup(100826748);
        if((v1 & 1) != 0) {
            v2 = v | 6;
            w1 = w0;
        }
        else if((v & 6) == 0) {
            w1 = w0;
            v2 = (((s)o1).changed(w1) ? 4 : 2) | v;
        }
        else {
            w1 = w0;
            v2 = v;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(f0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(lazyListState0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(a1) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(l1) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w1 : w.Companion;
            g.OcafeProfilePostListContent(w2, f0.getCount(), f0.getPostItems(), lazyListState0, a0, a1, l0, l1, o1, v2 & 14 | v2 << 3 & 0x1C00 | 0xE000 & v2 << 3 | 0x70000 & v2 << 3 | 0x380000 & v2 << 3 | v2 << 3 & 0x1C00000, 0);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new G(w1, f0, lazyListState0, a0, a1, l0, l1, v, v1, 1));
        }
    }

    public static final void a(int v, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(-879602122);
        if((((v1 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1) & 3) != 2 || !((s)o1).getSkipping()) {
            Context context0 = (Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            z.OcafeSortingItem(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), null, U.toAnnotatedString(k.getTemplateMessage(context0, Z0.OcafeProfileInfoFragment_written_article_count, new String[]{x.toHexColor(h.getColor(context0, Q0.type_red)), x.getFormattedCount(v)})), ((s)o1), 6, 2);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Wc.s(v, v1, 5));
        }
    }
}

