package androidx.compose.foundation.lazy.grid;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.A;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.s;
import androidx.compose.foundation.lazy.layout.P;
import androidx.compose.foundation.lazy.layout.Q;
import androidx.compose.foundation.lazy.layout.k0;
import androidx.compose.foundation.t;
import androidx.compose.runtime.snapshots.k;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.c;
import g0.d;
import g0.v;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.G0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/lazy/layout/P;", "Lg0/c;", "containerConstraints", "Landroidx/compose/foundation/lazy/grid/u;", "invoke-0kLqBqw", "(Landroidx/compose/foundation/lazy/layout/P;J)Landroidx/compose/foundation/lazy/grid/u;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LazyGridKt.rememberLazyGridMeasurePolicy.1.1 extends Lambda implements p {
    final O0 $contentPadding;
    final V $coroutineScope;
    final u0 $graphicsContext;
    final s $horizontalArrangement;
    final boolean $isVertical;
    final a $itemProviderLambda;
    final boolean $reverseLayout;
    final E $slots;
    final LazyGridState $state;
    final A $verticalArrangement;

    public LazyGridKt.rememberLazyGridMeasurePolicy.1.1(LazyGridState lazyGridState0, boolean z, O0 o00, boolean z1, a a0, E e0, A a1, s s0, V v0, u0 u00) {
        this.$state = lazyGridState0;
        this.$isVertical = z;
        this.$contentPadding = o00;
        this.$reverseLayout = z1;
        this.$itemProviderLambda = a0;
        this.$slots = e0;
        this.$verticalArrangement = a1;
        this.$horizontalArrangement = s0;
        this.$coroutineScope = v0;
        this.$graphicsContext = u00;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke-0kLqBqw(((P)object0), ((c)object1).unbox-impl());
    }

    public final u invoke-0kLqBqw(P p0, long v) {
        int v16;
        int v15;
        long v13;
        float f;
        int v7;
        int v2;
        int v1;
        k0.attachToScope-impl(this.$state.getMeasurementScopeInvalidator-zYiylxw$foundation_release());
        t.checkScrollableContainerConstraints-K40F9xA(v, (this.$isVertical ? Orientation.Vertical : Orientation.Horizontal));
        if(this.$isVertical) {
            LayoutDirection layoutDirection0 = ((Q)p0).getLayoutDirection();
            v1 = ((Q)p0).roundToPx-0680j_4(this.$contentPadding.calculateLeftPadding-u2uoSUM(layoutDirection0));
        }
        else {
            LayoutDirection layoutDirection1 = ((Q)p0).getLayoutDirection();
            v1 = ((Q)p0).roundToPx-0680j_4(PaddingKt.calculateStartPadding(this.$contentPadding, layoutDirection1));
        }
        if(this.$isVertical) {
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
        boolean z = this.$isVertical;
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
        LazyGridItemProviderImpl lazyGridItemProviderImpl0 = (LazyGridItemProviderImpl)(((n)this.$itemProviderLambda.invoke()));
        LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider0 = lazyGridItemProviderImpl0.getSpanLayoutProvider();
        D d0 = ((f)this.$slots).invoke-0kLqBqw(((Q)p0), v);
        int[] arr_v = d0.getSizes();
        lazyGridSpanLayoutProvider0.setSlotsPerLine(arr_v.length);
        if(this.$isVertical) {
            A a0 = this.$verticalArrangement;
            if(a0 == null) {
                throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
            }
            f = a0.getSpacing-D9Ej5fM();
        }
        else {
            s s0 = this.$horizontalArrangement;
            if(s0 == null) {
                throw new IllegalArgumentException("null horizontalArrangement when isVertical == false");
            }
            f = s0.getSpacing-D9Ej5fM();
        }
        int v10 = ((Q)p0).roundToPx-0680j_4(f);
        int v11 = lazyGridItemProviderImpl0.getItemCount();
        int v12 = this.$isVertical ? c.getMaxHeight-impl(v) - v5 : c.getMaxWidth-impl(v) - v6;
        if(this.$reverseLayout && v12 <= 0) {
            boolean z1 = this.$isVertical;
            if(!z1) {
                v1 += v12;
            }
            if(z1) {
                v3 += v12;
            }
        }
        v13 = v.IntOffset(v1, v3);
        r r0 = new r(lazyGridItemProviderImpl0, ((Q)p0), v10, this.$state, this.$isVertical, this.$reverseLayout, v7, v8, v13);
        androidx.compose.foundation.lazy.grid.s s1 = new androidx.compose.foundation.lazy.grid.s(this.$isVertical, d0, v11, v10, r0, lazyGridSpanLayoutProvider0);
        androidx.compose.foundation.lazy.grid.LazyGridKt.rememberLazyGridMeasurePolicy.1.1.prefetchInfoRetriever.1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$prefetchInfoRetriever$10 = new l(s1) {
            final androidx.compose.foundation.lazy.grid.s $measuredLineProvider;
            final LazyGridSpanLayoutProvider $spanLayoutProvider;

            {
                this.$spanLayoutProvider = lazyGridSpanLayoutProvider0;
                this.$measuredLineProvider = s0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }

            public final ArrayList invoke(int v) {
                I i0 = this.$spanLayoutProvider.getLineConfiguration(v);
                int v1 = i0.getFirstItemIndex();
                ArrayList arrayList0 = new ArrayList(i0.getSpans().size());
                List list0 = i0.getSpans();
                androidx.compose.foundation.lazy.grid.s s0 = this.$measuredLineProvider;
                int v2 = list0.size();
                int v4 = 0;
                for(int v3 = 0; v3 < v2; ++v3) {
                    int v5 = e.getCurrentLineSpan-impl(((e)list0.get(v3)).unbox-impl());
                    arrayList0.add(kotlin.t.to(v1, c.box-impl(s0.childConstraints-JhjzzOo$foundation_release(v4, v5))));
                    ++v1;
                    v4 += v5;
                }
                return arrayList0;
            }
        };
        k k0 = androidx.compose.runtime.snapshots.l.Companion;
        LazyGridState lazyGridState0 = this.$state;
        androidx.compose.runtime.snapshots.l l0 = k0.getCurrentThreadSnapshot();
        l l1 = l0 == null ? null : l0.getReadObserver();
        androidx.compose.runtime.snapshots.l l2 = k0.makeCurrentNonObservable(l0);
        try {
            int v14 = lazyGridState0.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(lazyGridItemProviderImpl0, lazyGridState0.getFirstVisibleItemIndex());
            if(v14 < v11 || v11 <= 0) {
                v15 = lazyGridSpanLayoutProvider0.getLineIndexOfItem(v14);
                v16 = lazyGridState0.getFirstVisibleItemScrollOffset();
            }
            else {
                v15 = lazyGridSpanLayoutProvider0.getLineIndexOfItem(v11 - 1);
                v16 = 0;
            }
        }
        catch(Throwable throwable0) {
            k0.restoreNonObservable(l0, l2, l1);
            throw throwable0;
        }
        k0.restoreNonObservable(l0, l2, l1);
        List list0 = androidx.compose.foundation.lazy.layout.u.calculateLazyLayoutPinnedIndices(lazyGridItemProviderImpl0, this.$state.getPinnedItems$foundation_release(), this.$state.getBeyondBoundsInfo$foundation_release());
        androidx.compose.foundation.lazy.grid.LazyGridKt.rememberLazyGridMeasurePolicy.1.1.measureResult.1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measureResult$10 = new q(v, v6, v5) {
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
        u u0 = LazyGridMeasureKt.measureLazyGrid-OZKpZRA(v11, s1, r0, v12, v7, v8, v10, v15, v16, this.$state.getScrollToBeConsumed$foundation_release(), v9, this.$isVertical, this.$verticalArrangement, this.$horizontalArrangement, this.$reverseLayout, ((Q)p0), this.$state.getItemAnimator$foundation_release(), arr_v.length, list0, this.$coroutineScope, this.$state.getPlacementScopeInvalidator-zYiylxw$foundation_release(), this.$graphicsContext, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$prefetchInfoRetriever$10, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measureResult$10);
        LazyGridState.applyMeasureResult$foundation_release$default(this.$state, u0, false, 2, null);
        return u0;
    }
}

