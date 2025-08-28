package androidx.compose.foundation.pager;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import Z7.B;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.layout.P;
import androidx.compose.foundation.lazy.layout.Q;
import androidx.compose.foundation.lazy.layout.k0;
import androidx.compose.foundation.lazy.layout.u;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.snapshots.k;
import androidx.compose.ui.e;
import androidx.compose.ui.f;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.c;
import g0.d;
import g0.v;
import java.util.List;
import java.util.Map;
import kotlin.collections.G0;
import kotlinx.coroutines.V;

public abstract class PagerMeasurePolicyKt {
    public static final p rememberPagerMeasurePolicy-8u0NR3k(a a0, PagerState pagerState0, O0 o00, boolean z, Orientation orientation0, int v, float f, j j0, e e0, f f1, androidx.compose.foundation.gestures.snapping.p p0, V v1, a a1, o o0, int v2, int v3) {
        int v4 = ((v2 & 0x70 ^ 0x30) <= 0x20 || !((s)o0).changed(pagerState0)) && (v2 & 0x30) != 0x20 ? 0 : 1;
        int v5 = ((v2 & 0x380 ^ 0x180) <= 0x100 || !((s)o0).changed(o00)) && (v2 & 0x180) != 0x100 ? 0 : 1;
        int v6 = ((v2 & 0x1C00 ^ 0xC00) <= 0x800 || !((s)o0).changed(z)) && (v2 & 0xC00) != 0x800 ? 0 : 1;
        int v7 = ((0xE000 & v2 ^ 0x6000) <= 0x4000 || !((s)o0).changed(orientation0)) && (v2 & 0x6000) != 0x4000 ? 0 : 1;
        int v8 = ((0xE000000 & v2 ^ 0x6000000) <= 0x4000000 || !((s)o0).changed(e0)) && (v2 & 0x6000000) != 0x4000000 ? 0 : 1;
        int v9 = ((0x70000000 & v2 ^ 0x30000000) <= 0x20000000 || !((s)o0).changed(f1)) && (v2 & 0x30000000) != 0x20000000 ? 0 : 1;
        int v10 = ((0x380000 & v2 ^ 0x180000) <= 0x100000 || !((s)o0).changed(f)) && (v2 & 0x180000) != 0x100000 ? 0 : 1;
        int v11 = ((0x1C00000 & v2 ^ 0xC00000) <= 0x800000 || !((s)o0).changed(j0)) && (v2 & 0xC00000) != 0x800000 ? 0 : 1;
        int v12 = ((v3 & 14 ^ 6) <= 4 || !((s)o0).changed(p0)) && (v3 & 6) != 4 ? 0 : 1;
        int v13 = ((v3 & 0x380 ^ 0x180) <= 0x100 || !((s)o0).changed(a1)) && (v3 & 0x180) != 0x100 ? 0 : 1;
        int v14 = ((0x70000 & v2 ^ 0x30000) <= 0x20000 || !((s)o0).changed(v)) && (v2 & 0x30000) != 0x20000 ? 0 : 1;
        boolean z1 = ((s)o0).changed(v1);
        Object object0 = ((s)o0).rememberedValue();
        if((v13 | (v4 | v5 | v6 | v7 | v8 | v9 | v10 | v11 | v12) | v14 | z1) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new p(pagerState0, orientation0, o00, z, f, j0, a0, a1, f1, e0, v, p0, v1) {
                final int $beyondViewportPageCount;
                final O0 $contentPadding;
                final V $coroutineScope;
                final e $horizontalAlignment;
                final a $itemProviderLambda;
                final Orientation $orientation;
                final a $pageCount;
                final j $pageSize;
                final float $pageSpacing;
                final boolean $reverseLayout;
                final androidx.compose.foundation.gestures.snapping.p $snapPosition;
                final PagerState $state;
                final f $verticalAlignment;

                {
                    this.$state = pagerState0;
                    this.$orientation = orientation0;
                    this.$contentPadding = o00;
                    this.$reverseLayout = z;
                    this.$pageSpacing = f;
                    this.$pageSize = j0;
                    this.$itemProviderLambda = a0;
                    this.$pageCount = a1;
                    this.$verticalAlignment = f1;
                    this.$horizontalAlignment = e0;
                    this.$beyondViewportPageCount = v;
                    this.$snapPosition = p0;
                    this.$coroutineScope = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke-0kLqBqw(((P)object0), ((c)object1).unbox-impl());
                }

                public final t invoke-0kLqBqw(P p0, long v) {
                    int v15;
                    l l3;
                    int v14;
                    long v12;
                    int v7;
                    int v2;
                    int v1;
                    k0.attachToScope-impl(this.$state.getMeasurementScopeInvalidator-zYiylxw$foundation_release());
                    Orientation orientation0 = Orientation.Vertical;
                    boolean z = this.$orientation == orientation0;
                    androidx.compose.foundation.t.checkScrollableContainerConstraints-K40F9xA(v, (z ? orientation0 : Orientation.Horizontal));
                    if(z) {
                        LayoutDirection layoutDirection0 = ((Q)p0).getLayoutDirection();
                        v1 = ((Q)p0).roundToPx-0680j_4(this.$contentPadding.calculateLeftPadding-u2uoSUM(layoutDirection0));
                    }
                    else {
                        LayoutDirection layoutDirection1 = ((Q)p0).getLayoutDirection();
                        v1 = ((Q)p0).roundToPx-0680j_4(PaddingKt.calculateStartPadding(this.$contentPadding, layoutDirection1));
                    }
                    if(z) {
                        LayoutDirection layoutDirection2 = ((Q)p0).getLayoutDirection();
                        v2 = ((Q)p0).roundToPx-0680j_4(this.$contentPadding.calculateRightPadding-u2uoSUM(layoutDirection2));
                    }
                    else {
                        LayoutDirection layoutDirection3 = ((Q)p0).getLayoutDirection();
                        v2 = ((Q)p0).roundToPx-0680j_4(PaddingKt.calculateEndPadding(this.$contentPadding, layoutDirection3));
                    }
                    int v3 = ((Q)p0).roundToPx-0680j_4(this.$contentPadding.calculateTopPadding-D9Ej5fM());
                    int v4 = ((Q)p0).roundToPx-0680j_4(this.$contentPadding.calculateBottomPadding-D9Ej5fM());
                    int v5 = v3 + v4;
                    int v6 = v1 + v2;
                    if(z && !this.$reverseLayout) {
                        v7 = v3;
                    }
                    else if(!z || !this.$reverseLayout) {
                        v7 = z || this.$reverseLayout ? v2 : v1;
                    }
                    else {
                        v7 = v4;
                    }
                    int v8 = (z ? v5 : v6) - v7;
                    long v9 = d.offset-NN6Ew-U(v, -v6, -v5);
                    this.$state.setDensity$foundation_release(((Q)p0));
                    int v10 = ((Q)p0).roundToPx-0680j_4(this.$pageSpacing);
                    int v11 = z ? c.getMaxHeight-impl(v) - v5 : c.getMaxWidth-impl(v) - v6;
                    if(this.$reverseLayout && v11 <= 0) {
                        if(!z) {
                            v1 += v11;
                        }
                        if(z) {
                            v3 += v11;
                        }
                    }
                    v12 = v.IntOffset(v1, v3);
                    int v13 = B.coerceAtLeast(this.$pageSize.calculateMainAxisPageSize(((Q)p0), v11, v10), 0);
                    this.$state.setPremeasureConstraints-BRTryo0$foundation_release(d.Constraints$default(0, (this.$orientation == orientation0 ? c.getMaxWidth-impl(v9) : v13), 0, (this.$orientation == orientation0 ? v13 : c.getMaxHeight-impl(v9)), 5, null));
                    PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider0 = (PagerLazyLayoutItemProvider)this.$itemProviderLambda.invoke();
                    k k0 = androidx.compose.runtime.snapshots.l.Companion;
                    androidx.compose.runtime.snapshots.l l0 = k0.getCurrentThreadSnapshot();
                    l l1 = l0 == null ? null : l0.getReadObserver();
                    androidx.compose.runtime.snapshots.l l2 = k0.makeCurrentNonObservable(l0);
                    try {
                        v14 = this.$state.matchScrollPositionWithKey$foundation_release(pagerLazyLayoutItemProvider0, this.$state.getCurrentPage());
                        l3 = l1;
                        v15 = PagerKt.currentPageOffset(this.$snapPosition, v11, v13, v10, v7, v8, this.$state.getCurrentPage(), this.$state.getCurrentPageOffsetFraction(), this.$state.getPageCount());
                    }
                    catch(Throwable throwable0) {
                        k0.restoreNonObservable(l0, l2, l3);
                        throw throwable0;
                    }
                    k0.restoreNonObservable(l0, l2, l3);
                    List list0 = u.calculateLazyLayoutPinnedIndices(pagerLazyLayoutItemProvider0, this.$state.getPinnedPages$foundation_release(), this.$state.getBeyondBoundsInfo$foundation_release());
                    int v16 = ((Number)this.$pageCount.invoke()).intValue();
                    androidx.compose.foundation.pager.PagerMeasurePolicyKt.rememberPagerMeasurePolicy.1.1.measureResult.1 pagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1$measureResult$10 = new q(v, v6, v5) {
                        final long $containerConstraints;
                        final P $this_null;
                        final int $totalHorizontalPadding;
                        final int $totalVerticalPadding;

                        {
                            this.$this_null = p0;
                            this.$containerConstraints = v;
                            this.$totalHorizontalPadding = v1;
                            this.$totalVerticalPadding = v2;
                            super(3);
                        }

                        public final o0 invoke(int v, int v1, l l0) {
                            int v2 = d.constrainWidth-K40F9xA(this.$containerConstraints, v + this.$totalHorizontalPadding);
                            int v3 = d.constrainHeight-K40F9xA(this.$containerConstraints, v1 + this.$totalVerticalPadding);
                            Map map0 = G0.emptyMap();
                            return ((Q)this.$this_null).layout(v2, v3, map0, l0);
                        }

                        @Override  // U7.q
                        public Object invoke(Object object0, Object object1, Object object2) {
                            return this.invoke(((Number)object0).intValue(), ((Number)object1).intValue(), ((l)object2));
                        }
                    };
                    t t0 = PagerMeasureKt.measurePager-bmk8ZPk(((Q)p0), v16, pagerLazyLayoutItemProvider0, v11, v7, v8, v10, v14, v15, v9, this.$orientation, this.$verticalAlignment, this.$horizontalAlignment, this.$reverseLayout, v12, v13, this.$beyondViewportPageCount, list0, this.$snapPosition, this.$state.getPlacementScopeInvalidator-zYiylxw$foundation_release(), this.$coroutineScope, pagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1$measureResult$10);
                    PagerState.applyMeasureResult$foundation_release$default(this.$state, t0, false, 2, null);
                    return t0;
                }
            };
            ((s)o0).updateRememberedValue(object0);
        }
        return (p)object0;
    }
}

