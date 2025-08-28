package net.daum.android.cafe.v5.presentation.screen.otable.home.popular;

import Tc.n;
import U7.a;
import U7.l;
import Z.k;
import android.content.Context;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.v5.presentation.screen.composable.common.CafePullRefreshKt;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.G;
import net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState;
import u0.h;

public abstract class o {
    public static final void OtablePopularPostScreen(w w0, p p0, CafeScrollableState cafeScrollableState0, a a0, a a1, l l0, androidx.compose.runtime.o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(p0, "uiState");
        A.checkNotNullParameter(cafeScrollableState0, "scrollState");
        A.checkNotNullParameter(a0, "onRefresh");
        A.checkNotNullParameter(a1, "onLoadMore");
        A.checkNotNullParameter(l0, "onPopularPostAction");
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(-1269079318);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(cafeScrollableState0) ? 0x100 : 0x80);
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
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            w1 = (v1 & 1) == 0 ? w0 : w.Companion;
            o.a(w1, cafeScrollableState0, p0.getPostCount(), p0.getPopularPosts(), p0.getBlockedProfileIds(), a0, a1, l0, o1, v2 & 14 | v2 >> 3 & 0x70 | 0x70000 & v2 << 6 | 0x380000 & v2 << 6 | v2 << 6 & 0x1C00000);
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new hd.a(w1, p0, cafeScrollableState0, a0, a1, l0, v, v1, 7));
        }
    }

    public static final void a(w w0, CafeScrollableState cafeScrollableState0, int v, n n0, List list0, a a0, a a1, l l0, androidx.compose.runtime.o o0, int v1) {
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(0x36D6107E);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(cafeScrollableState0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v2 |= (((s)o1).changed(n0) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(list0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v2 |= (((s)o1).changedInstance(a1) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v1) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v2) != 4793490 || !((s)o1).getSkipping()) {
            CafePullRefreshKt.CafePullRefreshContent(w0, false, n0.isLoading(), a0, b.INSTANCE.getLambda$-103597354$app_prodRelease(), androidx.compose.runtime.internal.b.rememberComposableLambda(0xF1B79E35, true, new net.daum.android.cafe.v5.presentation.screen.otable.home.popular.l(cafeScrollableState0, n0, a1, a0, list0, l0, v), o1, 54), o1, v2 & 14 | 0x36000 | v2 >> 6 & 0x1C00, 2);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new G(w0, cafeScrollableState0, v, n0, list0, a0, a1, l0, v1));
        }
    }

    public static final void b(w w0, androidx.compose.runtime.o o0, int v, int v1) {
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(1301170547);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v2 & 19) != 18 || !((s)o1).getSkipping()) {
            Context context0 = (Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            String s = z.getDecimalFormatString(v);
            String s1 = k.stringResource(Z0.OtableHomeFragment_popular_item_count, new Object[]{v}, ((s)o1), 0);
            A.checkNotNull(s);
            net.daum.android.cafe.v5.presentation.screen.composable.ocafe.w.OcafeResultFilterItem(w0, null, U.toAnnotatedString(U.fromHtml$default(U.setFontColor(s1, s, h.getColor(context0, Q0.type_red)), null, 1, null)), null, ((s)o1), v2 & 14, 10);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.cafe.a(w0, v, v1, 4));
        }
    }
}

