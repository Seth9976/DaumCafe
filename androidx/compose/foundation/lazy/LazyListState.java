package androidx.compose.foundation.lazy;

import U7.l;
import U7.p;
import Z7.q;
import androidx.compose.animation.core.H0;
import androidx.compose.animation.core.g;
import androidx.compose.animation.core.h;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.J;
import androidx.compose.foundation.gestures.S;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.n;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.foundation.lazy.layout.D;
import androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt;
import androidx.compose.foundation.lazy.layout.Z;
import androidx.compose.foundation.lazy.layout.c0;
import androidx.compose.foundation.lazy.layout.j0;
import androidx.compose.foundation.lazy.layout.k0;
import androidx.compose.foundation.lazy.layout.m;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.i;
import androidx.compose.runtime.snapshots.k;
import androidx.compose.ui.layout.P0;
import androidx.compose.ui.layout.Q0;
import androidx.compose.ui.node.LayoutNode;
import g0.e;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.V;

public final class LazyListState implements S {
    public static final int $stable;
    public static final LazyListState.Companion Companion;
    public final s a;
    public boolean b;
    public o c;
    public final u d;
    public final f e;
    public final D0 f;
    public final androidx.compose.foundation.interaction.o g;
    public float h;
    public final S i;
    public int j;
    public boolean k;
    public P0 l;
    public final x m;
    public final AwaitFirstLayoutModifier n;
    public final D o;
    public final m p;
    public final c0 q;
    public final w r;
    public final Z s;
    public final D0 t;
    public final D0 u;
    public final D0 v;
    public final D0 w;
    public g x;
    public static final i y;

    static {
        LazyListState.Companion = new LazyListState.Companion(null);
        LazyListState.y = ListSaverKt.listSaver(LazyListState.Companion.Saver.1.INSTANCE, LazyListState.Companion.Saver.2.INSTANCE);
    }

    public LazyListState() {
        this(0, 0, null, 7, null);
    }

    public LazyListState(int v, int v1) {
        this(v, v1, t.LazyListPrefetchStrategy$default(0, 1, null));
    }

    public LazyListState(int v, int v1, int v2, kotlin.jvm.internal.s s0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        this(v, v1);
    }

    public LazyListState(int v, int v1, s s0) {
        super();
        this.a = s0;
        u u0 = new u(v, v1);
        this.d = u0;
        this.e = new f(this);
        this.f = N1.mutableStateOf(LazyListStateKt.access$getEmptyLazyListMeasureResult$p(), N1.neverEqualPolicy());
        this.g = n.MutableInteractionSource();
        this.i = ScrollableStateKt.ScrollableState(new l() {
            {
                LazyListState.this = lazyListState0;
                super(1);
            }

            public final Float invoke(float f) {
                return (float)(-LazyListState.this.onScroll$foundation_release(-f));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).floatValue());
            }
        });
        this.k = true;
        this.m = new x(this);
        this.n = new AwaitFirstLayoutModifier();
        this.o = new D();
        this.p = new m();
        this.q = new c0(((a)s0).getPrefetchScheduler(), new l(v) {
            final int $firstVisibleItemIndex;

            {
                LazyListState.this = lazyListState0;
                this.$firstVisibleItemIndex = v;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((j0)object0));
                return L.INSTANCE;
            }

            public final void invoke(j0 j00) {
                androidx.compose.runtime.snapshots.l l0 = androidx.compose.runtime.snapshots.l.Companion.getCurrentThreadSnapshot();
                l l1 = l0 == null ? null : l0.getReadObserver();
                androidx.compose.runtime.snapshots.l.Companion.restoreNonObservable(l0, androidx.compose.runtime.snapshots.l.Companion.makeCurrentNonObservable(l0), l1);
                ((a)LazyListState.access$getPrefetchStrategy$p(LazyListState.this)).onNestedPrefetch(j00, this.$firstVisibleItemIndex);
            }
        });
        this.r = new w(this);
        this.s = new Z();
        u0.getNearestRangeState();
        this.t = k0.constructor-impl$default(null, 1, null);
        this.u = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.v = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.w = k0.constructor-impl$default(null, 1, null);
        this.x = h.AnimationState$default(H0.getVectorConverter(kotlin.jvm.internal.u.INSTANCE), 0.0f, 0.0f, 0L, 0L, false, 56, null);
    }

    public LazyListState(int v, int v1, s s0, int v2, kotlin.jvm.internal.s s1) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        if((v2 & 4) != 0) {
            s0 = t.LazyListPrefetchStrategy$default(0, 1, null);
        }
        this(v, v1, s0);
    }

    public static final s access$getPrefetchStrategy$p(LazyListState lazyListState0) {
        return lazyListState0.a;
    }

    public static final i access$getSaver$cp() {
        return LazyListState.y;
    }

    public static final g access$get_scrollDeltaBetweenPasses$p(LazyListState lazyListState0) {
        return lazyListState0.x;
    }

    public final Object animateScrollToItem(int v, int v1, d d0) {
        e e0 = this.getDensity$foundation_release();
        Object object0 = LazyAnimateScrollKt.animateScrollToItem(this.e, v, v1, 100, e0, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object animateScrollToItem$default(LazyListState lazyListState0, int v, int v1, d d0, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        return lazyListState0.animateScrollToItem(v, v1, d0);
    }

    public final void applyMeasureResult$foundation_release(o o0, boolean z, boolean z1) {
        if(!z && this.b) {
            this.c = o0;
            return;
        }
        if(z) {
            this.b = true;
        }
        Boolean boolean0 = Boolean.valueOf(o0.getCanScrollBackward());
        this.v.setValue(boolean0);
        this.u.setValue(Boolean.valueOf(o0.getCanScrollForward()));
        this.h -= o0.getConsumedScroll();
        this.f.setValue(o0);
        u u0 = this.d;
        if(z1) {
            u0.updateScrollOffset(o0.getFirstVisibleItemScrollOffset());
        }
        else {
            u0.updateFromMeasureResult(o0);
            if(this.k) {
                ((a)this.a).onVisibleItemsUpdated(this.r, o0);
            }
        }
        if(z) {
            float f = o0.getScrollBackAmount();
            V v0 = o0.getCoroutineScope();
            if(f > o0.getDensity().toPx-0680j_4(LazyListStateKt.access$getDeltaThresholdForScrollAnimation$p())) {
                k k0 = androidx.compose.runtime.snapshots.l.Companion;
                androidx.compose.runtime.snapshots.l l0 = k0.getCurrentThreadSnapshot();
                l l1 = l0 == null ? null : l0.getReadObserver();
                androidx.compose.runtime.snapshots.l l2 = k0.makeCurrentNonObservable(l0);
                try {
                    float f1 = ((Number)this.x.getValue()).floatValue();
                    if(this.x.isRunning()) {
                        this.x = h.copy$default(this.x, f1 - f, 0.0f, 0L, 0L, false, 30, null);
                        kotlinx.coroutines.l.launch$default(v0, null, null, new LazyListState.updateScrollDeltaForPostLookahead.2.1(this, null), 3, null);
                    }
                    else {
                        this.x = new g(H0.getVectorConverter(kotlin.jvm.internal.u.INSTANCE), ((float)(-f)), null, 0L, 0L, false, 60, null);
                        kotlinx.coroutines.l.launch$default(v0, null, null, new LazyListState.updateScrollDeltaForPostLookahead.2.2(this, null), 3, null);
                    }
                }
                catch(Throwable throwable0) {
                    k0.restoreNonObservable(l0, l2, l1);
                    throw throwable0;
                }
                k0.restoreNonObservable(l0, l2, l1);
            }
        }
        ++this.j;
    }

    public static void applyMeasureResult$foundation_release$default(LazyListState lazyListState0, o o0, boolean z, boolean z1, int v, Object object0) {
        if((v & 4) != 0) {
            z1 = false;
        }
        lazyListState0.applyMeasureResult$foundation_release(o0, z, z1);
    }

    @Override  // androidx.compose.foundation.gestures.S
    public float dispatchRawDelta(float f) {
        return this.i.dispatchRawDelta(f);
    }

    public final AwaitFirstLayoutModifier getAwaitLayoutModifier$foundation_release() {
        return this.n;
    }

    public final m getBeyondBoundsInfo$foundation_release() {
        return this.p;
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getCanScrollBackward() {
        return ((Boolean)this.v.getValue()).booleanValue();
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getCanScrollForward() {
        return ((Boolean)this.u.getValue()).booleanValue();
    }

    public final e getDensity$foundation_release() {
        return ((o)this.f.getValue()).getDensity();
    }

    public final int getFirstVisibleItemIndex() {
        return this.d.getIndex();
    }

    public final int getFirstVisibleItemScrollOffset() {
        return this.d.getScrollOffset();
    }

    public final boolean getHasLookaheadPassOccurred$foundation_release() {
        return this.b;
    }

    public final androidx.compose.foundation.interaction.m getInteractionSource() {
        return this.g;
    }

    public final androidx.compose.foundation.interaction.o getInternalInteractionSource$foundation_release() {
        return this.g;
    }

    public final D getItemAnimator$foundation_release() {
        return this.o;
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getLastScrolledBackward() {
        return this.i.getLastScrolledBackward();
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getLastScrolledForward() {
        return this.i.getLastScrolledForward();
    }

    public final androidx.compose.foundation.lazy.n getLayoutInfo() {
        return (androidx.compose.foundation.lazy.n)this.f.getValue();
    }

    public final D0 getMeasurementScopeInvalidator-zYiylxw$foundation_release() {
        return this.t;
    }

    public final q getNearestRange$foundation_release() {
        return (q)this.d.getNearestRangeState().getValue();
    }

    public final int getNumMeasurePasses$foundation_release() {
        return this.j;
    }

    public final Z getPinnedItems$foundation_release() {
        return this.s;
    }

    public final D0 getPlacementScopeInvalidator-zYiylxw$foundation_release() {
        return this.w;
    }

    public final o getPostLookaheadLayoutInfo$foundation_release() {
        return this.c;
    }

    public final c0 getPrefetchState$foundation_release() {
        return this.q;
    }

    public final boolean getPrefetchingEnabled$foundation_release() {
        return this.k;
    }

    public final P0 getRemeasurement$foundation_release() {
        return this.l;
    }

    public final Q0 getRemeasurementModifier$foundation_release() {
        return this.m;
    }

    public final float getScrollDeltaBetweenPasses$foundation_release() {
        return ((Number)this.x.getValue()).floatValue();
    }

    public final float getScrollToBeConsumed$foundation_release() {
        return this.h;
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean isScrollInProgress() {
        return this.i.isScrollInProgress();
    }

    public final float onScroll$foundation_release(float f) {
        if(f < 0.0f && !this.getCanScrollForward() || f > 0.0f && !this.getCanScrollBackward()) {
            return 0.0f;
        }
        if(Math.abs(this.h) > 0.5f) {
            throw new IllegalStateException(("entered drag with non-zero pending scroll: " + this.h).toString());
        }
        float f1 = this.h + f;
        this.h = f1;
        if(Math.abs(f1) > 0.5f) {
            o o0 = (o)this.f.getValue();
            float f2 = this.h;
            int v = Math.round(f2);
            o o1 = this.c;
            boolean z = o0.tryToApplyScrollWithoutRemeasure(v, !this.b);
            if(z && o1 != null) {
                z = o1.tryToApplyScrollWithoutRemeasure(v, true);
            }
            w w0 = this.r;
            s s0 = this.a;
            if(z) {
                this.applyMeasureResult$foundation_release(o0, this.b, true);
                k0.invalidateScope-impl(this.w);
                float f3 = f2 - this.h;
                if(this.k) {
                    ((a)s0).onScroll(w0, f3, o0);
                }
            }
            else {
                P0 p00 = this.l;
                if(p00 != null) {
                    ((LayoutNode)p00).forceRemeasure();
                }
                float f4 = f2 - this.h;
                androidx.compose.foundation.lazy.n n0 = this.getLayoutInfo();
                if(this.k) {
                    ((a)s0).onScroll(w0, f4, n0);
                }
            }
        }
        if(Math.abs(this.h) <= 0.5f) {
            return f;
        }
        float f5 = f - this.h;
        this.h = 0.0f;
        return f5;
    }

    public final void requestScrollToItem(int v, int v1) {
        if(this.isScrollInProgress()) {
            kotlinx.coroutines.l.launch$default(((o)this.f.getValue()).getCoroutineScope(), null, null, new p(null) {
                int label;

                {
                    LazyListState.this = lazyListState0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.compose.foundation.lazy.LazyListState.requestScrollToItem.1(LazyListState.this, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.foundation.lazy.LazyListState.requestScrollToItem.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            androidx.compose.foundation.lazy.LazyListState.requestScrollToItem.1.1 lazyListState$requestScrollToItem$1$10 = new p() {
                                int label;

                                {
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new androidx.compose.foundation.lazy.LazyListState.requestScrollToItem.1.1(d0);
                                }

                                public final Object invoke(J j0, d d0) {
                                    return ((androidx.compose.foundation.lazy.LazyListState.requestScrollToItem.1.1)this.create(j0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((J)object0), ((d)object1));
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    if(this.label != 0) {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                    r.throwOnFailure(object0);
                                    return L.INSTANCE;
                                }
                            };
                            this.label = 1;
                            return S.scroll$default(LazyListState.this, null, lazyListState$requestScrollToItem$1$10, this, 1, null) == object1 ? object1 : L.INSTANCE;
                        }
                        case 1: {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                }
            }, 3, null);
        }
        this.snapToItemIndexInternal$foundation_release(v, v1, false);
    }

    public static void requestScrollToItem$default(LazyListState lazyListState0, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        lazyListState0.requestScrollToItem(v, v1);
    }

    @Override  // androidx.compose.foundation.gestures.S
    public Object scroll(MutatePriority mutatePriority0, p p0, d d0) {
        LazyListState lazyListState0;
        androidx.compose.foundation.lazy.LazyListState.scroll.1 lazyListState$scroll$10;
        if(d0 instanceof androidx.compose.foundation.lazy.LazyListState.scroll.1) {
            lazyListState$scroll$10 = (androidx.compose.foundation.lazy.LazyListState.scroll.1)d0;
            int v = lazyListState$scroll$10.label;
            if((v & 0x80000000) == 0) {
                lazyListState$scroll$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        LazyListState.this = lazyListState0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return LazyListState.this.scroll(null, null, this);
                    }
                };
            }
            else {
                lazyListState$scroll$10.label = v ^ 0x80000000;
            }
        }
        else {
            lazyListState$scroll$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    LazyListState.this = lazyListState0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return LazyListState.this.scroll(null, null, this);
                }
            };
        }
        Object object0 = lazyListState$scroll$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(lazyListState$scroll$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                lazyListState$scroll$10.L$0 = this;
                lazyListState$scroll$10.L$1 = mutatePriority0;
                lazyListState$scroll$10.L$2 = p0;
                lazyListState$scroll$10.label = 1;
                if(this.n.waitForFirstLayout(lazyListState$scroll$10) == object1) {
                    return object1;
                }
                lazyListState0 = this;
                break;
            }
            case 1: {
                p0 = (p)lazyListState$scroll$10.L$2;
                mutatePriority0 = (MutatePriority)lazyListState$scroll$10.L$1;
                lazyListState0 = (LazyListState)lazyListState$scroll$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        lazyListState$scroll$10.L$0 = null;
        lazyListState$scroll$10.L$1 = null;
        lazyListState$scroll$10.L$2 = null;
        lazyListState$scroll$10.label = 2;
        return lazyListState0.i.scroll(mutatePriority0, p0, lazyListState$scroll$10) == object1 ? object1 : L.INSTANCE;
    }

    public final Object scrollToItem(int v, int v1, d d0) {
        Object object0 = S.scroll$default(this, null, new p(v, v1, null) {
            final int $index;
            final int $scrollOffset;
            int label;

            {
                LazyListState.this = lazyListState0;
                this.$index = v;
                this.$scrollOffset = v1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.foundation.lazy.LazyListState.scrollToItem.2(LazyListState.this, this.$index, this.$scrollOffset, d0);
            }

            public final Object invoke(J j0, d d0) {
                return ((androidx.compose.foundation.lazy.LazyListState.scrollToItem.2)this.create(j0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((J)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                LazyListState.this.snapToItemIndexInternal$foundation_release(this.$index, this.$scrollOffset, true);
                return L.INSTANCE;
            }
        }, d0, 1, null);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object scrollToItem$default(LazyListState lazyListState0, int v, int v1, d d0, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        return lazyListState0.scrollToItem(v, v1, d0);
    }

    public final void setPrefetchingEnabled$foundation_release(boolean z) {
        this.k = z;
    }

    public final void snapToItemIndexInternal$foundation_release(int v, int v1, boolean z) {
        u u0 = this.d;
        if(u0.getIndex() != v || u0.getScrollOffset() != v1) {
            this.o.reset();
        }
        u0.requestPositionAndForgetLastKnownKey(v, v1);
        if(z) {
            P0 p00 = this.l;
            if(p00 != null) {
                ((LayoutNode)p00).forceRemeasure();
            }
        }
        else {
            k0.invalidateScope-impl(this.t);
        }
    }

    public final int updateScrollPositionIfTheFirstItemWasMoved$foundation_release(androidx.compose.foundation.lazy.l l0, int v) {
        return this.d.updateScrollPositionIfTheFirstItemWasMoved(l0, v);
    }
}

