package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import Tc.n;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.platform.W0;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import androidx.room.S;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.popular.read.b;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.FandomCafe;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.RecommendFanCafe;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem;
import net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.composable.d;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.composable.e;
import net.daum.android.cafe.v5.presentation.screen.otable.home.latest.B;

public final class d0 implements q {
    public final int b;
    public final a c;
    public final l d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public d0(LazyListState lazyListState0, n n0, a a0, a a1, l l0, l l1, Integer integer0) {
        this.b = 1;
        super();
        this.f = lazyListState0;
        this.g = n0;
        this.c = a0;
        this.h = a1;
        this.d = l0;
        this.e = l1;
        this.i = integer0;
    }

    public d0(HomeRecommendFanCafeItem homeRecommendFanCafeItem0, SnapshotStateList snapshotStateList0, l l0, A0 a00, a a0, l l1, l l2) {
        this.b = 0;
        super();
        this.f = homeRecommendFanCafeItem0;
        this.g = snapshotStateList0;
        this.d = l0;
        this.i = a00;
        this.c = a0;
        this.e = l1;
        this.h = l2;
    }

    public d0(CafeScrollableState cafeScrollableState0, n n0, a a0, b b0, List list0, l l0, a a1) {
        this.b = 2;
        super();
        this.f = cafeScrollableState0;
        this.g = n0;
        this.c = a0;
        this.e = b0;
        this.h = list0;
        this.d = l0;
        this.i = a1;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((G)object0), "$this$HomeLayout");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                HomeRecommendFanCafeItem homeRecommendFanCafeItem0 = (HomeRecommendFanCafeItem)this.f;
                A0 a00 = (A0)this.i;
                RecommendFanCafe homeRecommendFanCafeItem$RecommendFanCafe0 = (RecommendFanCafe)s0.getOrNull(homeRecommendFanCafeItem0.getRecommendFanCafes(), a00.getIntValue());
                if(homeRecommendFanCafeItem$RecommendFanCafe0 == null) {
                    ((s)(((o)object1))).startReplaceGroup(0xBF7AED16);
                }
                else {
                    ((s)(((o)object1))).startReplaceGroup(0xBF7AED17);
                    f0.b(SizeKt.fillMaxWidth$default(PaddingKt.padding-VpY3zN4$default(w.Companion, Wc.l.INSTANCE.getHorizontalPadding-D9Ej5fM(), 0.0f, 2, null), 0.0f, 1, null), homeRecommendFanCafeItem$RecommendFanCafe0, ((l)this.h), ((s)(((o)object1))), 6);
                }
                ((s)(((o)object1))).endReplaceGroup();
                w w2 = SizeKt.fillMaxWidth$default(PaddingKt.padding-VpY3zN4(w.Companion, Wc.l.INSTANCE.getHorizontalPadding-D9Ej5fM(), 24.0f), 0.0f, 1, null);
                SnapshotStateList snapshotStateList0 = (SnapshotStateList)this.g;
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(snapshotStateList0, 10));
                for(Object object5: snapshotStateList0) {
                    arrayList0.add(((FandomCafe)homeRecommendFanCafeItem0.getFandomCafes().get(((Number)object5).intValue())));
                }
                f0.c(w2, arrayList0, this.d, ((o)object1), 6);
                t t0 = w.Companion;
                w w3 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
                boolean z4 = ((s)(((o)object1))).changed(a00);
                boolean z5 = ((s)(((o)object1))).changedInstance(homeRecommendFanCafeItem0);
                boolean z6 = ((s)(((o)object1))).changed(snapshotStateList0);
                a a1 = this.c;
                boolean z7 = ((s)(((o)object1))).changed(a1);
                Object object6 = ((s)(((o)object1))).rememberedValue();
                if((z4 | z5 | z6 | z7) != 0 || object6 == o.Companion.getEmpty()) {
                    net.daum.android.cafe.activity.myfeed.subscribe.q q0 = new net.daum.android.cafe.activity.myfeed.subscribe.q(1, homeRecommendFanCafeItem0, snapshotStateList0, a1, a00);
                    ((s)(((o)object1))).updateRememberedValue(q0);
                    object6 = q0;
                }
                f0.e(w3, ((a)object6), ((s)(((o)object1))), 6);
                if(homeRecommendFanCafeItem0.getStarArticles().isEmpty()) {
                    ((s)(((o)object1))).startReplaceGroup(-1086079382);
                }
                else {
                    ((s)(((o)object1))).startReplaceGroup(0xBF8A0930);
                    f0.i(SizeKt.fillMaxWidth$default(PaddingKt.padding-VpY3zN4$default(t0, Wc.l.INSTANCE.getHorizontalPadding-D9Ej5fM(), 0.0f, 2, null), 0.0f, 1, null), homeRecommendFanCafeItem0.getStarArticles(), ((l)this.e), ((s)(((o)object1))), 6);
                }
                ((s)(((o)object1))).endReplaceGroup();
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((C)object0), "$this$CafePullRefreshContent");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                androidx.compose.ui.input.nestedscroll.a a2 = W0.rememberNestedScrollInteropConnection(null, ((o)object1), 0, 1);
                w w4 = androidx.compose.ui.input.nestedscroll.b.nestedScroll$default(w.Companion, a2, null, 2, null);
                a a3 = (a)this.h;
                boolean z8 = ((s)(((o)object1))).changed(a3);
                Object object7 = ((s)(((o)object1))).rememberedValue();
                if(z8 || object7 == o.Companion.getEmpty()) {
                    object7 = new S(a3, 7);
                    ((s)(((o)object1))).updateRememberedValue(object7);
                }
                androidx.compose.runtime.internal.a a4 = androidx.compose.runtime.internal.b.rememberComposableLambda(0x6E3C29A5, true, new d(((Integer)this.i), 0), ((s)(((o)object1))), 54);
                l l1 = this.d;
                boolean z9 = ((s)(((o)object1))).changed(l1);
                l l2 = (l)this.e;
                boolean z10 = ((s)(((o)object1))).changed(l2);
                Object object8 = ((s)(((o)object1))).rememberedValue();
                if((z9 | z10) != 0 || object8 == o.Companion.getEmpty()) {
                    object8 = new e(l1, l2, 0);
                    ((s)(((o)object1))).updateRememberedValue(object8);
                }
                net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.e.CafePagingLazyColumn(w4, null, ((LazyListState)this.f), ((n)this.g), this.c, null, null, ((l)object7), a4, ((p)object8), ((s)(((o)object1))), 0x6000000, 98);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((C)object0), "$this$CafePullRefreshContent");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w w0 = SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null);
                CafeScrollableState cafeScrollableState0 = (CafeScrollableState)this.f;
                boolean z = ((s)(((o)object1))).changedInstance(cafeScrollableState0);
                Object object3 = ((s)(((o)object1))).rememberedValue();
                if(z || object3 == o.Companion.getEmpty()) {
                    object3 = new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.p(cafeScrollableState0, 1);
                    ((s)(((o)object1))).updateRememberedValue(object3);
                }
                w w1 = androidx.compose.ui.input.nestedscroll.b.nestedScroll$default(w0, net.daum.android.cafe.v5.presentation.screen.composable.util.o.rememberCafeNestedScrollInteropConnection(null, ((a)object3), ((s)(((o)object1))), 0, 1), null, 2, null);
                LazyListState lazyListState0 = cafeScrollableState0.getLazyListState();
                l l0 = this.d;
                androidx.compose.runtime.internal.a a0 = androidx.compose.runtime.internal.b.rememberComposableLambda(0x4F30D336, true, new B(l0, ((a)this.i)), ((s)(((o)object1))), 54);
                b b0 = (b)this.e;
                boolean z1 = ((s)(((o)object1))).changed(b0);
                List list0 = (List)this.h;
                boolean z2 = ((s)(((o)object1))).changedInstance(list0);
                boolean z3 = ((s)(((o)object1))).changed(l0);
                Object object4 = ((s)(((o)object1))).rememberedValue();
                if((z1 | z2 | z3) != 0 || object4 == o.Companion.getEmpty()) {
                    object4 = new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.C(l0, list0, b0);
                    ((s)(((o)object1))).updateRememberedValue(object4);
                }
                net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.e.CafePagingLazyColumn(w1, null, lazyListState0, ((n)this.g), null, false, this.c, null, null, null, a0, ((p)object4), ((s)(((o)object1))), 0, 6, 946);
                return L.INSTANCE;
            }
        }
    }
}

