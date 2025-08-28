package net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents;

import Tc.n;
import U7.a;
import U7.l;
import U7.p;
import Yb.f;
import Yb.g;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.w;
import androidx.lifecycle.D0;
import androidx.lifecycle.J0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import java.util.List;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.v5.presentation.base.L;
import net.daum.android.cafe.v5.presentation.model.OtableExploreRankingItem;
import net.daum.android.cafe.v5.presentation.screen.composable.common.C;
import net.daum.android.cafe.v5.presentation.screen.otable.TableFavoriteStateInfo;

public abstract class OcafeTableRankingPageKt {
    public static final void OcafeTableRankingPage(w w0, x x0, boolean z, l l0, l l1, l l2, p p0, p p1, a a0, a a1, o o0, int v, int v1) {
        w w1;
        s s0;
        int v3;
        int v2;
        A.checkNotNullParameter(x0, "uiState");
        A.checkNotNullParameter(l0, "onScrolled");
        A.checkNotNullParameter(l1, "onClickTable");
        A.checkNotNullParameter(l2, "onClickPost");
        A.checkNotNullParameter(p0, "onClickFavorite");
        A.checkNotNullParameter(p1, "onClickSubscribe");
        A.checkNotNullParameter(a0, "onRefreshTables");
        A.checkNotNullParameter(a1, "onFetchMoreTables");
        o o1 = ((s)o0).startRestartGroup(0x675F2253);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(x0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(l1) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(l2) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(p1) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(a1) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            n n0 = x0.getPagingItems();
            Object object0 = ((s)o1).rememberedValue();
            if((((v2 & 0xE000) == 0x4000 ? 1 : 0) | ((v2 & 0x70000) == 0x20000 ? 1 : 0) | ((0x380000 & v2) == 0x100000 ? 1 : 0) | ((0x1C00000 & v2) == 0x800000 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                v3 = v2;
                s0 = (s)o1;
                c c0 = new c(l1, l2, p0, p1, 1);
                s0.updateRememberedValue(c0);
                object0 = c0;
            }
            else {
                v3 = v2;
                s0 = (s)o1;
            }
            OcafeTableExploreContentsKt.OcafeTableExploreContents(w2, n0, z, l0, a0, a1, ((p)object0), s0, v3 >> 12 & 0x70000 | (v3 & 8078 | v3 >> 12 & 0xE000), 0);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new C(w1, x0, z, l0, l1, l2, p0, p1, a0, a1, v, v1));
        }
    }

    public static final void OcafeTableRankingPageRoute(w w0, net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.s s0, TableFavoriteStateInfo tableFavoriteStateInfo0, a a0, l l0, l l1, p p0, p p1, boolean z, l l2, o o0, int v, int v1) {
        net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.s s2;
        w w1;
        w w2;
        int v3;
        net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.s s1;
        int v2;
        A.checkNotNullParameter(a0, "onFavoriteChangeApplied");
        A.checkNotNullParameter(l0, "onClickPost");
        A.checkNotNullParameter(l1, "onClickTable");
        A.checkNotNullParameter(p0, "onClickFavorite");
        A.checkNotNullParameter(p1, "onClickSubscribe");
        A.checkNotNullParameter(l2, "onScrolled");
        o o1 = ((s)o0).startRestartGroup(0xAEA0A2E2);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            if((v1 & 2) == 0) {
                s1 = s0;
                v3 = ((s)o1).changedInstance(s1) ? 0x20 : 16;
            }
            else {
                s1 = s0;
                v3 = 16;
            }
            v2 |= v3;
        }
        else {
            s1 = s0;
        }
        if((v & 0x180) == 0) {
            v2 |= (((v & 0x200) == 0 ? ((s)o1).changed(tableFavoriteStateInfo0) : ((s)o1).changedInstance(tableFavoriteStateInfo0)) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(l1) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(p1) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(l2) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((s)o1).getSkipping()) {
            s s3 = (s)o1;
            s3.startDefaults();
            if((v & 1) == 0 || s3.getDefaultsInvalid()) {
                w w3 = (v1 & 1) == 0 ? w0 : w.Companion;
                if((v1 & 2) == 0) {
                    w2 = w3;
                }
                else {
                    s3.startReplaceableGroup(0x70B323C8);
                    P0 p00 = androidx.lifecycle.viewmodel.compose.a.INSTANCE.getCurrent(s3, androidx.lifecycle.viewmodel.compose.a.$stable);
                    if(p00 == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    J0 j00 = i1.a.createHiltViewModelFactory(p00, s3, 0);
                    s3.startReplaceableGroup(0x671A9C9B);
                    n1.c c0 = p00 instanceof r ? ((r)p00).getDefaultViewModelCreationExtras() : n1.a.INSTANCE;
                    D0 d00 = androidx.lifecycle.viewmodel.compose.c.viewModel(net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.s.class, p00, null, j00, c0, s3, 0x9048, 0);
                    s3.endReplaceableGroup();
                    s3.endReplaceableGroup();
                    v2 &= 0xFFFFFF8F;
                    w2 = w3;
                    s1 = (net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.s)d00;
                }
            }
            else {
                s3.skipToGroupEnd();
                if((v1 & 2) != 0) {
                    v2 &= 0xFFFFFF8F;
                }
                w2 = w0;
            }
            s3.endDefaults();
            a2 a20 = L.collectAsStateWithLifecycle(s1, null, null, s3, v2 >> 3 & 14, 3);
            g g0 = ((f)FlowKt.collectAsStateWithLifecycle(s1.getLoginStateFlow(), null, null, s3, 0, 3).getValue()).getData();
            boolean z1 = s3.changedInstance(s1);
            Object object0 = s3.rememberedValue();
            if(z1 || object0 == o.Companion.getEmpty()) {
                object0 = new p(s1, null) {
                    final net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.s $viewModel;
                    int label;

                    {
                        this.$viewModel = s0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingPageKt.OcafeTableRankingPageRoute.1.1(this.$viewModel, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingPageKt.OcafeTableRankingPageRoute.1.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        kotlin.r.throwOnFailure(object0);
                        this.$viewModel.refresh();
                        return kotlin.L.INSTANCE;
                    }
                };
                s3.updateRememberedValue(object0);
            }
            EffectsKt.LaunchedEffect(g0, ((p)object0), s3, 0);
            boolean z2 = (v2 & 0x380) == 0x100 || (v2 & 0x200) != 0 && s3.changedInstance(tableFavoriteStateInfo0);
            boolean z3 = s3.changedInstance(s1);
            Object object1 = s3.rememberedValue();
            if((z2 | z3 | ((v2 & 0x1C00) == 0x800 ? 1 : 0)) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new p(tableFavoriteStateInfo0, s1, a0, null) {
                    final TableFavoriteStateInfo $changedFavoriteState;
                    final a $onFavoriteChangeApplied;
                    final net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.s $viewModel;
                    int label;

                    {
                        this.$changedFavoriteState = tableFavoriteStateInfo0;
                        this.$viewModel = s0;
                        this.$onFavoriteChangeApplied = a0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingPageKt.OcafeTableRankingPageRoute.2.1(this.$changedFavoriteState, this.$viewModel, this.$onFavoriteChangeApplied, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingPageKt.OcafeTableRankingPageRoute.2.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        kotlin.r.throwOnFailure(object0);
                        TableFavoriteStateInfo tableFavoriteStateInfo0 = this.$changedFavoriteState;
                        if(tableFavoriteStateInfo0 != null) {
                            this.$viewModel.changeFavoriteState(tableFavoriteStateInfo0);
                            this.$onFavoriteChangeApplied.invoke();
                        }
                        return kotlin.L.INSTANCE;
                    }
                };
                s3.updateRememberedValue(object1);
            }
            EffectsKt.LaunchedEffect(tableFavoriteStateInfo0, ((p)object1), s3, v2 >> 6 & 14);
            Object object2 = a20.getValue();
            boolean z4 = s3.changedInstance(s1);
            Object object3 = s3.rememberedValue();
            if(z4 || object3 == o.Companion.getEmpty()) {
                object3 = new q(s1, 0);
                s3.updateRememberedValue(object3);
            }
            boolean z5 = s3.changedInstance(s1);
            Object object4 = s3.rememberedValue();
            if(z5 || object4 == o.Companion.getEmpty()) {
                object4 = new q(s1, 1);
                s3.updateRememberedValue(object4);
            }
            s2 = s1;
            OcafeTableRankingPageKt.OcafeTableRankingPage(w2, ((x)object2), z, l2, l1, l0, p0, p1, ((a)object3), ((a)object4), s3, v2 >> 18 & 0x380 | v2 & 14 | v2 >> 18 & 0x1C00 | v2 >> 3 & 0xE000 | 0x70000 & v2 << 3 | 0x380000 & v2 | 0x1C00000 & v2, 0);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            s2 = s1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new C(w1, s2, tableFavoriteStateInfo0, a0, l0, l1, p0, p1, z, l2, v, v1));
        }
    }

    public static final void useRankingTableItems(LazyListScope lazyListScope0, List list0, l l0, l l1, p p0, p p1) {
        A.checkNotNullParameter(lazyListScope0, "<this>");
        A.checkNotNullParameter(list0, "items");
        A.checkNotNullParameter(l0, "onCLickTable");
        A.checkNotNullParameter(l1, "onClickPost");
        A.checkNotNullParameter(p0, "onClickFavorite");
        A.checkNotNullParameter(p1, "onClickSubscribe");
        ((LazyListIntervalContent)lazyListScope0).items(list0.size(), new l(new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.d(1), list0) {
            final List $items;
            final p $key;

            {
                this.$key = p0;
                this.$items = list0;
                super(1);
            }

            public final Object invoke(int v) {
                Object object0 = this.$items.get(v);
                return this.$key.invoke(v, object0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }, new l(list0) {
            final List $items;

            {
                this.$items = list0;
                super(1);
            }

            public final Object invoke(int v) {
                this.$items.get(v);
                return null;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }, b.composableLambdaInstance(0xBEF78951, true, new U7.r(list0, l1, l0, p0, p1) {
            final List $items;
            final l $onCLickTable$inlined;
            final p $onClickFavorite$inlined;
            final l $onClickPost$inlined;
            final p $onClickSubscribe$inlined;

            {
                this.$items = list0;
                this.$onClickPost$inlined = l0;
                this.$onCLickTable$inlined = l1;
                this.$onClickFavorite$inlined = p0;
                this.$onClickSubscribe$inlined = p1;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((androidx.compose.foundation.lazy.b)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return kotlin.L.INSTANCE;
            }

            public final void invoke(androidx.compose.foundation.lazy.b b0, int v, o o0, int v1) {
                int v2 = (v1 & 6) == 0 ? (((s)o0).changed(b0) ? 4 : 2) | v1 : v1;
                if((v1 & 0x30) == 0) {
                    v2 |= (((s)o0).changed(v) ? 0x20 : 16);
                }
                if((v2 & 0x93) == 0x92 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                OtableExploreRankingItem otableExploreRankingItem0 = (OtableExploreRankingItem)this.$items.get(v);
                ((s)o0).startReplaceGroup(0x5E4A23BB);
                bd.d.OtableExploreContent(null, false, otableExploreRankingItem0.getRankingInfo(), otableExploreRankingItem0.getTable(), this.$onClickPost$inlined, this.$onCLickTable$inlined, this.$onClickFavorite$inlined, this.$onClickSubscribe$inlined, ((s)o0), 0, 3);
                ((s)o0).endReplaceGroup();
            }
        }));
    }
}

