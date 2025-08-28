package androidx.compose.foundation.lazy.staggeredgrid;

import U7.l;
import U7.p;
import W7.d;
import Z7.q;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.J;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.S;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.n;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.foundation.lazy.layout.D;
import androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt;
import androidx.compose.foundation.lazy.layout.Z;
import androidx.compose.foundation.lazy.layout.b0;
import androidx.compose.foundation.lazy.layout.c0;
import androidx.compose.foundation.lazy.layout.k0;
import androidx.compose.foundation.lazy.layout.m;
import androidx.compose.foundation.lazy.layout.r0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.i;
import androidx.compose.ui.layout.P0;
import androidx.compose.ui.layout.Q0;
import androidx.compose.ui.node.LayoutNode;
import g0.c;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map.Entry;
import kotlin.L;
import kotlin.collections.G;
import kotlin.collections.s0;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.V;

public final class LazyStaggeredGridState implements S {
    public static final int $stable;
    public static final A Companion;
    public final u a;
    public final D0 b;
    public final LazyStaggeredGridLaneInfo c;
    public final D0 d;
    public final D0 e;
    public final b f;
    public P0 g;
    public final B h;
    public final AwaitFirstLayoutModifier i;
    public final m j;
    public boolean k;
    public final c0 l;
    public final S m;
    public float n;
    public int o;
    public int p;
    public final LinkedHashMap q;
    public final o r;
    public final Z s;
    public final D t;
    public final D0 u;
    public final D0 v;
    public static final i w;

    static {
        LazyStaggeredGridState.Companion = new A(null);
        LazyStaggeredGridState.$stable = 8;
        LazyStaggeredGridState.w = ListSaverKt.listSaver(LazyStaggeredGridState.Companion.Saver.1.INSTANCE, LazyStaggeredGridState.Companion.Saver.2.INSTANCE);
    }

    public LazyStaggeredGridState(int v, int v1) {
        this(new int[]{v}, new int[]{v1}, null);
    }

    public LazyStaggeredGridState(int v, int v1, int v2, s s0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        this(v, v1);
    }

    public LazyStaggeredGridState(int[] arr_v, int[] arr_v1, r0 r00) {
        super();
        u u0 = new u(arr_v, arr_v1, new p() {
            {
                super(2, object0, LazyStaggeredGridState.class, "fillNearestIndices", "fillNearestIndices(II)[I", 0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Number)object0).intValue(), ((Number)object1).intValue());
            }

            public final int[] invoke(int v, int v1) {
                return LazyStaggeredGridState.access$fillNearestIndices(((LazyStaggeredGridState)this.receiver), v, v1);
            }
        });
        this.a = u0;
        this.b = N1.mutableStateOf(LazyStaggeredGridMeasureResultKt.getEmptyLazyStaggeredGridLayoutInfo(), N1.neverEqualPolicy());
        this.c = new LazyStaggeredGridLaneInfo();
        this.d = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.e = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.f = new b(this);
        this.h = new B(this);
        this.i = new AwaitFirstLayoutModifier();
        this.j = new m();
        this.k = true;
        this.l = new c0(r00, null, 2, null);
        this.m = ScrollableStateKt.ScrollableState(new l() {
            {
                LazyStaggeredGridState.this = lazyStaggeredGridState0;
                super(1);
            }

            public final Float invoke(float f) {
                return (float)(-LazyStaggeredGridState.access$onScroll(LazyStaggeredGridState.this, -f));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).floatValue());
            }
        });
        this.p = -1;
        this.q = new LinkedHashMap();
        this.r = n.MutableInteractionSource();
        this.s = new Z();
        this.t = new D();
        u0.getNearestRangeState();
        this.u = k0.constructor-impl$default(null, 1, null);
        this.v = k0.constructor-impl$default(null, 1, null);
    }

    public final void a(float f, r r0) {
        int v4;
        LinkedHashMap linkedHashMap0;
        if(this.k && !r0.getVisibleItemsInfo().isEmpty()) {
            boolean z = Float.compare(f, 0.0f) < 0;
            int v = z ? ((t)s0.last(r0.getVisibleItemsInfo())).getIndex() : ((t)s0.first(r0.getVisibleItemsInfo())).getIndex();
            if(v == this.p) {
                return;
            }
            this.p = v;
            LinkedHashSet linkedHashSet0 = new LinkedHashSet();
            y y0 = r0.getSlots();
            int[] arr_v = y0.getSizes();
            for(int v1 = 0; true; ++v1) {
                linkedHashMap0 = this.q;
                if(v1 >= arr_v.length) {
                    break;
                }
                v = z ? this.c.findNextItemIndex(v, v1) : this.c.findPreviousItemIndex(v, v1);
                if(v < 0 || v >= r0.getTotalItemsCount() || linkedHashSet0.contains(v)) {
                    break;
                }
                linkedHashSet0.add(v);
                if(!linkedHashMap0.containsKey(v)) {
                    boolean z1 = r0.getSpanProvider().isFullSpan(v);
                    int v2 = z1 ? 0 : v1;
                    int v3 = z1 ? arr_v.length : 1;
                    if(v3 == 1) {
                        v4 = y0.getSizes()[v2];
                    }
                    else {
                        int v5 = v2 + v3 - 1;
                        v4 = y0.getPositions()[v5] + y0.getSizes()[v5] - y0.getPositions()[v2];
                    }
                    long v6 = r0.getOrientation() == Orientation.Vertical ? c.Companion.fixedWidth-OenEA2s(v4) : c.Companion.fixedHeight-OenEA2s(v4);
                    linkedHashMap0.put(v, this.l.schedulePrefetch-0kLqBqw(v, v6));
                }
            }
            Iterator iterator0 = linkedHashMap0.entrySet().iterator();
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                Map.Entry map$Entry0 = (Map.Entry)object0;
                if(!linkedHashSet0.contains(map$Entry0.getKey())) {
                    ((b0)map$Entry0.getValue()).cancel();
                    iterator0.remove();
                }
            }
        }
    }

    public static final int[] access$fillNearestIndices(LazyStaggeredGridState lazyStaggeredGridState0, int v, int v1) {
        int v3;
        lazyStaggeredGridState0.getClass();
        int[] arr_v = new int[v1];
        if(((r)lazyStaggeredGridState0.b.getValue()).getSpanProvider().isFullSpan(v)) {
            G.fill$default(arr_v, v, 0, 0, 6, null);
            return arr_v;
        }
        LazyStaggeredGridLaneInfo lazyStaggeredGridLaneInfo0 = lazyStaggeredGridState0.c;
        lazyStaggeredGridLaneInfo0.ensureValidIndex(v + v1);
        int v2 = lazyStaggeredGridLaneInfo0.getLane(v);
        if(v2 == -2 || v2 == -1) {
            v3 = 0;
        }
        else {
            if(v2 < 0) {
                throw new IllegalArgumentException(("Expected positive lane number, got " + v2 + " instead.").toString());
            }
            v3 = Math.min(v2, v1);
        }
        int v4 = v3;
        int v5 = v4 - 1;
        int v6 = v;
        while(-1 < v5) {
            v6 = lazyStaggeredGridLaneInfo0.findPreviousItemIndex(v6, v5);
            arr_v[v5] = v6;
            if(v6 == -1) {
                G.fill$default(arr_v, -1, 0, v5, 2, null);
                break;
            }
            --v5;
        }
        arr_v[v4] = v;
        while(true) {
            ++v4;
            if(v4 >= v1) {
                break;
            }
            v = lazyStaggeredGridLaneInfo0.findNextItemIndex(v, v4);
            arr_v[v4] = v;
        }
        return arr_v;
    }

    public static final i access$getSaver$cp() {
        return LazyStaggeredGridState.w;
    }

    public static final float access$onScroll(LazyStaggeredGridState lazyStaggeredGridState0, float f) {
        if(f < 0.0f && !lazyStaggeredGridState0.getCanScrollForward() || f > 0.0f && !lazyStaggeredGridState0.getCanScrollBackward()) {
            return 0.0f;
        }
        if(Math.abs(lazyStaggeredGridState0.n) > 0.5f) {
            throw new IllegalStateException(("entered drag with non-zero pending scroll: " + lazyStaggeredGridState0.n).toString());
        }
        float f1 = lazyStaggeredGridState0.n + f;
        lazyStaggeredGridState0.n = f1;
        if(Math.abs(f1) > 0.5f) {
            D0 d00 = lazyStaggeredGridState0.b;
            r r0 = (r)d00.getValue();
            float f2 = lazyStaggeredGridState0.n;
            if(r0.tryToApplyScrollWithoutRemeasure(d.roundToInt(f2))) {
                lazyStaggeredGridState0.applyMeasureResult$foundation_release(r0, true);
                k0.invalidateScope-impl(lazyStaggeredGridState0.u);
                lazyStaggeredGridState0.a(f2 - lazyStaggeredGridState0.n, r0);
            }
            else {
                P0 p00 = lazyStaggeredGridState0.g;
                if(p00 != null) {
                    ((LayoutNode)p00).forceRemeasure();
                }
                lazyStaggeredGridState0.a(f2 - lazyStaggeredGridState0.n, ((r)d00.getValue()));
            }
        }
        if(Math.abs(lazyStaggeredGridState0.n) > 0.5f) {
            f -= lazyStaggeredGridState0.n;
            lazyStaggeredGridState0.n = 0.0f;
        }
        return f;
    }

    public static final void access$setRemeasurement$p(LazyStaggeredGridState lazyStaggeredGridState0, P0 p00) {
        lazyStaggeredGridState0.g = p00;
    }

    public final Object animateScrollToItem(int v, int v1, kotlin.coroutines.d d0) {
        r r0 = (r)this.b.getValue();
        Object object0 = LazyAnimateScrollKt.animateScrollToItem(this.f, v, v1, r0.getSlots().getSizes().length * 100, r0.getDensity(), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object animateScrollToItem$default(LazyStaggeredGridState lazyStaggeredGridState0, int v, int v1, kotlin.coroutines.d d0, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        return lazyStaggeredGridState0.animateScrollToItem(v, v1, d0);
    }

    public final void applyMeasureResult$foundation_release(r r0, boolean z) {
        this.n -= r0.getConsumedScroll();
        this.b.setValue(r0);
        u u0 = this.a;
        if(z) {
            u0.updateScrollOffset(r0.getFirstVisibleItemScrollOffsets());
        }
        else {
            u0.updateFromMeasureResult(r0);
            List list0 = r0.getVisibleItemsInfo();
            if(this.p != -1 && !list0.isEmpty()) {
                int v = ((t)(((f)s0.first(list0)))).getIndex();
                int v1 = ((t)(((f)s0.last(list0)))).getIndex();
                if(v > this.p || this.p > v1) {
                    this.p = -1;
                    LinkedHashMap linkedHashMap0 = this.q;
                    for(Object object0: linkedHashMap0.values()) {
                        ((b0)object0).cancel();
                    }
                    linkedHashMap0.clear();
                }
            }
        }
        Boolean boolean0 = Boolean.valueOf(r0.getCanScrollBackward());
        this.e.setValue(boolean0);
        this.d.setValue(Boolean.valueOf(r0.getCanScrollForward()));
        ++this.o;
    }

    public static void applyMeasureResult$foundation_release$default(LazyStaggeredGridState lazyStaggeredGridState0, r r0, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        lazyStaggeredGridState0.applyMeasureResult$foundation_release(r0, z);
    }

    @Override  // androidx.compose.foundation.gestures.S
    public float dispatchRawDelta(float f) {
        return this.m.dispatchRawDelta(f);
    }

    public final AwaitFirstLayoutModifier getAwaitLayoutModifier$foundation_release() {
        return this.i;
    }

    public final m getBeyondBoundsInfo$foundation_release() {
        return this.j;
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getCanScrollBackward() {
        return ((Boolean)this.e.getValue()).booleanValue();
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getCanScrollForward() {
        return ((Boolean)this.d.getValue()).booleanValue();
    }

    public final int getFirstVisibleItemIndex() {
        return this.a.getIndex();
    }

    public final int getFirstVisibleItemScrollOffset() {
        return this.a.getScrollOffset();
    }

    public final androidx.compose.foundation.interaction.m getInteractionSource() {
        return this.r;
    }

    public final D getItemAnimator$foundation_release() {
        return this.t;
    }

    public final int getLaneCount$foundation_release() {
        return ((r)this.b.getValue()).getSlots().getSizes().length;
    }

    public final LazyStaggeredGridLaneInfo getLaneInfo$foundation_release() {
        return this.c;
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getLastScrolledBackward() {
        return this.m.getLastScrolledBackward();
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getLastScrolledForward() {
        return this.m.getLastScrolledForward();
    }

    public final androidx.compose.foundation.lazy.staggeredgrid.l getLayoutInfo() {
        return (androidx.compose.foundation.lazy.staggeredgrid.l)this.b.getValue();
    }

    public final int getMeasurePassCount$foundation_release() {
        return this.o;
    }

    public final D0 getMeasurementScopeInvalidator-zYiylxw$foundation_release() {
        return this.v;
    }

    public final o getMutableInteractionSource$foundation_release() {
        return this.r;
    }

    public final q getNearestRange$foundation_release() {
        return (q)this.a.getNearestRangeState().getValue();
    }

    public final Z getPinnedItems$foundation_release() {
        return this.s;
    }

    public final D0 getPlacementScopeInvalidator-zYiylxw$foundation_release() {
        return this.u;
    }

    public final c0 getPrefetchState$foundation_release() {
        return this.l;
    }

    public final boolean getPrefetchingEnabled$foundation_release() {
        return this.k;
    }

    public final P0 getRemeasurement$foundation_release() {
        return this.g;
    }

    public final Q0 getRemeasurementModifier$foundation_release() {
        return this.h;
    }

    public final u getScrollPosition$foundation_release() {
        return this.a;
    }

    public final float getScrollToBeConsumed$foundation_release() {
        return this.n;
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean isScrollInProgress() {
        return this.m.isScrollInProgress();
    }

    public final void requestScrollToItem(int v, int v1) {
        if(this.isScrollInProgress()) {
            kotlinx.coroutines.l.launch$default(((r)this.b.getValue()).getCoroutineScope(), null, null, new p(null) {
                int label;

                {
                    LazyStaggeredGridState.this = lazyStaggeredGridState0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                    return new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.requestScrollToItem.1(LazyStaggeredGridState.this, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                }

                public final Object invoke(V v0, kotlin.coroutines.d d0) {
                    return ((androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.requestScrollToItem.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            kotlin.r.throwOnFailure(object0);
                            this.label = 1;
                            return ScrollExtensionsKt.stopScroll$default(LazyStaggeredGridState.this, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
                        }
                        case 1: {
                            kotlin.r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                }
            }, 3, null);
        }
        this.snapToItemInternal$foundation_release(v, v1, false);
    }

    public static void requestScrollToItem$default(LazyStaggeredGridState lazyStaggeredGridState0, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        lazyStaggeredGridState0.requestScrollToItem(v, v1);
    }

    @Override  // androidx.compose.foundation.gestures.S
    public Object scroll(MutatePriority mutatePriority0, p p0, kotlin.coroutines.d d0) {
        LazyStaggeredGridState lazyStaggeredGridState0;
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.scroll.1 lazyStaggeredGridState$scroll$10;
        if(d0 instanceof androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.scroll.1) {
            lazyStaggeredGridState$scroll$10 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.scroll.1)d0;
            int v = lazyStaggeredGridState$scroll$10.label;
            if((v & 0x80000000) == 0) {
                lazyStaggeredGridState$scroll$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        LazyStaggeredGridState.this = lazyStaggeredGridState0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return LazyStaggeredGridState.this.scroll(null, null, this);
                    }
                };
            }
            else {
                lazyStaggeredGridState$scroll$10.label = v ^ 0x80000000;
            }
        }
        else {
            lazyStaggeredGridState$scroll$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    LazyStaggeredGridState.this = lazyStaggeredGridState0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return LazyStaggeredGridState.this.scroll(null, null, this);
                }
            };
        }
        Object object0 = lazyStaggeredGridState$scroll$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(lazyStaggeredGridState$scroll$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                lazyStaggeredGridState$scroll$10.L$0 = this;
                lazyStaggeredGridState$scroll$10.L$1 = mutatePriority0;
                lazyStaggeredGridState$scroll$10.L$2 = p0;
                lazyStaggeredGridState$scroll$10.label = 1;
                if(this.i.waitForFirstLayout(lazyStaggeredGridState$scroll$10) == object1) {
                    return object1;
                }
                lazyStaggeredGridState0 = this;
                break;
            }
            case 1: {
                p0 = (p)lazyStaggeredGridState$scroll$10.L$2;
                mutatePriority0 = (MutatePriority)lazyStaggeredGridState$scroll$10.L$1;
                lazyStaggeredGridState0 = (LazyStaggeredGridState)lazyStaggeredGridState$scroll$10.L$0;
                kotlin.r.throwOnFailure(object0);
                break;
            }
            case 2: {
                kotlin.r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        lazyStaggeredGridState$scroll$10.L$0 = null;
        lazyStaggeredGridState$scroll$10.L$1 = null;
        lazyStaggeredGridState$scroll$10.L$2 = null;
        lazyStaggeredGridState$scroll$10.label = 2;
        return lazyStaggeredGridState0.m.scroll(mutatePriority0, p0, lazyStaggeredGridState$scroll$10) == object1 ? object1 : L.INSTANCE;
    }

    public final Object scrollToItem(int v, int v1, kotlin.coroutines.d d0) {
        Object object0 = S.scroll$default(this, null, new p(v, v1, null) {
            final int $index;
            final int $scrollOffset;
            int label;

            {
                LazyStaggeredGridState.this = lazyStaggeredGridState0;
                this.$index = v;
                this.$scrollOffset = v1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.scrollToItem.2(LazyStaggeredGridState.this, this.$index, this.$scrollOffset, d0);
            }

            public final Object invoke(J j0, kotlin.coroutines.d d0) {
                return ((androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.scrollToItem.2)this.create(j0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((J)object0), ((kotlin.coroutines.d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                LazyStaggeredGridState.this.snapToItemInternal$foundation_release(this.$index, this.$scrollOffset, true);
                return L.INSTANCE;
            }
        }, d0, 1, null);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object scrollToItem$default(LazyStaggeredGridState lazyStaggeredGridState0, int v, int v1, kotlin.coroutines.d d0, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        return lazyStaggeredGridState0.scrollToItem(v, v1, d0);
    }

    public final void setMeasurePassCount$foundation_release(int v) {
        this.o = v;
    }

    public final void setPrefetchingEnabled$foundation_release(boolean z) {
        this.k = z;
    }

    public final void snapToItemInternal$foundation_release(int v, int v1, boolean z) {
        u u0 = this.a;
        boolean z1 = u0.getIndex() != v || u0.getScrollOffset() != v1;
        if(z1) {
            this.t.reset();
        }
        r r0 = (r)this.b.getValue();
        f f0 = LazyStaggeredGridMeasureResultKt.findVisibleItem(r0, v);
        if(f0 == null || !z1) {
            u0.requestPositionAndForgetLastKnownKey(v, v1);
        }
        else {
            int v3 = r0.getOrientation() == Orientation.Vertical ? g0.u.getY-impl(((t)f0).getOffset-nOcc-ac()) : g0.u.getX-impl(((t)f0).getOffset-nOcc-ac());
            int[] arr_v = r0.getFirstVisibleItemScrollOffsets();
            int[] arr_v1 = new int[arr_v.length];
            for(int v2 = 0; v2 < arr_v.length; ++v2) {
                arr_v1[v2] = r0.getFirstVisibleItemScrollOffsets()[v2] + (v3 + v1);
            }
            u0.updateScrollOffset(arr_v1);
        }
        if(z) {
            P0 p00 = this.g;
            if(p00 != null) {
                ((LayoutNode)p00).forceRemeasure();
            }
        }
        else {
            k0.invalidateScope-impl(this.v);
        }
    }

    public final int[] updateScrollPositionIfTheFirstItemWasMoved$foundation_release(androidx.compose.foundation.lazy.layout.J j0, int[] arr_v) {
        return this.a.updateScrollPositionIfTheFirstItemWasMoved(j0, arr_v);
    }
}

