package bd;

import Fa.v;
import Tc.n;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.W0;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import androidx.room.S;
import com.google.common.base.z;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.domain.model.OtableRankingInfoModel;
import net.daum.android.cafe.v5.presentation.model.OtableExploreItem;
import net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.e;
import net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafeHorizontalPagerKt;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.y;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.composable.d;

public final class b implements q {
    public final int b;
    public final l c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public b(l l0, OtableExploreItem otableExploreItem0, OtableRankingInfoModel otableRankingInfoModel0, p p0, p p1, l l1) {
        this.b = 0;
        super();
        this.c = l0;
        this.e = otableExploreItem0;
        this.f = otableRankingInfoModel0;
        this.g = p0;
        this.h = p1;
        this.d = l1;
    }

    public b(LazyListState lazyListState0, n n0, a a0, a a1, l l0, Integer integer0) {
        this.b = 2;
        super();
        this.d = lazyListState0;
        this.e = n0;
        this.f = a0;
        this.g = a1;
        this.c = l0;
        this.h = integer0;
    }

    public b(w w0, List list0, PagerState pagerState0, l l0, l l1, net.daum.android.cafe.external.tiara.n n0) {
        this.b = 1;
        super();
        this.e = w0;
        this.f = list0;
        this.g = pagerState0;
        this.c = l0;
        this.d = l1;
        this.h = n0;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((G)object0), "$this$OcafeMainCard");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t t0 = w.Companion;
                w w1 = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), null, false, 3, null);
                s s0 = (s)(((o)object1));
                Object object5 = s0.rememberedValue();
                androidx.compose.runtime.n n0 = o.Companion;
                if(object5 == n0.getEmpty()) {
                    object5 = new bd.a(1);
                    s0.updateRememberedValue(object5);
                }
                w w2 = androidx.compose.ui.semantics.q.semantics(w1, true, ((l)object5));
                l l1 = this.c;
                boolean z2 = s0.changed(l1);
                OtableExploreItem otableExploreItem0 = (OtableExploreItem)this.e;
                boolean z3 = s0.changedInstance(otableExploreItem0);
                Object object6 = s0.rememberedValue();
                if((z2 | z3) != 0 || object6 == n0.getEmpty()) {
                    object6 = new Aa.b(17, l1, otableExploreItem0);
                    s0.updateRememberedValue(object6);
                }
                w w3 = I.buttonClickable-Vn3bF5k$default(w2, null, null, ((a)object6), 3, null);
                n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), s0, 0);
                int v = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
                w w4 = androidx.compose.ui.n.materializeModifier(s0, w3);
                f f1 = androidx.compose.ui.node.g.Companion;
                a a2 = f1.getConstructor();
                if(s0.getApplier() == null) {
                    k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a2);
                }
                else {
                    s0.useNode();
                }
                p p0 = z.e(f1, s0, n00, s0, f0);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v)) {
                    z.w(v, s0, v, p0);
                }
                Updater.set-impl(s0, w4, f1.getSetModifier());
                h.OtableExploreInfo(null, ((OtableRankingInfoModel)this.f), otableExploreItem0, ((p)this.g), ((p)this.h), s0, 0, 1);
                List list0 = otableExploreItem0.getRecentPosts();
                if(otableExploreItem0.isCertified() || list0.isEmpty()) {
                    s0.startReplaceGroup(0x9AC3E321);
                }
                else {
                    s0.startReplaceGroup(-1696000310);
                    bd.k.OtableExploreNewPosts(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), ((l)this.d), list0, s0, 6, 0);
                }
                s0.endReplaceGroup();
                s0.endNode();
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((G)object0), "$this$OcafeMainCard");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w w5 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(((w)this.e), 0.0f, 1, null), 0.0f, 0.0f, 0.0f, 24.0f, 7, null);
                O0 o00 = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, 8.0f, 7, null);
                androidx.compose.runtime.internal.a a3 = androidx.compose.runtime.internal.b.rememberComposableLambda(-340925358, true, new v(this.c, 7, ((l)this.d), ((net.daum.android.cafe.external.tiara.n)this.h)), ((o)object1), 54);
                CafeHorizontalPagerKt.CafeHorizontalPagerWithIndicator-PfoAEA0(w5, ((List)this.f), ((PagerState)this.g), o00, null, 0.0f, a3, ((o)object1), 0x180C00, 0x30);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((C)object0), "$this$CafePullRefreshContent");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w w0 = androidx.compose.ui.input.nestedscroll.b.nestedScroll$default(SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null), W0.rememberNestedScrollInteropConnection(null, ((o)object1), 0, 1), null, 2, null);
                a a0 = (a)this.g;
                boolean z = ((s)(((o)object1))).changed(a0);
                Object object3 = ((s)(((o)object1))).rememberedValue();
                if(z || object3 == o.Companion.getEmpty()) {
                    object3 = new S(a0, 9);
                    ((s)(((o)object1))).updateRememberedValue(object3);
                }
                androidx.compose.runtime.internal.a a1 = androidx.compose.runtime.internal.b.rememberComposableLambda(0x5DDD1CBF, true, new d(((Integer)this.h), 1), ((s)(((o)object1))), 54);
                l l0 = this.c;
                boolean z1 = ((s)(((o)object1))).changed(l0);
                Object object4 = ((s)(((o)object1))).rememberedValue();
                if(z1 || object4 == o.Companion.getEmpty()) {
                    object4 = new y(l0, 3);
                    ((s)(((o)object1))).updateRememberedValue(object4);
                }
                e.CafePagingLazyColumn(w0, null, ((LazyListState)this.d), ((n)this.e), ((a)this.f), null, null, ((l)object3), a1, ((p)object4), ((s)(((o)object1))), 0x6000000, 98);
                return L.INSTANCE;
            }
        }
    }
}

