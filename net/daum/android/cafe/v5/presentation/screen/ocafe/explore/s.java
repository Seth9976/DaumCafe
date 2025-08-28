package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import U7.a;
import U7.p;
import U7.q;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.popular.read.b;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.presentation.screen.composable.cafe.d;
import net.daum.android.cafe.v5.presentation.screen.composable.common.CafePullRefreshKt;
import net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafeHorizontalPagerKt;
import net.daum.android.cafe.v5.presentation.screen.composable.util.l;
import net.daum.android.cafe.v5.presentation.screen.home.j;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import ud.c;

public final class s implements p {
    public final int b;
    public final a c;
    public final a d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final h j;
    public final h k;

    public s(w w0, C c0, PagerState pagerState0, n n0, a a0, l l0, a a1, p p0, q q0) {
        this.b = 0;
        super();
        this.e = w0;
        this.f = c0;
        this.g = pagerState0;
        this.h = n0;
        this.c = a0;
        this.i = l0;
        this.d = a1;
        this.j = p0;
        this.k = q0;
    }

    public s(net.daum.android.cafe.v5.presentation.screen.ocafe.latest.h h0, a a0, a a1, a a2, b b0, U7.l l0, U7.l l1, U7.l l2, U7.l l3) {
        this.b = 1;
        super();
        this.e = h0;
        this.c = a0;
        this.d = a1;
        this.f = a2;
        this.g = b0;
        this.h = l0;
        this.i = l1;
        this.j = l2;
        this.k = l3;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if(this.b != 0) {
            if((((int)(((Integer)object1))) & 3) == 2 && ((androidx.compose.runtime.s)(((o)object0))).getSkipping()) {
                ((androidx.compose.runtime.s)(((o)object0))).skipToGroupEnd();
                return L.INSTANCE;
            }
            w w0 = SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null);
            boolean z = ((net.daum.android.cafe.v5.presentation.screen.ocafe.latest.h)this.e).getLatestPostItems().isLoading();
            androidx.compose.runtime.internal.a a0 = androidx.compose.runtime.internal.b.rememberComposableLambda(0xD20D29C, true, new j(((net.daum.android.cafe.v5.presentation.screen.ocafe.latest.h)this.e), this.d, ((a)this.f), ((b)this.g), ((U7.l)this.h), ((U7.l)this.i), ((U7.l)this.j), ((U7.l)this.k)), ((o)object0), 54);
            CafePullRefreshKt.CafePullRefreshContent(w0, false, z, this.c, null, a0, ((o)object0), 0x30006, 18);
            return L.INSTANCE;
        }
        if((((int)(((Integer)object1))) & 3) == 2 && ((androidx.compose.runtime.s)(((o)object0))).getSkipping()) {
            ((androidx.compose.runtime.s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        w w1 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(((w)this.e), 0.0f, 1, null), c.INSTANCE.getColors(((o)object0), 6).getBgFeed(((o)object0), 0), null, 2, null);
        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
        int v = k.getCurrentCompositeKeyHash(((o)object0), 0);
        androidx.compose.runtime.s s0 = (androidx.compose.runtime.s)(((o)object0));
        F f0 = s0.getCurrentCompositionLocalMap();
        w w2 = androidx.compose.ui.n.materializeModifier(s0, w1);
        f f1 = androidx.compose.ui.node.g.Companion;
        a a1 = f1.getConstructor();
        if(s0.getApplier() == null) {
            k.invalidApplier();
        }
        s0.startReusableNode();
        if(s0.getInserting()) {
            s0.createNode(a1);
        }
        else {
            s0.useNode();
        }
        p p0 = z.e(f1, s0, n00, s0, f0);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v)) {
            z.w(v, s0, v, p0);
        }
        Updater.set-impl(s0, w2, f1.getSetModifier());
        BoxScopeInstance boxScopeInstance0 = BoxScopeInstance.INSTANCE;
        C c0 = (C)this.f;
        ErrorLayoutType errorLayoutType0 = c0.getTabsState().errorLayout();
        if(errorLayoutType0 == ErrorLayoutType.NONE) {
            s0.startReplaceGroup(0xA3124E0B);
            SnapshotStateList snapshotStateList0 = c0.getTabsState().getItems();
            n n0 = (n)this.h;
            boolean z1 = s0.changed(n0);
            Object object2 = s0.rememberedValue();
            if(z1 || object2 == o.Companion.getEmpty()) {
                object2 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.n(n0, 2);
                s0.updateRememberedValue(object2);
            }
            androidx.compose.runtime.internal.a a2 = androidx.compose.runtime.internal.b.rememberComposableLambda(0xCC66835F, true, new t(((q)this.k), ((p)this.j)), s0, 54);
            CafeHorizontalPagerKt.CafeHorizontalPagerWithScrollableTabs-WSk2ftU(null, snapshotStateList0, ((PagerState)this.g), 0.0f, null, null, 2, null, ((U7.l)object2), net.daum.android.cafe.v5.presentation.screen.ocafe.explore.a.INSTANCE.getLambda$-649180351$app_prodRelease(), a2, s0, 0x30180000, 6, 0xB9);
            boolean z2 = c0.getFloatingButtonType() == TableExploreFloatingButtonType.ScrollTop;
            boolean z3 = s0.changed(n0);
            l l0 = (l)this.i;
            boolean z4 = s0.changedInstance(l0);
            Object object3 = s0.rememberedValue();
            if((z3 | z4) != 0 || object3 == o.Companion.getEmpty()) {
                object3 = new u(n0, l0);
                s0.updateRememberedValue(object3);
            }
            OcafeTableExploreScreenKt.a(boxScopeInstance0, z2, this.c, ((a)object3), null, s0, 6);
        }
        else {
            s0.startReplaceGroup(0xA32FA694);
            w w3 = SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null);
            a a3 = this.d;
            boolean z5 = s0.changed(a3);
            Object object4 = s0.rememberedValue();
            if(z5 || object4 == o.Companion.getEmpty()) {
                object4 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.n(a3, 3);
                s0.updateRememberedValue(object4);
            }
            d.CafeErrorLayout(w3, errorLayoutType0, ((U7.l)object4), s0, 6, 0);
        }
        s0.endReplaceGroup();
        s0.endNode();
        return L.INSTANCE;
    }
}

