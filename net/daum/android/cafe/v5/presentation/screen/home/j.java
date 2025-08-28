package net.daum.android.cafe.v5.presentation.screen.home;

import Fa.Y;
import Tc.n;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import Vc.a0;
import Vc.o0;
import Vc.z0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.U2;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import androidx.room.S;
import com.google.common.base.z;
import dev.chrisbanes.haze.f;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.activity.popular.read.b;
import net.daum.android.cafe.v5.presentation.model.home.HomeTopItem;
import net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.e;
import net.daum.android.cafe.v5.presentation.screen.ocafe.latest.h;
import net.daum.android.cafe.v5.presentation.screen.ocafe.latest.r;
import ud.c;

public final class j implements q {
    public final int b;
    public final l c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;

    public j(U2 u20, LazyListState lazyListState0, n n0, a a0, a a1, String s, b b0, l l0) {
        this.b = 2;
        super();
        this.i = u20;
        this.j = lazyListState0;
        this.e = n0;
        this.f = a0;
        this.g = a1;
        this.d = s;
        this.h = b0;
        this.c = l0;
    }

    public j(o o0, w w0, s s0, l l0, net.daum.android.cafe.external.tiara.n n0, U2 u20, LazyListState lazyListState0, l l1) {
        this.b = 0;
        super();
        this.e = o0;
        this.f = w0;
        this.g = s0;
        this.c = l0;
        this.h = n0;
        this.i = u20;
        this.j = lazyListState0;
        this.d = l1;
    }

    public j(h h0, a a0, a a1, b b0, l l0, l l1, l l2, l l3) {
        this.b = 1;
        super();
        this.e = h0;
        this.f = a0;
        this.g = a1;
        this.h = b0;
        this.c = l0;
        this.d = l1;
        this.i = l2;
        this.j = l3;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        switch(this.b) {
            case 0: {
                int v = (int)(((Integer)object2));
                A.checkNotNullParameter(((O0)object0), "paddingValues");
                if((v & 6) == 0) {
                    v |= (((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).changed(((O0)object0)) ? 4 : 2);
                }
                if((v & 19) == 18 && ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t t0 = w.Companion;
                w w1 = SizeKt.fillMaxSize$default(t0, 0.0f, 1, null);
                o o0 = (o)this.e;
                w w2 = f.haze(w1, o0.getHazeState(), o0.getHazeStyle());
                d d0 = g.Companion;
                n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                int v1 = k.getCurrentCompositeKeyHash(((androidx.compose.runtime.o)object1), 0);
                androidx.compose.runtime.s s1 = (androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1));
                F f0 = s1.getCurrentCompositionLocalMap();
                w w3 = androidx.compose.ui.n.materializeModifier(s1, w2);
                androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
                a a1 = f1.getConstructor();
                if(s1.getApplier() == null) {
                    k.invalidApplier();
                }
                s1.startReusableNode();
                if(s1.getInserting()) {
                    s1.createNode(a1);
                }
                else {
                    s1.useNode();
                }
                p p0 = z.e(f1, s1, n00, s1, f0);
                if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v1)) {
                    z.w(v1, s1, v1, p0);
                }
                Updater.set-impl(s1, w3, f1.getSetModifier());
                s s2 = (s)this.g;
                HomeTopItem homeTopItem0 = s2.getTopItem();
                boolean z4 = s2.isTopThemeNight();
                boolean z5 = o0.isTopAnimationPlaying();
                l l1 = this.c;
                boolean z6 = s1.changed(l1);
                net.daum.android.cafe.external.tiara.n n0 = (net.daum.android.cafe.external.tiara.n)this.h;
                boolean z7 = s1.changed(n0);
                Object object5 = s1.rememberedValue();
                if((z6 | z7) != 0 || object5 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object5 = new u(4, l1, n0);
                    s1.updateRememberedValue(object5);
                }
                z0.HomeTopContent(homeTopItem0, z4, z5, ((a)object5), s1, 0);
                w w4 = BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.f.clip(SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(PaddingKt.padding(t0, ((O0)object0)), 0.0f, 0.0f, 0.0f, Z.h.dimensionResource(R0.tab_bar_height_default, s1, 0), 7, null), 0.0f, 1, null), B.k.RoundedCornerShape-a9UjIt4$default(24.0f, 24.0f, 0.0f, 0.0f, 12, null)), c.INSTANCE.getColors(s1, 6).getBgFeed(s1, 0), null, 2, null);
                n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                int v2 = k.getCurrentCompositeKeyHash(s1, 0);
                F f2 = s1.getCurrentCompositionLocalMap();
                w w5 = androidx.compose.ui.n.materializeModifier(s1, w4);
                a a2 = f1.getConstructor();
                if(s1.getApplier() == null) {
                    k.invalidApplier();
                }
                s1.startReusableNode();
                if(s1.getInserting()) {
                    s1.createNode(a2);
                }
                else {
                    s1.useNode();
                }
                p p1 = z.e(f1, s1, n01, s1, f2);
                if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v2)) {
                    z.w(v2, s1, v2, p1);
                }
                Updater.set-impl(s1, w5, f1.getSetModifier());
                boolean z8 = s2.isLoggedIn();
                boolean z9 = o0.getScrollExpanded();
                a0.HomeListContent(null, ((U2)this.i), ((LazyListState)this.j), s2.getHomeItems(), s2.getHomeItemsKey(), z8, z9, ((l)this.d), s1, 0, 1);
                s1.endNode();
                s1.endNode();
                n0 n02 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                int v3 = k.getCurrentCompositeKeyHash(s1, 0);
                F f3 = s1.getCurrentCompositionLocalMap();
                w w6 = androidx.compose.ui.n.materializeModifier(s1, ((w)this.f));
                a a3 = f1.getConstructor();
                if(s1.getApplier() == null) {
                    k.invalidApplier();
                }
                s1.startReusableNode();
                if(s1.getInserting()) {
                    s1.createNode(a3);
                }
                else {
                    s1.useNode();
                }
                p p2 = z.e(f1, s1, n02, s1, f3);
                if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v3)) {
                    z.w(v3, s1, v3, p2);
                }
                Updater.set-impl(s1, w6, f1.getSetModifier());
                o0.HomeNavigationBar(o0.isNavThemeNight(), s2.isSettingBadgeOn(), s2.isSearchTooltipVisible(), false, l1, s1, 0, 8);
                s1.endNode();
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((C)object0), "$this$CafePullRefreshContent");
                if((((int)(((Integer)object2))) & 17) == 16 && ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w w7 = SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null);
                n n1 = ((h)this.e).getLatestPostItems();
                a a4 = (a)this.g;
                boolean z10 = ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).changed(a4);
                Object object6 = ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).rememberedValue();
                if(z10 || object6 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object6 = new r(a4, 2);
                    ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).updateRememberedValue(object6);
                }
                b b1 = (b)this.h;
                boolean z11 = ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).changed(b1);
                l l2 = this.c;
                boolean z12 = ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).changed(l2);
                l l3 = (l)this.d;
                boolean z13 = ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).changed(l3);
                l l4 = (l)this.i;
                boolean z14 = ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).changed(l4);
                l l5 = (l)this.j;
                boolean z15 = ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).changed(l5);
                Object object7 = ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).rememberedValue();
                if((z11 | z12 | z13 | z14 | z15) != 0 || object7 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object7 = new Y(b1, l2, l3, l4, l5, 4);
                    ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).updateRememberedValue(object7);
                }
                e.CafePagingLazyColumn(w7, null, null, n1, ((a)this.f), null, null, ((l)object6), null, ((p)object7), ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))), 6, 358);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((C)object0), "$this$CafePullRefreshContent");
                if((((int)(((Integer)object2))) & 17) == 16 && ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w w0 = androidx.compose.ui.input.nestedscroll.b.nestedScroll$default(SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null), ((U2)this.i).getNestedScrollConnection(), null, 2, null);
                a a0 = (a)this.g;
                boolean z = ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).changed(a0);
                Object object3 = ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).rememberedValue();
                if(z || object3 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object3 = new S(a0, 6);
                    ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).updateRememberedValue(object3);
                }
                String s = (String)this.d;
                boolean z1 = ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).changed(s);
                b b0 = (b)this.h;
                boolean z2 = ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).changed(b0);
                l l0 = this.c;
                boolean z3 = ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).changed(l0);
                Object object4 = ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).rememberedValue();
                if((z1 | z2 | z3) != 0 || object4 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object4 = new A9.c(12, s, b0, l0);
                    ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))).updateRememberedValue(object4);
                }
                e.CafePagingLazyColumn(w0, null, ((LazyListState)this.j), ((n)this.e), ((a)this.f), null, null, ((l)object3), null, ((p)object4), ((androidx.compose.runtime.s)(((androidx.compose.runtime.o)object1))), 0, 354);
                return L.INSTANCE;
            }
        }
    }
}

