package androidx.compose.foundation.pager;

import O.i;
import U7.a;
import U7.l;
import U7.p;
import Z7.B;
import Z7.q;
import androidx.compose.animation.core.f;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.J;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.S;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.n;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.foundation.lazy.layout.Z;
import androidx.compose.foundation.lazy.layout.b0;
import androidx.compose.foundation.lazy.layout.c0;
import androidx.compose.foundation.lazy.layout.j;
import androidx.compose.foundation.lazy.layout.k0;
import androidx.compose.foundation.lazy.layout.m;
import androidx.compose.foundation.lazy.layout.r0;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.D1;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.snapshots.k;
import androidx.compose.ui.layout.P0;
import androidx.compose.ui.layout.Q0;
import androidx.compose.ui.node.LayoutNode;
import g0.d;
import g0.e;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.V;

public abstract class PagerState implements S {
    public static final int $stable;
    public final D0 A;
    public final C B;
    public long C;
    public final Z D;
    public final D0 E;
    public final D0 F;
    public final D0 G;
    public final D0 H;
    public final D0 I;
    public final D0 J;
    public final D0 a;
    public final j b;
    public final w c;
    public int d;
    public int e;
    public long f;
    public long g;
    public float h;
    public float i;
    public final S j;
    public int k;
    public int l;
    public boolean m;
    public int n;
    public b0 o;
    public boolean p;
    public final D0 q;
    public e r;
    public final o s;
    public final A0 t;
    public final A0 u;
    public final a2 v;
    public final a2 w;
    public final c0 x;
    public final m y;
    public final AwaitFirstLayoutModifier z;

    public PagerState() {
        this(0, 0.0f, null, 7, null);
    }

    public PagerState(int v, float f) {
        this(v, f, null);
    }

    public PagerState(int v, float f, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        if((v1 & 2) != 0) {
            f = 0.0f;
        }
        this(v, f);
    }

    public PagerState(int v, float f, r0 r00) {
        super();
        if(-0.5 > ((double)f) || ((double)f) > 0.5) {
            throw new IllegalArgumentException(("currentPageOffsetFraction " + f + " is not within the range -0.5 to 0.5").toString());
        }
        this.a = S1.mutableStateOf$default(i.box-impl(i.Companion.getZero-F1C5BW0()), null, 2, null);
        this.b = androidx.compose.foundation.pager.s.PagerLazyAnimateScrollScope(this);
        w w0 = new w(v, f, this);
        this.c = w0;
        this.d = v;
        this.f = 0x7FFFFFFFFFFFFFFFL;
        this.j = ScrollableStateKt.ScrollableState(new l() {
            {
                PagerState.this = pagerState0;
                super(1);
            }

            public final Float invoke(float f) {
                return PagerState.access$performScroll(PagerState.this, f);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).floatValue());
            }
        });
        this.m = true;
        this.n = -1;
        this.q = N1.mutableStateOf(PagerStateKt.getEmptyLayoutInfo(), N1.neverEqualPolicy());
        this.r = PagerStateKt.access$getUnitDensity$p();
        this.s = n.MutableInteractionSource();
        this.t = D1.mutableIntStateOf(-1);
        this.u = D1.mutableIntStateOf(v);
        this.v = N1.derivedStateOf(N1.structuralEqualityPolicy(), new a() {
            {
                PagerState.this = pagerState0;
                super(0);
            }

            // 去混淆评级： 低(20)
            public final Integer invoke() {
                return PagerState.this.isScrollInProgress() ? PagerState.access$getSettledPageState(PagerState.this) : PagerState.this.getCurrentPage();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.w = N1.derivedStateOf(N1.structuralEqualityPolicy(), new a() {
            {
                PagerState.this = pagerState0;
                super(0);
            }

            public final Integer invoke() {
                int v;
                if(!PagerState.this.isScrollInProgress()) {
                    v = PagerState.this.getCurrentPage();
                    return PagerState.access$coerceInPageRange(PagerState.this, v);
                }
                if(PagerState.access$getProgrammaticScrollTargetPage(PagerState.this) != -1) {
                    v = PagerState.access$getProgrammaticScrollTargetPage(PagerState.this);
                    return PagerState.access$coerceInPageRange(PagerState.this, v);
                }
                if(Math.abs(PagerState.this.getCurrentPageOffsetFraction()) >= Math.abs(PagerState.this.getPositionThresholdFraction$foundation_release())) {
                    return PagerState.this.getLastScrolledForward() ? PagerState.access$coerceInPageRange(PagerState.this, PagerState.this.getFirstVisiblePage$foundation_release() + 1) : PagerState.access$coerceInPageRange(PagerState.this, PagerState.this.getFirstVisiblePage$foundation_release());
                }
                v = PagerState.this.getCurrentPage();
                return PagerState.access$coerceInPageRange(PagerState.this, v);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.x = new c0(r00, null, 2, null);
        this.y = new m();
        this.z = new AwaitFirstLayoutModifier();
        this.A = S1.mutableStateOf$default(null, null, 2, null);
        this.B = new C(this);
        this.C = d.Constraints$default(0, 0, 0, 0, 15, null);
        this.D = new Z();
        w0.getNearestRangeState();
        this.E = k0.constructor-impl$default(null, 1, null);
        this.F = k0.constructor-impl$default(null, 1, null);
        this.G = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.H = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.I = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.J = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
    }

    public PagerState(int v, float f, r0 r00, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        if((v1 & 2) != 0) {
            f = 0.0f;
        }
        if((v1 & 4) != 0) {
            r00 = null;
        }
        this(v, f, r00);
    }

    public final int a(int v) {
        return this.getPageCount() <= 0 ? 0 : B.coerceIn(v, 0, this.getPageCount() - 1);
    }

    public static final Object access$awaitScrollDependencies(PagerState pagerState0, kotlin.coroutines.d d0) {
        Object object0 = pagerState0.z.waitForFirstLayout(d0);
        return object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public static final int access$getProgrammaticScrollTargetPage(PagerState pagerState0) {
        return pagerState0.t.getIntValue();
    }

    public static final int access$getSettledPageState(PagerState pagerState0) {
        return pagerState0.u.getIntValue();
    }

    public static final float access$performScroll(PagerState pagerState0, float f) {
        pagerState0.getClass();
        long v = x.currentAbsoluteScrollOffset(pagerState0);
        float f1 = pagerState0.h + f;
        long v1 = W7.d.roundToLong(f1);
        pagerState0.h = f1 - ((float)v1);
        if(Math.abs(f) >= 0.0001f) {
            long v2 = v1 + v;
            long v3 = B.coerceIn(v2, pagerState0.g, pagerState0.f);
            boolean z = false;
            boolean z1 = Long.compare(v2, v3) != 0;
            long v4 = v3 - v;
            pagerState0.i = (float)v4;
            if(Math.abs(v4) != 0L) {
                pagerState0.I.setValue(Boolean.valueOf(((float)v4) > 0.0f));
                if(((float)v4) < 0.0f) {
                    z = true;
                }
                pagerState0.J.setValue(Boolean.valueOf(z));
            }
            t t0 = (t)pagerState0.q.getValue();
            if(t0.tryToApplyScrollWithoutRemeasure(-((int)v4))) {
                pagerState0.applyMeasureResult$foundation_release(t0, true);
                k0.invalidateScope-impl(pagerState0.E);
                ++pagerState0.l;
                return z1 ? v4.floatValue() : f;
            }
            pagerState0.c.applyScrollDelta(((int)v4));
            P0 p00 = pagerState0.getRemeasurement$foundation_release();
            if(p00 != null) {
                ((LayoutNode)p00).forceRemeasure();
            }
            ++pagerState0.k;
            return z1 ? v4.floatValue() : f;
        }
        return f;
    }

    public static final void access$setRemeasurement(PagerState pagerState0, P0 p00) {
        pagerState0.A.setValue(p00);
    }

    public final Object animateScrollToPage(int v, float f, androidx.compose.animation.core.e e0, kotlin.coroutines.d d0) {
        PagerState pagerState0;
        androidx.compose.foundation.pager.PagerState.animateScrollToPage.1 pagerState$animateScrollToPage$10;
        if(d0 instanceof androidx.compose.foundation.pager.PagerState.animateScrollToPage.1) {
            pagerState$animateScrollToPage$10 = (androidx.compose.foundation.pager.PagerState.animateScrollToPage.1)d0;
            int v1 = pagerState$animateScrollToPage$10.label;
            if((v1 & 0x80000000) == 0) {
                pagerState$animateScrollToPage$10 = new ContinuationImpl(d0) {
                    float F$0;
                    int I$0;
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        PagerState.this = pagerState0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return PagerState.this.animateScrollToPage(0, 0.0f, null, this);
                    }
                };
            }
            else {
                pagerState$animateScrollToPage$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            pagerState$animateScrollToPage$10 = new ContinuationImpl(d0) {
                float F$0;
                int I$0;
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    PagerState.this = pagerState0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return PagerState.this.animateScrollToPage(0, 0.0f, null, this);
                }
            };
        }
        Object object0 = pagerState$animateScrollToPage$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(pagerState$animateScrollToPage$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(v == this.getCurrentPage() && this.getCurrentPageOffsetFraction() == f || this.getPageCount() == 0) {
                    return L.INSTANCE;
                }
                pagerState$animateScrollToPage$10.L$0 = this;
                pagerState$animateScrollToPage$10.L$1 = e0;
                pagerState$animateScrollToPage$10.I$0 = v;
                pagerState$animateScrollToPage$10.F$0 = f;
                pagerState$animateScrollToPage$10.label = 1;
                Object object2 = this.z.waitForFirstLayout(pagerState$animateScrollToPage$10);
                if(object2 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                    object2 = L.INSTANCE;
                }
                if(object2 == object1) {
                    return object1;
                }
                pagerState0 = this;
                break;
            }
            case 1: {
                f = pagerState$animateScrollToPage$10.F$0;
                v = pagerState$animateScrollToPage$10.I$0;
                e0 = (androidx.compose.animation.core.e)pagerState$animateScrollToPage$10.L$1;
                pagerState0 = (PagerState)pagerState$animateScrollToPage$10.L$0;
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
        if(-0.5 > ((double)f) || ((double)f) > 0.5) {
            throw new IllegalArgumentException(("pageOffsetFraction " + f + " is not within the range -0.5 to 0.5").toString());
        }
        int v2 = pagerState0.a(v);
        float f1 = f * ((float)pagerState0.getPageSizeWithSpacing$foundation_release());
        androidx.compose.foundation.pager.PagerState.animateScrollToPage.3 pagerState$animateScrollToPage$30 = new p() {
            {
                PagerState.this = pagerState0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((J)object0), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(J j0, int v) {
                PagerState.this.updateTargetPage(j0, v);
            }
        };
        pagerState$animateScrollToPage$10.L$0 = null;
        pagerState$animateScrollToPage$10.L$1 = null;
        pagerState$animateScrollToPage$10.label = 2;
        return PagerStateKt.access$animateScrollToPage(pagerState0.b, v2, f1, e0, pagerState$animateScrollToPage$30, pagerState$animateScrollToPage$10) == object1 ? object1 : L.INSTANCE;
    }

    public static Object animateScrollToPage$default(PagerState pagerState0, int v, float f, androidx.compose.animation.core.e e0, kotlin.coroutines.d d0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateScrollToPage");
        }
        if((v1 & 2) != 0) {
            f = 0.0f;
        }
        if((v1 & 4) != 0) {
            e0 = f.spring$default(0.0f, 0.0f, null, 7, null);
        }
        return pagerState0.animateScrollToPage(v, f, e0, d0);
    }

    public final void applyMeasureResult$foundation_release(t t0, boolean z) {
        l l0 = null;
        w w0 = this.c;
        if(z) {
            w0.updateCurrentPageOffsetFraction(t0.getCurrentPageOffsetFraction());
        }
        else {
            w0.updateFromMeasureResult(t0);
            if(this.n != -1 && !t0.getVisiblePagesInfo().isEmpty()) {
                int v = this.p ? t0.getBeyondViewportPageCount() + ((androidx.compose.foundation.pager.f)(((g)s0.last(t0.getVisiblePagesInfo())))).getIndex() + 1 : ((androidx.compose.foundation.pager.f)(((g)s0.first(t0.getVisiblePagesInfo())))).getIndex() - t0.getBeyondViewportPageCount() - 1;
                if(this.n != v) {
                    this.n = -1;
                    b0 b00 = this.o;
                    if(b00 != null) {
                        b00.cancel();
                    }
                    this.o = null;
                }
            }
        }
        this.q.setValue(t0);
        this.G.setValue(Boolean.valueOf(t0.getCanScrollForward()));
        Boolean boolean0 = Boolean.valueOf(t0.getCanScrollBackward());
        this.H.setValue(boolean0);
        androidx.compose.foundation.pager.f f0 = t0.getFirstVisiblePage();
        if(f0 != null) {
            this.d = f0.getIndex();
        }
        this.e = t0.getFirstVisiblePageScrollOffset();
        k k0 = androidx.compose.runtime.snapshots.l.Companion;
        androidx.compose.runtime.snapshots.l l1 = k0.getCurrentThreadSnapshot();
        if(l1 != null) {
            l0 = l1.getReadObserver();
        }
        androidx.compose.runtime.snapshots.l l2 = k0.makeCurrentNonObservable(l1);
        try {
            if(Math.abs(this.i) > 0.5f && this.m && this.b(this.i)) {
                this.c(this.i, t0);
            }
        }
        catch(Throwable throwable0) {
            k0.restoreNonObservable(l1, l2, l0);
            throw throwable0;
        }
        k0.restoreNonObservable(l1, l2, l0);
        this.f = PagerStateKt.calculateNewMaxScrollOffset(t0, this.getPageCount());
        this.g = PagerStateKt.access$calculateNewMinScrollOffset(t0, this.getPageCount());
    }

    public static void applyMeasureResult$foundation_release$default(PagerState pagerState0, t t0, boolean z, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyMeasureResult");
        }
        if((v & 2) != 0) {
            z = false;
        }
        pagerState0.applyMeasureResult$foundation_release(t0, z);
    }

    public final boolean b(float f) {
        if(((t)this.getLayoutInfo()).getOrientation() == Orientation.Vertical) {
            return Math.signum(f) == Math.signum(-i.getY-impl(this.getUpDownDifference-F1C5BW0$foundation_release())) ? true : ((int)i.getX-impl(this.getUpDownDifference-F1C5BW0$foundation_release())) == 0 && ((int)i.getY-impl(this.getUpDownDifference-F1C5BW0$foundation_release())) == 0;
        }
        return Math.signum(f) == Math.signum(-i.getX-impl(this.getUpDownDifference-F1C5BW0$foundation_release())) ? true : ((int)i.getX-impl(this.getUpDownDifference-F1C5BW0$foundation_release())) == 0 && ((int)i.getY-impl(this.getUpDownDifference-F1C5BW0$foundation_release())) == 0;
    }

    public final void c(float f, t t0) {
        if(!this.m) {
            return;
        }
        if(!t0.getVisiblePagesInfo().isEmpty()) {
            boolean z = Float.compare(f, 0.0f) > 0;
            int v = z ? t0.getBeyondViewportPageCount() + ((androidx.compose.foundation.pager.f)(((g)s0.last(t0.getVisiblePagesInfo())))).getIndex() + 1 : ((androidx.compose.foundation.pager.f)(((g)s0.first(t0.getVisiblePagesInfo())))).getIndex() - t0.getBeyondViewportPageCount() - 1;
            if(v >= 0 && v < this.getPageCount()) {
                if(v != this.n) {
                    if(this.p != z) {
                        b0 b00 = this.o;
                        if(b00 != null) {
                            b00.cancel();
                        }
                    }
                    this.p = z;
                    this.n = v;
                    this.o = this.x.schedulePrefetch-0kLqBqw(v, this.C);
                }
                if(z) {
                    if(((float)(((androidx.compose.foundation.pager.f)(((g)s0.last(t0.getVisiblePagesInfo())))).getOffset() + (t0.getPageSpacing() + t0.getPageSize()) - t0.getViewportEndOffset())) < f) {
                        b0 b01 = this.o;
                        if(b01 != null) {
                            b01.markAsUrgent();
                        }
                    }
                }
                else if(((float)(t0.getViewportStartOffset() - ((androidx.compose.foundation.pager.f)(((g)s0.first(t0.getVisiblePagesInfo())))).getOffset())) < -f) {
                    b0 b02 = this.o;
                    if(b02 != null) {
                        b02.markAsUrgent();
                    }
                }
            }
        }
    }

    public static Object d(PagerState pagerState0, MutatePriority mutatePriority0, p p0, kotlin.coroutines.d d0) {
        PagerState.scroll.1 pagerState$scroll$10;
        if(d0 instanceof PagerState.scroll.1) {
            pagerState$scroll$10 = (PagerState.scroll.1)d0;
            int v = pagerState$scroll$10.label;
            if((v & 0x80000000) == 0) {
                pagerState$scroll$10 = new PagerState.scroll.1(pagerState0, d0);
            }
            else {
                pagerState$scroll$10.label = v ^ 0x80000000;
            }
        }
        else {
            pagerState$scroll$10 = new PagerState.scroll.1(pagerState0, d0);
        }
        Object object0 = pagerState$scroll$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(pagerState$scroll$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                pagerState$scroll$10.L$0 = pagerState0;
                pagerState$scroll$10.L$1 = mutatePriority0;
                pagerState$scroll$10.L$2 = p0;
                pagerState$scroll$10.label = 1;
                Object object2 = pagerState0.z.waitForFirstLayout(pagerState$scroll$10);
                if(object2 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                    object2 = L.INSTANCE;
                }
                if(object2 == object1) {
                    return object1;
                }
                goto label_27;
            }
            case 1: {
                p0 = (p)pagerState$scroll$10.L$2;
                mutatePriority0 = (MutatePriority)pagerState$scroll$10.L$1;
                pagerState0 = (PagerState)pagerState$scroll$10.L$0;
                r.throwOnFailure(object0);
            label_27:
                if(!pagerState0.isScrollInProgress()) {
                    int v1 = pagerState0.getCurrentPage();
                    pagerState0.u.setIntValue(v1);
                }
                pagerState$scroll$10.L$0 = pagerState0;
                pagerState$scroll$10.L$1 = null;
                pagerState$scroll$10.L$2 = null;
                pagerState$scroll$10.label = 2;
                if(pagerState0.j.scroll(mutatePriority0, p0, pagerState$scroll$10) == object1) {
                    return object1;
                }
                pagerState0.t.setIntValue(-1);
                return L.INSTANCE;
            }
            case 2: {
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        pagerState0 = (PagerState)pagerState$scroll$10.L$0;
        r.throwOnFailure(object0);
        pagerState0.t.setIntValue(-1);
        return L.INSTANCE;
    }

    @Override  // androidx.compose.foundation.gestures.S
    public float dispatchRawDelta(float f) {
        return this.j.dispatchRawDelta(f);
    }

    public final AwaitFirstLayoutModifier getAwaitLayoutModifier$foundation_release() {
        return this.z;
    }

    public final m getBeyondBoundsInfo$foundation_release() {
        return this.y;
    }

    @Override  // androidx.compose.foundation.gestures.S
    public final boolean getCanScrollBackward() {
        return ((Boolean)this.H.getValue()).booleanValue();
    }

    @Override  // androidx.compose.foundation.gestures.S
    public final boolean getCanScrollForward() {
        return ((Boolean)this.G.getValue()).booleanValue();
    }

    public final int getCurrentPage() {
        return this.c.getCurrentPage();
    }

    public final float getCurrentPageOffsetFraction() {
        return this.c.getCurrentPageOffsetFraction();
    }

    public final e getDensity$foundation_release() {
        return this.r;
    }

    public final int getFirstVisiblePage$foundation_release() {
        return this.d;
    }

    public final int getFirstVisiblePageOffset$foundation_release() {
        return this.e;
    }

    public final androidx.compose.foundation.interaction.m getInteractionSource() {
        return this.s;
    }

    public final o getInternalInteractionSource$foundation_release() {
        return this.s;
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getLastScrolledBackward() {
        return ((Boolean)this.J.getValue()).booleanValue();
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getLastScrolledForward() {
        return ((Boolean)this.I.getValue()).booleanValue();
    }

    public final androidx.compose.foundation.pager.o getLayoutInfo() {
        return (androidx.compose.foundation.pager.o)this.q.getValue();
    }

    public final int getLayoutWithMeasurement$foundation_release() {
        return this.k;
    }

    public final D0 getMeasurementScopeInvalidator-zYiylxw$foundation_release() {
        return this.F;
    }

    public final q getNearestRange$foundation_release() {
        return (q)this.c.getNearestRangeState().getValue();
    }

    public final int getNumMeasurePasses$foundation_release() {
        return this.k + this.l;
    }

    public final float getOffsetDistanceInPages(int v) {
        if(v >= 0 && v <= this.getPageCount()) {
            return ((float)(v - this.getCurrentPage())) - this.getCurrentPageOffsetFraction();
        }
        StringBuilder stringBuilder0 = net.daum.android.cafe.widget.errorlayout.d.f(v, "page ", " is not within the range 0 to ");
        stringBuilder0.append(this.getPageCount());
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public abstract int getPageCount();

    public final int getPageSize$foundation_release() {
        return ((t)this.q.getValue()).getPageSize();
    }

    public final int getPageSizeWithSpacing$foundation_release() {
        int v = this.getPageSize$foundation_release();
        return this.getPageSpacing$foundation_release() + v;
    }

    public final int getPageSpacing$foundation_release() {
        return ((t)this.q.getValue()).getPageSpacing();
    }

    public final Z getPinnedPages$foundation_release() {
        return this.D;
    }

    public final D0 getPlacementScopeInvalidator-zYiylxw$foundation_release() {
        return this.E;
    }

    public final float getPositionThresholdFraction$foundation_release() {
        return Math.min(this.r.toPx-0680j_4(PagerStateKt.getDefaultPositionThreshold()), ((float)this.getPageSize$foundation_release()) / 2.0f) / ((float)this.getPageSize$foundation_release());
    }

    public final c0 getPrefetchState$foundation_release() {
        return this.x;
    }

    public final boolean getPrefetchingEnabled$foundation_release() {
        return this.m;
    }

    public final long getPremeasureConstraints-msEJaDk$foundation_release() {
        return this.C;
    }

    public final P0 getRemeasurement$foundation_release() {
        return (P0)this.A.getValue();
    }

    public final Q0 getRemeasurementModifier$foundation_release() {
        return this.B;
    }

    public final int getSettledPage() {
        return ((Number)this.v.getValue()).intValue();
    }

    public final int getTargetPage() {
        return ((Number)this.w.getValue()).intValue();
    }

    public final long getUpDownDifference-F1C5BW0$foundation_release() {
        return ((i)this.a.getValue()).unbox-impl();
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean isScrollInProgress() {
        return this.j.isScrollInProgress();
    }

    public final int matchScrollPositionWithKey$foundation_release(PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider0, int v) {
        return this.c.matchPageWithKey(pagerLazyLayoutItemProvider0, v);
    }

    public static int matchScrollPositionWithKey$foundation_release$default(PagerState pagerState0, PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider0, int v, int v1, Object object0) {
        int v2;
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: matchScrollPositionWithKey");
        }
        if((v1 & 2) != 0) {
            k k0 = androidx.compose.runtime.snapshots.l.Companion;
            androidx.compose.runtime.snapshots.l l0 = k0.getCurrentThreadSnapshot();
            l l1 = l0 == null ? null : l0.getReadObserver();
            androidx.compose.runtime.snapshots.l l2 = k0.makeCurrentNonObservable(l0);
            try {
                v2 = pagerState0.c.getCurrentPage();
            }
            catch(Throwable throwable0) {
                k0.restoreNonObservable(l0, l2, l1);
                throw throwable0;
            }
            k0.restoreNonObservable(l0, l2, l1);
            return pagerState0.matchScrollPositionWithKey$foundation_release(pagerLazyLayoutItemProvider0, v2);
        }
        return pagerState0.matchScrollPositionWithKey$foundation_release(pagerLazyLayoutItemProvider0, v);
    }

    public final void requestScrollToPage(int v, float f) {
        if(this.isScrollInProgress()) {
            kotlinx.coroutines.l.launch$default(((t)this.q.getValue()).getCoroutineScope(), null, null, new p(null) {
                int label;

                {
                    PagerState.this = pagerState0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                    return new androidx.compose.foundation.pager.PagerState.requestScrollToPage.1(PagerState.this, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                }

                public final Object invoke(V v0, kotlin.coroutines.d d0) {
                    return ((androidx.compose.foundation.pager.PagerState.requestScrollToPage.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            this.label = 1;
                            return ScrollExtensionsKt.stopScroll$default(PagerState.this, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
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
        this.snapToItem$foundation_release(v, f, false);
    }

    public static void requestScrollToPage$default(PagerState pagerState0, int v, float f, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestScrollToPage");
        }
        if((v1 & 2) != 0) {
            f = 0.0f;
        }
        pagerState0.requestScrollToPage(v, f);
    }

    @Override  // androidx.compose.foundation.gestures.S
    public Object scroll(MutatePriority mutatePriority0, p p0, kotlin.coroutines.d d0) {
        return PagerState.d(this, mutatePriority0, p0, d0);
    }

    public final Object scrollToPage(int v, float f, kotlin.coroutines.d d0) {
        Object object0 = S.scroll$default(this, null, new p(f, v, null) {
            final int $page;
            final float $pageOffsetFraction;
            int label;

            {
                PagerState.this = pagerState0;
                this.$pageOffsetFraction = f;
                this.$page = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.compose.foundation.pager.PagerState.scrollToPage.2(PagerState.this, this.$pageOffsetFraction, this.$page, d0);
            }

            public final Object invoke(J j0, kotlin.coroutines.d d0) {
                return ((androidx.compose.foundation.pager.PagerState.scrollToPage.2)this.create(j0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((J)object0), ((kotlin.coroutines.d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        if(PagerState.access$awaitScrollDependencies(PagerState.this, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                float f = this.$pageOffsetFraction;
                if(Double.compare(-0.5, f) > 0 || ((double)f) > 0.5) {
                    throw new IllegalArgumentException(("pageOffsetFraction " + f + " is not within the range -0.5 to 0.5").toString());
                }
                int v = PagerState.this.a(this.$page);
                PagerState.this.snapToItem$foundation_release(v, this.$pageOffsetFraction, true);
                return L.INSTANCE;
            }
        }, d0, 1, null);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object scrollToPage$default(PagerState pagerState0, int v, float f, kotlin.coroutines.d d0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scrollToPage");
        }
        if((v1 & 2) != 0) {
            f = 0.0f;
        }
        return pagerState0.scrollToPage(v, f, d0);
    }

    public final void setDensity$foundation_release(e e0) {
        this.r = e0;
    }

    public final void setPrefetchingEnabled$foundation_release(boolean z) {
        this.m = z;
    }

    public final void setPremeasureConstraints-BRTryo0$foundation_release(long v) {
        this.C = v;
    }

    public final void setUpDownDifference-k-4lQ0M$foundation_release(long v) {
        i i0 = i.box-impl(v);
        this.a.setValue(i0);
    }

    public final void snapToItem$foundation_release(int v, float f, boolean z) {
        this.c.requestPositionAndForgetLastKnownKey(v, f);
        if(z) {
            P0 p00 = this.getRemeasurement$foundation_release();
            if(p00 != null) {
                ((LayoutNode)p00).forceRemeasure();
            }
        }
        else {
            k0.invalidateScope-impl(this.F);
        }
    }

    public final void updateCurrentPage(J j0, int v, float f) {
        this.snapToItem$foundation_release(v, f, true);
    }

    public static void updateCurrentPage$default(PagerState pagerState0, J j0, int v, float f, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateCurrentPage");
        }
        if((v1 & 2) != 0) {
            f = 0.0f;
        }
        pagerState0.updateCurrentPage(j0, v, f);
    }

    public final void updateTargetPage(J j0, int v) {
        int v1 = this.a(v);
        this.t.setIntValue(v1);
    }
}

