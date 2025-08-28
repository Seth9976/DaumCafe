package androidx.compose.material3.pulltorefresh;

import O.i;
import U7.p;
import Z7.B;
import androidx.compose.runtime.U0;
import androidx.compose.runtime.z0;
import androidx.compose.ui.input.nestedscroll.a;
import androidx.compose.ui.input.nestedscroll.c;
import androidx.compose.ui.node.h;
import androidx.compose.ui.node.j;
import androidx.compose.ui.node.m;
import androidx.compose.ui.platform.CompositionLocalsKt;
import g0.J;
import g0.K;
import g0.e;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

public final class PullToRefreshModifierNode extends m implements a, h {
    public static final int $stable = 8;
    public boolean q;
    public U7.a r;
    public boolean s;
    public b t;
    public float u;
    public final j v;
    public final z0 w;
    public final z0 x;

    public PullToRefreshModifierNode(boolean z, U7.a a0, boolean z1, b b0, float f, s s0) {
        super();
        this.q = z;
        this.r = a0;
        this.s = z1;
        this.t = b0;
        this.u = f;
        this.v = c.nestedScrollModifierNode(this, null);
        this.w = U0.mutableFloatStateOf(0.0f);
        this.x = U0.mutableFloatStateOf(0.0f);
    }

    public static final float access$getVerticalOffset(PullToRefreshModifierNode pullToRefreshModifierNode0) {
        return pullToRefreshModifierNode0.w.getFloatValue();
    }

    public static final Object access$onRelease(PullToRefreshModifierNode pullToRefreshModifierNode0, float f, d d0) {
        return pullToRefreshModifierNode0.i(f, d0);
    }

    public final Object e(d d0) {
        PullToRefreshModifierNode pullToRefreshModifierNode0;
        PullToRefreshModifierNode.animateToHidden.1 pullToRefreshModifierNode$animateToHidden$10;
        if(d0 instanceof PullToRefreshModifierNode.animateToHidden.1) {
            pullToRefreshModifierNode$animateToHidden$10 = (PullToRefreshModifierNode.animateToHidden.1)d0;
            int v = pullToRefreshModifierNode$animateToHidden$10.label;
            if((v & 0x80000000) == 0) {
                pullToRefreshModifierNode$animateToHidden$10 = new PullToRefreshModifierNode.animateToHidden.1(this, d0);
            }
            else {
                pullToRefreshModifierNode$animateToHidden$10.label = v ^ 0x80000000;
            }
        }
        else {
            pullToRefreshModifierNode$animateToHidden$10 = new PullToRefreshModifierNode.animateToHidden.1(this, d0);
        }
        Object object0 = pullToRefreshModifierNode$animateToHidden$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(pullToRefreshModifierNode$animateToHidden$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                pullToRefreshModifierNode$animateToHidden$10.L$0 = this;
                pullToRefreshModifierNode$animateToHidden$10.label = 1;
                if(((androidx.compose.material3.pulltorefresh.d)this.t).animateToHidden(pullToRefreshModifierNode$animateToHidden$10) == object1) {
                    return object1;
                }
                pullToRefreshModifierNode0 = this;
                break;
            }
            case 1: {
                pullToRefreshModifierNode0 = (PullToRefreshModifierNode)pullToRefreshModifierNode$animateToHidden$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        pullToRefreshModifierNode0.x.setFloatValue(0.0f);
        pullToRefreshModifierNode0.w.setFloatValue(0.0f);
        return L.INSTANCE;
    }

    public final Object f(d d0) {
        PullToRefreshModifierNode pullToRefreshModifierNode0;
        PullToRefreshModifierNode.animateToThreshold.1 pullToRefreshModifierNode$animateToThreshold$10;
        if(d0 instanceof PullToRefreshModifierNode.animateToThreshold.1) {
            pullToRefreshModifierNode$animateToThreshold$10 = (PullToRefreshModifierNode.animateToThreshold.1)d0;
            int v = pullToRefreshModifierNode$animateToThreshold$10.label;
            if((v & 0x80000000) == 0) {
                pullToRefreshModifierNode$animateToThreshold$10 = new PullToRefreshModifierNode.animateToThreshold.1(this, d0);
            }
            else {
                pullToRefreshModifierNode$animateToThreshold$10.label = v ^ 0x80000000;
            }
        }
        else {
            pullToRefreshModifierNode$animateToThreshold$10 = new PullToRefreshModifierNode.animateToThreshold.1(this, d0);
        }
        Object object0 = pullToRefreshModifierNode$animateToThreshold$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(pullToRefreshModifierNode$animateToThreshold$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                pullToRefreshModifierNode$animateToThreshold$10.L$0 = this;
                pullToRefreshModifierNode$animateToThreshold$10.label = 1;
                if(((androidx.compose.material3.pulltorefresh.d)this.t).animateToThreshold(pullToRefreshModifierNode$animateToThreshold$10) == object1) {
                    return object1;
                }
                pullToRefreshModifierNode0 = this;
                break;
            }
            case 1: {
                pullToRefreshModifierNode0 = (PullToRefreshModifierNode)pullToRefreshModifierNode$animateToThreshold$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        float f = (float)pullToRefreshModifierNode0.h();
        pullToRefreshModifierNode0.x.setFloatValue(f);
        float f1 = (float)pullToRefreshModifierNode0.h();
        pullToRefreshModifierNode0.w.setFloatValue(f1);
        return L.INSTANCE;
    }

    public final long g(long v) {
        float f2;
        if(this.q) {
            return O.j.Offset(0.0f, 0.0f);
        }
        z0 z00 = this.x;
        float f = B.coerceAtLeast(i.getY-impl(v) + z00.getFloatValue(), 0.0f);
        float f1 = f - z00.getFloatValue();
        z00.setFloatValue(f);
        if(z00.getFloatValue() * 0.5f <= ((float)this.h())) {
            f2 = z00.getFloatValue() * 0.5f;
        }
        else {
            float f3 = B.coerceIn(Math.abs(z00.getFloatValue() * 0.5f / ((float)this.h())) - 1.0f, 0.0f, 2.0f);
            float f4 = ((float)this.h()) * (f3 - ((float)Math.pow(f3, 2.0)) / 4.0f);
            f2 = ((float)this.h()) + f4;
        }
        this.w.setFloatValue(f2);
        return O.j.Offset(0.0f, f1);
    }

    public final boolean getEnabled() {
        return this.s;
    }

    public final U7.a getOnRefresh() {
        return this.r;
    }

    public final b getState() {
        return this.t;
    }

    public final float getThreshold-D9Ej5fM() {
        return this.u;
    }

    public final int h() {
        return ((e)androidx.compose.ui.node.i.currentValueOf(this, CompositionLocalsKt.getLocalDensity())).roundToPx-0680j_4(this.u);
    }

    public final Object i(float f, d d0) {
        PullToRefreshModifierNode pullToRefreshModifierNode0;
        PullToRefreshModifierNode.onRelease.1 pullToRefreshModifierNode$onRelease$10;
        if(d0 instanceof PullToRefreshModifierNode.onRelease.1) {
            pullToRefreshModifierNode$onRelease$10 = (PullToRefreshModifierNode.onRelease.1)d0;
            int v = pullToRefreshModifierNode$onRelease$10.label;
            if((v & 0x80000000) == 0) {
                pullToRefreshModifierNode$onRelease$10 = new PullToRefreshModifierNode.onRelease.1(this, d0);
            }
            else {
                pullToRefreshModifierNode$onRelease$10.label = v ^ 0x80000000;
            }
        }
        else {
            pullToRefreshModifierNode$onRelease$10 = new PullToRefreshModifierNode.onRelease.1(this, d0);
        }
        Object object0 = pullToRefreshModifierNode$onRelease$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(pullToRefreshModifierNode$onRelease$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(this.q) {
                    return O7.a.boxFloat(0.0f);
                }
                if(this.x.getFloatValue() * 0.5f > ((float)this.h())) {
                    pullToRefreshModifierNode$onRelease$10.L$0 = this;
                    pullToRefreshModifierNode$onRelease$10.F$0 = f;
                    pullToRefreshModifierNode$onRelease$10.label = 1;
                    if(this.f(pullToRefreshModifierNode$onRelease$10) == object1) {
                        return object1;
                    }
                    pullToRefreshModifierNode0 = this;
                    pullToRefreshModifierNode0.r.invoke();
                }
                else {
                    pullToRefreshModifierNode$onRelease$10.L$0 = this;
                    pullToRefreshModifierNode$onRelease$10.F$0 = f;
                    pullToRefreshModifierNode$onRelease$10.label = 2;
                    if(this.e(pullToRefreshModifierNode$onRelease$10) == object1) {
                        return object1;
                    }
                    pullToRefreshModifierNode0 = this;
                }
                break;
            }
            case 1: {
                f = pullToRefreshModifierNode$onRelease$10.F$0;
                pullToRefreshModifierNode0 = (PullToRefreshModifierNode)pullToRefreshModifierNode$onRelease$10.L$0;
                r.throwOnFailure(object0);
                pullToRefreshModifierNode0.r.invoke();
                break;
            }
            case 2: {
                f = pullToRefreshModifierNode$onRelease$10.F$0;
                pullToRefreshModifierNode0 = (PullToRefreshModifierNode)pullToRefreshModifierNode$onRelease$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(pullToRefreshModifierNode0.x.getFloatValue() == 0.0f) {
            f = 0.0f;
        }
        else if(f < 0.0f) {
            f = 0.0f;
        }
        pullToRefreshModifierNode0.x.setFloatValue(0.0f);
        return O7.a.boxFloat(f);
    }

    public final boolean isRefreshing() {
        return this.q;
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        this.b(this.v);
        l.launch$default(this.getCoroutineScope(), null, null, new p(null) {
            int label;

            {
                PullToRefreshModifierNode.this = pullToRefreshModifierNode0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode.onAttach.1(PullToRefreshModifierNode.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode.onAttach.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        if(PullToRefreshModifierNode.this.isRefreshing()) {
                            this.label = 1;
                            if(((androidx.compose.material3.pulltorefresh.d)PullToRefreshModifierNode.this.getState()).snapTo(1.0f, this) == object1) {
                                return object1;
                            }
                        }
                        else {
                            this.label = 2;
                            if(((androidx.compose.material3.pulltorefresh.d)PullToRefreshModifierNode.this.getState()).snapTo(0.0f, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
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

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public Object onPostFling-RZ2iAVY(long v, long v1, d d0) {
        return a.super.onPostFling-RZ2iAVY(v, v1, d0);
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public long onPostScroll-DzOQY0M(long v, long v1, int v2) {
        if(((androidx.compose.material3.pulltorefresh.d)this.t).isAnimating()) {
            return i.Companion.getZero-F1C5BW0();
        }
        if(!this.s) {
            return i.Companion.getZero-F1C5BW0();
        }
        if(androidx.compose.ui.input.nestedscroll.e.equals-impl0(v2, androidx.compose.ui.input.nestedscroll.e.Companion.getUserInput-WNlRxjI())) {
            long v3 = this.g(v1);
            l.launch$default(this.getCoroutineScope(), null, null, new p(null) {
                int label;

                {
                    PullToRefreshModifierNode.this = pullToRefreshModifierNode0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode.onPostScroll.1(PullToRefreshModifierNode.this, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode.onPostScroll.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            float f = PullToRefreshModifierNode.access$getVerticalOffset(PullToRefreshModifierNode.this) / ((float)PullToRefreshModifierNode.this.h());
                            this.label = 1;
                            return ((androidx.compose.material3.pulltorefresh.d)PullToRefreshModifierNode.this.getState()).snapTo(f, this) == object1 ? object1 : L.INSTANCE;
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
            return v3;
        }
        return i.Companion.getZero-F1C5BW0();
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public Object onPreFling-QWom1Mo(long v, d d0) {
        androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode.onPreFling.1 pullToRefreshModifierNode$onPreFling$10;
        if(d0 instanceof androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode.onPreFling.1) {
            pullToRefreshModifierNode$onPreFling$10 = (androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode.onPreFling.1)d0;
            int v1 = pullToRefreshModifierNode$onPreFling$10.label;
            if((v1 & 0x80000000) == 0) {
                pullToRefreshModifierNode$onPreFling$10 = new ContinuationImpl(d0) {
                    float F$0;
                    int label;
                    Object result;

                    {
                        PullToRefreshModifierNode.this = pullToRefreshModifierNode0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return PullToRefreshModifierNode.this.onPreFling-QWom1Mo(0L, this);
                    }
                };
            }
            else {
                pullToRefreshModifierNode$onPreFling$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            pullToRefreshModifierNode$onPreFling$10 = new ContinuationImpl(d0) {
                float F$0;
                int label;
                Object result;

                {
                    PullToRefreshModifierNode.this = pullToRefreshModifierNode0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return PullToRefreshModifierNode.this.onPreFling-QWom1Mo(0L, this);
                }
            };
        }
        Object object0 = pullToRefreshModifierNode$onPreFling$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(pullToRefreshModifierNode$onPreFling$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                pullToRefreshModifierNode$onPreFling$10.F$0 = 0.0f;
                pullToRefreshModifierNode$onPreFling$10.label = 1;
                object0 = this.i(J.getY-impl(v), pullToRefreshModifierNode$onPreFling$10);
                return object0 == object1 ? object1 : J.box-impl(K.Velocity(0.0f, ((Number)object0).floatValue()));
            }
            case 1: {
                float f = pullToRefreshModifierNode$onPreFling$10.F$0;
                r.throwOnFailure(object0);
                return J.box-impl(K.Velocity(f, ((Number)object0).floatValue()));
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public long onPreScroll-OzD1aCk(long v, int v1) {
        if(((androidx.compose.material3.pulltorefresh.d)this.t).isAnimating()) {
            return i.Companion.getZero-F1C5BW0();
        }
        if(!this.s) {
            return i.Companion.getZero-F1C5BW0();
        }
        return !androidx.compose.ui.input.nestedscroll.e.equals-impl0(v1, androidx.compose.ui.input.nestedscroll.e.Companion.getUserInput-WNlRxjI()) || i.getY-impl(v) >= 0.0f ? i.Companion.getZero-F1C5BW0() : this.g(v);
    }

    public final void setEnabled(boolean z) {
        this.s = z;
    }

    public final void setOnRefresh(U7.a a0) {
        this.r = a0;
    }

    public final void setRefreshing(boolean z) {
        this.q = z;
    }

    public final void setState(b b0) {
        this.t = b0;
    }

    public final void setThreshold-0680j_4(float f) {
        this.u = f;
    }

    public final void update() {
        l.launch$default(this.getCoroutineScope(), null, null, new p(null) {
            int label;

            {
                PullToRefreshModifierNode.this = pullToRefreshModifierNode0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode.update.1(PullToRefreshModifierNode.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode.update.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        if(PullToRefreshModifierNode.this.isRefreshing()) {
                            this.label = 2;
                            if(PullToRefreshModifierNode.this.f(this) == object1) {
                                return object1;
                            }
                        }
                        else {
                            this.label = 1;
                            if(PullToRefreshModifierNode.this.e(this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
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
}

