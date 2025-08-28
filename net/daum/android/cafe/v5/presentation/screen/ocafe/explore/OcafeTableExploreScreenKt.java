package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import U7.a;
import U7.p;
import U7.q;
import Vc.t0;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.w;
import java.util.Iterator;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.v5.presentation.screen.composable.common.H;
import net.daum.android.cafe.v5.presentation.screen.composable.util.l;
import net.daum.android.cafe.v5.presentation.screen.composable.util.m;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.K;

public abstract class OcafeTableExploreScreenKt {
    public static final void OcafeTableExploreScreen(w w0, C c0, a a0, a a1, p p0, q q0, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(c0, "uiState");
        A.checkNotNullParameter(a0, "onRetry");
        A.checkNotNullParameter(a1, "onClickScrollTop");
        A.checkNotNullParameter(p0, "rankingContent");
        A.checkNotNullParameter(q0, "categoryContent");
        o o1 = ((s)o0).startRestartGroup(0xDFA0A2B0);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((v & 0x40) == 0 ? ((s)o1).changed(c0) : ((s)o1).changedInstance(c0)) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(a1) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            Object object0 = ((s)o1).consume(m.getLocalNavigator());
            Object object1 = ((s)o1).consume(TiaraSectionKt.getLocalTiaraSection());
            boolean z = (v2 & 0x70) == 0x20 || (v2 & 0x40) != 0 && ((s)o1).changedInstance(c0);
            Object object2 = ((s)o1).rememberedValue();
            if(z || object2 == o.Companion.getEmpty()) {
                object2 = new r(c0, 0);
                ((s)o1).updateRememberedValue(object2);
            }
            PagerState pagerState0 = PagerStateKt.rememberPagerState(0, 0.0f, ((a)object2), ((s)o1), 0, 3);
            Object object3 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object3 == n0.getEmpty()) {
                object3 = N1.derivedStateOf(new r(pagerState0, 1));
                ((s)o1).updateRememberedValue(object3);
            }
            Object object4 = ((a2)object3).getValue();
            boolean z1 = (v2 & 0x70) == 0x20 || (v2 & 0x40) != 0 && ((s)o1).changedInstance(c0);
            boolean z2 = ((s)o1).changed(pagerState0);
            Object object5 = ((s)o1).rememberedValue();
            if((z1 | z2) != 0 || object5 == n0.getEmpty()) {
                object5 = new p(c0, pagerState0, null) {
                    final PagerState $pagerState;
                    final C $uiState;
                    int I$0;
                    int I$1;
                    Object L$0;
                    int label;

                    {
                        this.$uiState = c0;
                        this.$pagerState = pagerState0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreScreenKt.OcafeTableExploreScreen.1.1(this.$uiState, this.$pagerState, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreScreenKt.OcafeTableExploreScreen.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                Integer integer0 = this.$uiState.getDefaultCategoryId();
                                if(integer0 != null) {
                                    int v = (int)integer0;
                                    int v1 = 0;
                                    Iterator iterator0 = this.$uiState.getTabsState().getItems().iterator();
                                    while(true) {
                                        if(!iterator0.hasNext()) {
                                            v1 = -1;
                                            break;
                                        }
                                        Object object2 = iterator0.next();
                                        if(((y)object2) instanceof net.daum.android.cafe.v5.presentation.screen.ocafe.explore.w && ((net.daum.android.cafe.v5.presentation.screen.ocafe.explore.w)(((y)object2))).getCategory().getId() == v) {
                                            break;
                                        }
                                        ++v1;
                                    }
                                    if(v1 >= 0) {
                                        this.L$0 = null;
                                        this.I$0 = v;
                                        this.I$1 = v1;
                                        this.label = 1;
                                        if(PagerState.scrollToPage$default(this.$pagerState, v1, 0.0f, this, 2, null) == object1) {
                                            return object1;
                                        }
                                    }
                                    return L.INSTANCE;
                                }
                                return L.INSTANCE;
                            }
                            case 1: {
                                SnapshotStateList snapshotStateList0 = (SnapshotStateList)this.L$0;
                                kotlin.r.throwOnFailure(object0);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                };
                ((s)o1).updateRememberedValue(object5);
            }
            EffectsKt.LaunchedEffect(object4, ((p)object5), ((s)o1), 0);
            SurfaceKt.Surface-T9BRK9s(null, null, 0L, 0L, 0.0f, 0.0f, null, b.rememberComposableLambda(0x8EF07A35, true, new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.s(w2, c0, pagerState0, ((net.daum.android.cafe.external.tiara.n)object1), a1, ((l)object0), a0, p0, q0), ((s)o1), 54), ((s)o1), 0xC00000, 0x7F);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new hd.a(w1, c0, a0, a1, p0, q0, v, v1));
        }
    }

    public static final void a(BoxScopeInstance boxScopeInstance0, boolean z, a a0, a a1, String s, o o0, int v) {
        String s1;
        o o1 = ((s)o0).startRestartGroup(0x349CCD6E);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(boxScopeInstance0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(a1) ? 0x800 : 0x400);
        }
        if(((v1 | 0x6000) & 9363) != 9362 || !((s)o1).getSkipping()) {
            H.CafeCircleFloatingButton-TN_CM5M(boxScopeInstance0.align(SizeKt.size-3ABfNKs(w.Companion, 60.0f), g.Companion.getBottomEnd()), PaddingKt.PaddingValues-0680j_4(8.0f), 5.0f, (z ? a0 : a1), b.rememberComposableLambda(829155608, true, new t0(2, null, z), o1, 54), o1, 25008, 0);
            s1 = null;
        }
        else {
            ((s)o1).skipToGroupEnd();
            s1 = s;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new K(boxScopeInstance0, z, a0, a1, s1, v));
        }
    }
}

