package androidx.compose.foundation.lazy;

import U7.a;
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
import androidx.compose.foundation.lazy.layout.u;
import androidx.compose.foundation.t;
import androidx.compose.runtime.snapshots.k;
import androidx.compose.ui.e;
import androidx.compose.ui.f;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.c;
import g0.d;
import g0.v;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.G0;
import kotlin.collections.h0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/lazy/layout/P;", "Lg0/c;", "containerConstraints", "Landroidx/compose/foundation/lazy/o;", "invoke-0kLqBqw", "(Landroidx/compose/foundation/lazy/layout/P;J)Landroidx/compose/foundation/lazy/o;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LazyListKt.rememberLazyListMeasurePolicy.1.1 extends Lambda implements p {
    final int $beyondBoundsItemCount;
    final O0 $contentPadding;
    final V $coroutineScope;
    final u0 $graphicsContext;
    final e $horizontalAlignment;
    final s $horizontalArrangement;
    final boolean $isVertical;
    final a $itemProviderLambda;
    final boolean $reverseLayout;
    final LazyListState $state;
    final boolean $stickyHeadersEnabled;
    final f $verticalAlignment;
    final A $verticalArrangement;

    public LazyListKt.rememberLazyListMeasurePolicy.1.1(LazyListState lazyListState0, boolean z, O0 o00, boolean z1, a a0, A a1, s s0, boolean z2, int v, V v1, u0 u00, e e0, f f0) {
        this.$state = lazyListState0;
        this.$isVertical = z;
        this.$contentPadding = o00;
        this.$reverseLayout = z1;
        this.$itemProviderLambda = a0;
        this.$verticalArrangement = a1;
        this.$horizontalArrangement = s0;
        this.$stickyHeadersEnabled = z2;
        this.$beyondBoundsItemCount = v;
        this.$coroutineScope = v1;
        this.$graphicsContext = u00;
        this.$horizontalAlignment = e0;
        this.$verticalAlignment = f0;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke-0kLqBqw(((P)object0), ((c)object1).unbox-impl());
    }

    public final o invoke-0kLqBqw(P p0, long v) {
        int v15;
        int v14;
        long v13;
        float f;
        int v7;
        int v2;
        int v1;
        k0.attachToScope-impl(this.$state.getMeasurementScopeInvalidator-zYiylxw$foundation_release());
        boolean z = this.$state.getHasLookaheadPassOccurred$foundation_release() || ((Q)p0).isLookingAhead();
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
        boolean z1 = this.$isVertical;
        if(z1 && !this.$reverseLayout) {
            v7 = v3;
        }
        else if(!z1 || !this.$reverseLayout) {
            v7 = z1 || this.$reverseLayout ? v2 : v1;
        }
        else {
            v7 = v4;
        }
        int v8 = (z1 ? v5 : v6) - v7;
        long v9 = d.offset-NN6Ew-U(v, -v6, -v5);
        LazyListItemProviderImpl lazyListItemProviderImpl0 = (LazyListItemProviderImpl)(((l)this.$itemProviderLambda.invoke()));
        lazyListItemProviderImpl0.getItemScope().setMaxSize(c.getMaxWidth-impl(v9), c.getMaxHeight-impl(v9));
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
                throw new IllegalArgumentException("null horizontalAlignment when isVertical == false");
            }
            f = s0.getSpacing-D9Ej5fM();
        }
        int v10 = ((Q)p0).roundToPx-0680j_4(f);
        int v11 = lazyListItemProviderImpl0.getItemCount();
        int v12 = this.$isVertical ? c.getMaxHeight-impl(v) - v5 : c.getMaxWidth-impl(v) - v6;
        if(this.$reverseLayout && v12 <= 0) {
            boolean z2 = this.$isVertical;
            if(!z2) {
                v1 += v12;
            }
            if(z2) {
                v3 += v12;
            }
        }
        v13 = v.IntOffset(v1, v3);
        m m0 = new m(v9, this.$isVertical, lazyListItemProviderImpl0, ((Q)p0), v11, v10, this.$horizontalAlignment, this.$verticalAlignment, this.$reverseLayout, v7, v8, v13, this.$state);
        k k0 = androidx.compose.runtime.snapshots.l.Companion;
        androidx.compose.runtime.snapshots.l l0 = k0.getCurrentThreadSnapshot();
        U7.l l1 = l0 == null ? null : l0.getReadObserver();
        androidx.compose.runtime.snapshots.l l2 = k0.makeCurrentNonObservable(l0);
        try {
            v14 = this.$state.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(lazyListItemProviderImpl0, this.$state.getFirstVisibleItemIndex());
            v15 = this.$state.getFirstVisibleItemScrollOffset();
        }
        catch(Throwable throwable0) {
            k0.restoreNonObservable(l0, l2, l1);
            throw throwable0;
        }
        k0.restoreNonObservable(l0, l2, l1);
        List list0 = u.calculateLazyLayoutPinnedIndices(lazyListItemProviderImpl0, this.$state.getPinnedItems$foundation_release(), this.$state.getBeyondBoundsInfo$foundation_release());
        float f1 = ((Q)p0).isLookingAhead() || !z ? this.$state.getScrollToBeConsumed$foundation_release() : this.$state.getScrollDeltaBetweenPasses$foundation_release();
        List list1 = this.$stickyHeadersEnabled ? lazyListItemProviderImpl0.getHeaderIndexes() : h0.emptyList();
        boolean z3 = ((Q)p0).isLookingAhead();
        androidx.compose.foundation.lazy.LazyListKt.rememberLazyListMeasurePolicy.1.1.measureResult.1 lazyListKt$rememberLazyListMeasurePolicy$1$1$measureResult$10 = new q(v, v6, v5) {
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

            public final o0 invoke(int v, int v1, U7.l l0) {
                int v2 = d.constrainWidth-K40F9xA(this.$containerConstraints, v + this.$totalHorizontalPadding);
                int v3 = d.constrainHeight-K40F9xA(this.$containerConstraints, v1 + this.$totalVerticalPadding);
                Map map0 = G0.emptyMap();
                return ((Q)this.$this_null).layout(v2, v3, map0, l0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((Number)object0).intValue(), ((Number)object1).intValue(), ((U7.l)object2));
            }
        };
        o o0 = LazyListMeasureKt.measureLazyList-x0Ok8Vo(v11, m0, v12, v7, v8, v10, v14, v15, f1, v9, this.$isVertical, list1, this.$verticalArrangement, this.$horizontalArrangement, this.$reverseLayout, ((Q)p0), this.$state.getItemAnimator$foundation_release(), this.$beyondBoundsItemCount, list0, z, z3, this.$state.getPostLookaheadLayoutInfo$foundation_release(), this.$coroutineScope, this.$state.getPlacementScopeInvalidator-zYiylxw$foundation_release(), this.$graphicsContext, lazyListKt$rememberLazyListMeasurePolicy$1$1$measureResult$10);
        boolean z4 = ((Q)p0).isLookingAhead();
        LazyListState.applyMeasureResult$foundation_release$default(this.$state, o0, z4, false, 4, null);
        return o0;
    }
}

