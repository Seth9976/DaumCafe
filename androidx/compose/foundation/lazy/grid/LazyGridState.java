package androidx.compose.foundation.lazy.grid;

import U7.l;
import U7.p;
import Z7.q;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.S;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.n;
import androidx.compose.foundation.interaction.o;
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
import androidx.compose.ui.layout.P0;
import androidx.compose.ui.layout.Q0;
import androidx.compose.ui.node.LayoutNode;
import g0.e;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.V;

public final class LazyGridState implements S {
    public static final int $stable;
    public static final LazyGridState.Companion Companion;
    public final A a;
    public final C b;
    public final D0 c;
    public final o d;
    public float e;
    public final S f;
    public int g;
    public boolean h;
    public P0 i;
    public final K j;
    public final AwaitFirstLayoutModifier k;
    public final D l;
    public final m m;
    public final c0 n;
    public final J o;
    public final g p;
    public final Z q;
    public final D0 r;
    public final D0 s;
    public final D0 t;
    public final D0 u;
    public static final i v;

    static {
        LazyGridState.Companion = new LazyGridState.Companion(null);
        LazyGridState.v = ListSaverKt.listSaver(LazyGridState.Companion.Saver.1.INSTANCE, LazyGridState.Companion.Saver.2.INSTANCE);
    }

    public LazyGridState() {
        this(0, 0, null, 7, null);
    }

    public LazyGridState(int v, int v1) {
        this(v, v1, B.LazyGridPrefetchStrategy$default(0, 1, null));
    }

    public LazyGridState(int v, int v1, int v2, s s0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        this(v, v1);
    }

    public LazyGridState(int v, int v1, A a0) {
        super();
        this.a = a0;
        C c0 = new C(v, v1);
        this.b = c0;
        this.c = N1.mutableStateOf(LazyGridStateKt.access$getEmptyLazyGridLayoutInfo$p(), N1.neverEqualPolicy());
        this.d = n.MutableInteractionSource();
        this.f = ScrollableStateKt.ScrollableState(new l() {
            {
                LazyGridState.this = lazyGridState0;
                super(1);
            }

            public final Float invoke(float f) {
                return (float)(-LazyGridState.this.onScroll$foundation_release(-f));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).floatValue());
            }
        });
        this.h = true;
        this.j = new K(this);
        this.k = new AwaitFirstLayoutModifier();
        this.l = new D();
        this.m = new m();
        this.n = new c0(((a)a0).getPrefetchScheduler(), new l(v) {
            final int $firstVisibleItemIndex;

            {
                LazyGridState.this = lazyGridState0;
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
                ((a)LazyGridState.access$getPrefetchStrategy$p(LazyGridState.this)).onNestedPrefetch(j00, this.$firstVisibleItemIndex);
            }
        });
        this.o = new J(this);
        this.p = new g(this);
        this.q = new Z();
        c0.getNearestRangeState();
        this.r = k0.constructor-impl$default(null, 1, null);
        this.s = k0.constructor-impl$default(null, 1, null);
        this.t = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.u = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
    }

    public LazyGridState(int v, int v1, A a0, int v2, s s0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        if((v2 & 4) != 0) {
            a0 = B.LazyGridPrefetchStrategy$default(0, 1, null);
        }
        this(v, v1, a0);
    }

    public static final D0 access$getLayoutInfoState$p(LazyGridState lazyGridState0) {
        return lazyGridState0.c;
    }

    public static final A access$getPrefetchStrategy$p(LazyGridState lazyGridState0) {
        return lazyGridState0.a;
    }

    public static final i access$getSaver$cp() {
        return LazyGridState.v;
    }

    public static final void access$setRemeasurement$p(LazyGridState lazyGridState0, P0 p00) {
        lazyGridState0.i = p00;
    }

    public final Object animateScrollToItem(int v, int v1, d d0) {
        int v2 = this.getSlotsPerLine$foundation_release();
        e e0 = this.getDensity$foundation_release();
        Object object0 = LazyAnimateScrollKt.animateScrollToItem(this.p, v, v1, v2 * 100, e0, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object animateScrollToItem$default(LazyGridState lazyGridState0, int v, int v1, d d0, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        return lazyGridState0.animateScrollToItem(v, v1, d0);
    }

    public final void applyMeasureResult$foundation_release(u u0, boolean z) {
        this.e -= u0.getConsumedScroll();
        this.c.setValue(u0);
        Boolean boolean0 = Boolean.valueOf(u0.getCanScrollBackward());
        this.u.setValue(boolean0);
        this.t.setValue(Boolean.valueOf(u0.getCanScrollForward()));
        C c0 = this.b;
        if(z) {
            c0.updateScrollOffset(u0.getFirstVisibleLineScrollOffset());
        }
        else {
            c0.updateFromMeasureResult(u0);
            if(this.h) {
                ((a)this.a).onVisibleItemsUpdated(this.o, u0);
            }
        }
        ++this.g;
    }

    public static void applyMeasureResult$foundation_release$default(LazyGridState lazyGridState0, u u0, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        lazyGridState0.applyMeasureResult$foundation_release(u0, z);
    }

    @Override  // androidx.compose.foundation.gestures.S
    public float dispatchRawDelta(float f) {
        return this.f.dispatchRawDelta(f);
    }

    public final AwaitFirstLayoutModifier getAwaitLayoutModifier$foundation_release() {
        return this.k;
    }

    public final m getBeyondBoundsInfo$foundation_release() {
        return this.m;
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getCanScrollBackward() {
        return ((Boolean)this.u.getValue()).booleanValue();
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getCanScrollForward() {
        return ((Boolean)this.t.getValue()).booleanValue();
    }

    public final e getDensity$foundation_release() {
        return ((u)this.c.getValue()).getDensity();
    }

    public final int getFirstVisibleItemIndex() {
        return this.b.getIndex();
    }

    public final int getFirstVisibleItemScrollOffset() {
        return this.b.getScrollOffset();
    }

    public final androidx.compose.foundation.interaction.m getInteractionSource() {
        return this.d;
    }

    public final o getInternalInteractionSource$foundation_release() {
        return this.d;
    }

    public final D getItemAnimator$foundation_release() {
        return this.l;
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getLastScrolledBackward() {
        return this.f.getLastScrolledBackward();
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getLastScrolledForward() {
        return this.f.getLastScrolledForward();
    }

    public final t getLayoutInfo() {
        return (t)this.c.getValue();
    }

    public final D0 getMeasurementScopeInvalidator-zYiylxw$foundation_release() {
        return this.s;
    }

    public final q getNearestRange$foundation_release() {
        return (q)this.b.getNearestRangeState().getValue();
    }

    public final int getNumMeasurePasses$foundation_release() {
        return this.g;
    }

    public final Z getPinnedItems$foundation_release() {
        return this.q;
    }

    public final D0 getPlacementScopeInvalidator-zYiylxw$foundation_release() {
        return this.r;
    }

    public final c0 getPrefetchState$foundation_release() {
        return this.n;
    }

    public final boolean getPrefetchingEnabled$foundation_release() {
        return this.h;
    }

    public final P0 getRemeasurement$foundation_release() {
        return this.i;
    }

    public final Q0 getRemeasurementModifier$foundation_release() {
        return this.j;
    }

    public final float getScrollToBeConsumed$foundation_release() {
        return this.e;
    }

    public final int getSlotsPerLine$foundation_release() {
        return ((u)this.c.getValue()).getSlotsPerLine();
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean isScrollInProgress() {
        return this.f.isScrollInProgress();
    }

    public final float onScroll$foundation_release(float f) {
        if(f < 0.0f && !this.getCanScrollForward() || f > 0.0f && !this.getCanScrollBackward()) {
            return 0.0f;
        }
        if(Math.abs(this.e) > 0.5f) {
            throw new IllegalStateException(("entered drag with non-zero pending scroll: " + this.e).toString());
        }
        float f1 = this.e + f;
        this.e = f1;
        if(Math.abs(f1) > 0.5f) {
            u u0 = (u)this.c.getValue();
            float f2 = this.e;
            boolean z = u0.tryToApplyScrollWithoutRemeasure(W7.d.roundToInt(f2));
            J j0 = this.o;
            A a0 = this.a;
            if(z) {
                this.applyMeasureResult$foundation_release(u0, true);
                k0.invalidateScope-impl(this.r);
                float f3 = f2 - this.e;
                if(this.h) {
                    ((a)a0).onScroll(j0, f3, u0);
                }
            }
            else {
                P0 p00 = this.i;
                if(p00 != null) {
                    ((LayoutNode)p00).forceRemeasure();
                }
                float f4 = f2 - this.e;
                t t0 = this.getLayoutInfo();
                if(this.h) {
                    ((a)a0).onScroll(j0, f4, t0);
                }
            }
        }
        if(Math.abs(this.e) <= 0.5f) {
            return f;
        }
        float f5 = f - this.e;
        this.e = 0.0f;
        return f5;
    }

    public final void requestScrollToItem(int v, int v1) {
        if(this.isScrollInProgress()) {
            kotlinx.coroutines.l.launch$default(((u)this.c.getValue()).getCoroutineScope(), null, null, new p(null) {
                int label;

                {
                    LazyGridState.this = lazyGridState0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.compose.foundation.lazy.grid.LazyGridState.requestScrollToItem.1(LazyGridState.this, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.foundation.lazy.grid.LazyGridState.requestScrollToItem.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            this.label = 1;
                            return ScrollExtensionsKt.stopScroll$default(LazyGridState.this, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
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

    public static void requestScrollToItem$default(LazyGridState lazyGridState0, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        lazyGridState0.requestScrollToItem(v, v1);
    }

    @Override  // androidx.compose.foundation.gestures.S
    public Object scroll(MutatePriority mutatePriority0, p p0, d d0) {
        LazyGridState lazyGridState0;
        androidx.compose.foundation.lazy.grid.LazyGridState.scroll.1 lazyGridState$scroll$10;
        if(d0 instanceof androidx.compose.foundation.lazy.grid.LazyGridState.scroll.1) {
            lazyGridState$scroll$10 = (androidx.compose.foundation.lazy.grid.LazyGridState.scroll.1)d0;
            int v = lazyGridState$scroll$10.label;
            if((v & 0x80000000) == 0) {
                lazyGridState$scroll$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        LazyGridState.this = lazyGridState0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return LazyGridState.this.scroll(null, null, this);
                    }
                };
            }
            else {
                lazyGridState$scroll$10.label = v ^ 0x80000000;
            }
        }
        else {
            lazyGridState$scroll$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    LazyGridState.this = lazyGridState0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return LazyGridState.this.scroll(null, null, this);
                }
            };
        }
        Object object0 = lazyGridState$scroll$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(lazyGridState$scroll$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                lazyGridState$scroll$10.L$0 = this;
                lazyGridState$scroll$10.L$1 = mutatePriority0;
                lazyGridState$scroll$10.L$2 = p0;
                lazyGridState$scroll$10.label = 1;
                if(this.k.waitForFirstLayout(lazyGridState$scroll$10) == object1) {
                    return object1;
                }
                lazyGridState0 = this;
                break;
            }
            case 1: {
                p0 = (p)lazyGridState$scroll$10.L$2;
                mutatePriority0 = (MutatePriority)lazyGridState$scroll$10.L$1;
                lazyGridState0 = (LazyGridState)lazyGridState$scroll$10.L$0;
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
        lazyGridState$scroll$10.L$0 = null;
        lazyGridState$scroll$10.L$1 = null;
        lazyGridState$scroll$10.L$2 = null;
        lazyGridState$scroll$10.label = 2;
        return lazyGridState0.f.scroll(mutatePriority0, p0, lazyGridState$scroll$10) == object1 ? object1 : L.INSTANCE;
    }

    public final Object scrollToItem(int v, int v1, d d0) {
        Object object0 = S.scroll$default(this, null, new p(v, v1, null) {
            final int $index;
            final int $scrollOffset;
            int label;

            {
                LazyGridState.this = lazyGridState0;
                this.$index = v;
                this.$scrollOffset = v1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.foundation.lazy.grid.LazyGridState.scrollToItem.2(LazyGridState.this, this.$index, this.$scrollOffset, d0);
            }

            public final Object invoke(androidx.compose.foundation.gestures.J j0, d d0) {
                return ((androidx.compose.foundation.lazy.grid.LazyGridState.scrollToItem.2)this.create(j0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((androidx.compose.foundation.gestures.J)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                LazyGridState.this.snapToItemIndexInternal$foundation_release(this.$index, this.$scrollOffset, true);
                return L.INSTANCE;
            }
        }, d0, 1, null);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object scrollToItem$default(LazyGridState lazyGridState0, int v, int v1, d d0, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        return lazyGridState0.scrollToItem(v, v1, d0);
    }

    public final void setPrefetchingEnabled$foundation_release(boolean z) {
        this.h = z;
    }

    public final void snapToItemIndexInternal$foundation_release(int v, int v1, boolean z) {
        C c0 = this.b;
        if(c0.getIndex() != v || c0.getScrollOffset() != v1) {
            this.l.reset();
        }
        c0.requestPositionAndForgetLastKnownKey(v, v1);
        if(z) {
            P0 p00 = this.i;
            if(p00 != null) {
                ((LayoutNode)p00).forceRemeasure();
            }
        }
        else {
            k0.invalidateScope-impl(this.s);
        }
    }

    public final int updateScrollPositionIfTheFirstItemWasMoved$foundation_release(androidx.compose.foundation.lazy.grid.n n0, int v) {
        return this.b.updateScrollPositionIfTheFirstItemWasMoved(n0, v);
    }
}

