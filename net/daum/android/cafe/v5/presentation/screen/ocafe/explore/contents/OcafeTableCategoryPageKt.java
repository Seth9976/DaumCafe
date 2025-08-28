package net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents;

import Tc.n;
import U7.a;
import U7.l;
import U7.p;
import Yb.f;
import Yb.g;
import androidx.compose.foundation.layout.SizeKt;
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
import java.util.List;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.v5.presentation.base.L;
import net.daum.android.cafe.v5.presentation.model.OtableExploreItem;
import net.daum.android.cafe.v5.presentation.screen.composable.common.C;
import net.daum.android.cafe.v5.presentation.screen.otable.TableFavoriteStateInfo;

public abstract class OcafeTableCategoryPageKt {
    public static final void OcafeTableCategoryPage(w w0, net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.w w1, boolean z, l l0, l l1, l l2, a a0, a a1, p p0, p p1, o o0, int v, int v1) {
        s s0;
        w w5;
        int v4;
        w w2;
        int v2;
        A.checkNotNullParameter(w1, "uiState");
        A.checkNotNullParameter(l0, "onScrolled");
        A.checkNotNullParameter(l1, "onClickTable");
        A.checkNotNullParameter(l2, "onClickPost");
        A.checkNotNullParameter(a0, "onRefreshTables");
        A.checkNotNullParameter(a1, "onFetchMoreTables");
        A.checkNotNullParameter(p0, "onClickFavorite");
        A.checkNotNullParameter(p1, "onClickSubscribe");
        o o1 = ((s)o0).startRestartGroup(0xA5161DB1);
        if((v1 & 1) != 0) {
            v2 = v | 6;
            w2 = w0;
        }
        else if((v & 6) == 0) {
            w2 = w0;
            v2 = (((s)o1).changed(w2) ? 4 : 2) | v;
        }
        else {
            w2 = w0;
            v2 = v;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(w1) ? 0x20 : 16);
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
            v2 |= (((s)o1).changedInstance(a0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(a1) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(p1) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((s)o1).getSkipping()) {
            w w3 = (v1 & 1) == 0 ? w2 : w.Companion;
            int v3 = 1;
            w w4 = SizeKt.fillMaxSize$default(w3, 0.0f, 1, null);
            n n0 = w1.getPagingItems();
            if((0x70000000 & v2) != 0x20000000) {
                v3 = 0;
            }
            Object object0 = ((s)o1).rememberedValue();
            if((((v2 & 0xE000) == 0x4000 ? 1 : 0) | ((v2 & 0x70000) == 0x20000 ? 1 : 0) | ((0xE000000 & v2) == 0x4000000 ? 1 : 0) | v3) != 0 || object0 == o.Companion.getEmpty()) {
                v4 = v2;
                w5 = w3;
                c c0 = new c(l1, l2, p0, p1, 0);
                s0 = (s)o1;
                s0.updateRememberedValue(c0);
                object0 = c0;
            }
            else {
                v4 = v2;
                w5 = w3;
                s0 = (s)o1;
            }
            OcafeTableExploreContentsKt.OcafeTableExploreContents(w4, n0, z, l0, a0, a1, ((p)object0), s0, v4 >> 6 & 0x70000 | (v4 & 0x1F80 | v4 >> 6 & 0xE000), 0);
            w2 = w5;
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new C(w2, w1, z, l0, l1, l2, a0, a1, p0, p1, v, v1));
        }
    }

    public static final void OcafeTableCategoryPageRoute(w w0, net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.l l0, boolean z, l l1, TableFavoriteStateInfo tableFavoriteStateInfo0, a a0, l l2, l l3, p p0, p p1, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(l0, "viewModel");
        A.checkNotNullParameter(l1, "onScrolled");
        A.checkNotNullParameter(a0, "onFavoriteChangeApplied");
        A.checkNotNullParameter(l2, "onClickPost");
        A.checkNotNullParameter(l3, "onClickTable");
        A.checkNotNullParameter(p0, "onClickFavorite");
        A.checkNotNullParameter(p1, "onClickSubscribe");
        o o1 = ((s)o0).startRestartGroup(0xF5051CCE);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(l1) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= (((v & 0x8000) == 0 ? ((s)o1).changed(tableFavoriteStateInfo0) : ((s)o1).changedInstance(tableFavoriteStateInfo0)) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(l2) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(l3) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(p1) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            a2 a20 = L.collectAsStateWithLifecycle(l0, null, null, o1, v2 >> 3 & 14, 3);
            g g0 = ((f)FlowKt.collectAsStateWithLifecycle(l0.getLoginStateFlow(), null, null, o1, 0, 3).getValue()).getData();
            boolean z1 = ((s)o1).changedInstance(l0);
            Object object0 = ((s)o1).rememberedValue();
            if(z1 || object0 == o.Companion.getEmpty()) {
                object0 = new p(l0, null) {
                    final net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.l $viewModel;
                    int label;

                    {
                        this.$viewModel = l0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryPageKt.OcafeTableCategoryPageRoute.1.1(this.$viewModel, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryPageKt.OcafeTableCategoryPageRoute.1.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        this.$viewModel.refresh();
                        return kotlin.L.INSTANCE;
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            EffectsKt.LaunchedEffect(g0, ((p)object0), ((s)o1), 0);
            int v3 = 1;
            boolean z2 = (v2 & 0xE000) == 0x4000 || (v2 & 0x8000) != 0 && ((s)o1).changedInstance(tableFavoriteStateInfo0);
            boolean z3 = ((s)o1).changedInstance(l0);
            if((v2 & 0x70000) != 0x20000) {
                v3 = 0;
            }
            Object object1 = ((s)o1).rememberedValue();
            if((z2 | z3 | v3) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new p(tableFavoriteStateInfo0, l0, a0, null) {
                    final TableFavoriteStateInfo $changedFavoriteState;
                    final a $onFavoriteChangeApplied;
                    final net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.l $viewModel;
                    int label;

                    {
                        this.$changedFavoriteState = tableFavoriteStateInfo0;
                        this.$viewModel = l0;
                        this.$onFavoriteChangeApplied = a0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryPageKt.OcafeTableCategoryPageRoute.2.1(this.$changedFavoriteState, this.$viewModel, this.$onFavoriteChangeApplied, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryPageKt.OcafeTableCategoryPageRoute.2.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        TableFavoriteStateInfo tableFavoriteStateInfo0 = this.$changedFavoriteState;
                        if(tableFavoriteStateInfo0 != null) {
                            this.$viewModel.changeFavoriteState(tableFavoriteStateInfo0);
                            this.$onFavoriteChangeApplied.invoke();
                        }
                        return kotlin.L.INSTANCE;
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            EffectsKt.LaunchedEffect(tableFavoriteStateInfo0, ((p)object1), ((s)o1), v2 >> 12 & 14);
            net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.w w3 = (net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.w)a20.getValue();
            boolean z4 = ((s)o1).changedInstance(l0);
            Object object2 = ((s)o1).rememberedValue();
            if(z4 || object2 == o.Companion.getEmpty()) {
                object2 = new e(l0, 0);
                ((s)o1).updateRememberedValue(object2);
            }
            boolean z5 = ((s)o1).changedInstance(l0);
            Object object3 = ((s)o1).rememberedValue();
            if(z5 || object3 == o.Companion.getEmpty()) {
                object3 = new e(l0, 1);
                ((s)o1).updateRememberedValue(object3);
            }
            OcafeTableCategoryPageKt.OcafeTableCategoryPage(w2, w3, z, l1, l3, l2, ((a)object2), ((a)object3), p0, p1, ((s)o1), v2 & 8078 | v2 >> 9 & 0xE000 | v2 >> 3 & 0x70000 | 0xE000000 & v2 | v2 & 0x70000000, 0);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new C(w1, l0, z, l1, tableFavoriteStateInfo0, a0, l2, l3, p0, p1, v, v1));
        }
    }

    public static final void useCategoryTableItems(LazyListScope lazyListScope0, List list0, l l0, l l1, p p0, p p1) {
        A.checkNotNullParameter(lazyListScope0, "<this>");
        A.checkNotNullParameter(list0, "items");
        A.checkNotNullParameter(l0, "onClickTable");
        A.checkNotNullParameter(l1, "onClickPost");
        A.checkNotNullParameter(p0, "onClickFavorite");
        A.checkNotNullParameter(p1, "onClickSubscribe");
        ((LazyListIntervalContent)lazyListScope0).items(list0.size(), new l(new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.d(0), list0) {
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
            final p $onClickFavorite$inlined;
            final l $onClickPost$inlined;
            final p $onClickSubscribe$inlined;
            final l $onClickTable$inlined;

            {
                this.$items = list0;
                this.$onClickPost$inlined = l0;
                this.$onClickTable$inlined = l1;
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
                Object object0 = this.$items.get(v);
                ((s)o0).startReplaceGroup(690904106);
                bd.d.OtableExploreContent(null, false, null, ((OtableExploreItem)object0), this.$onClickPost$inlined, this.$onClickTable$inlined, this.$onClickFavorite$inlined, this.$onClickSubscribe$inlined, ((s)o0), 0, 7);
                ((s)o0).endReplaceGroup();
            }
        }));
    }
}

