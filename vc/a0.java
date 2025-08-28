package Vc;

import Tc.n;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.U2;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.e;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.composable.common.CafePullRefreshKt;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;
import ud.c;

public abstract class a0 {
    public static final void HomeListContent(w w0, U2 u20, LazyListState lazyListState0, n n0, String s, boolean z, boolean z1, l l0, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(u20, "scrollBehavior");
        A.checkNotNullParameter(lazyListState0, "lazyListState");
        A.checkNotNullParameter(n0, "lazyPagingItems");
        A.checkNotNullParameter(s, "itemsKey");
        A.checkNotNullParameter(l0, "onListAction");
        o o1 = ((s)o0).startRestartGroup(1484232406);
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
            v2 |= (((s)o1).changed(lazyListState0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(n0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x4000 : 0x2000);
        }
        if((v & 0x30000) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v2 |= (((s)o1).changed(z1) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v2) != 4793490 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            boolean z2 = n0.isLoading();
            Object object0 = ((s)o1).rememberedValue();
            if((0x1C00000 & v2) == 0x800000 || object0 == o.Companion.getEmpty()) {
                object0 = new i(l0, 1);
                ((s)o1).updateRememberedValue(object0);
            }
            CafePullRefreshKt.CafePullRefreshContent(w2, z1, z2, ((a)object0), null, b.rememberComposableLambda(0xD286F3F, true, new X(u20, lazyListState0, n0, l0, s, z), ((s)o1), 54), ((s)o1), v2 & 14 | 0x30000 | v2 >> 15 & 0x70, 16);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Y(w1, u20, lazyListState0, n0, s, z, z1, l0, v, v1));
        }
    }

    public static final void a(l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xA0A27318);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(l0) ? 4 : 2) | v : v;
        if((v1 & 3) != 2 || !((s)o1).getSkipping()) {
            List list0 = h0.listOf(new Triple[]{new Triple("내카페", "즐겨찾기한 카페와 게시판 방문", new Vc.w(MainTab.MY_CAFE)), new Triple("테이블", "가입과 등업없이 자유로운 공간", new Vc.w(MainTab.OCAFE)), new Triple("실시간 인기글", "지금 이 시간 제일 핫한  글", new Vc.w(MainTab.POPULAR)), new Triple("내피드", "관심있는 게시글만 쏙쏙 모아보기", new Vc.w(MainTab.MY_FEED)), new Triple("내소식", "놓치면 안되는 중요 알림과 쪽지", new Vc.w(MainTab.MY_NOTICE))});
            t t0 = w.Companion;
            w w0 = PaddingKt.padding-qDBjuR0$default(BackgroundKt.background-bw27NRU$default(t0, c.INSTANCE.getColors(o1, 6).getBg1White(o1, 0), null, 2, null), 0.0f, 27.0f, 0.0f, 30.0f, 5, null);
            d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v2 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = androidx.compose.ui.n.materializeModifier(((s)o1), w0);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p0);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            w w2 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
            w w3 = BoxScopeInstance.INSTANCE.align(w2, d0.getCenter());
            e e0 = d0.getCenterHorizontally();
            boolean z = ((s)o1).changed(list0);
            Object object0 = ((s)o1).rememberedValue();
            if((z | (v1 & 14) == 4) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new O(list0, l0, 0);
                ((s)o1).updateRememberedValue(object0);
            }
            LazyDslKt.LazyColumn(w3, null, null, false, null, e0, null, false, ((l)object0), ((s)o1), 0x30000, 0xDE);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U(v, 0, l0));
        }
    }

    public static final void access$HomeErrorContent(l l0, o o0, int v) {
        a0.a(l0, o0, v);
    }
}

