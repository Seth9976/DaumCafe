package androidx.compose.foundation;

import O.i;
import O.j;
import O.r;
import O.s;
import U7.l;
import U7.p;
import android.content.Context;
import android.os.Build.VERSION;
import android.widget.EdgeEffect;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.M1;
import androidx.compose.runtime.N1;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.input.nestedscroll.e;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.m;
import androidx.compose.ui.input.pointer.x;
import androidx.compose.ui.input.pointer.y;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.w;
import g0.B;
import g0.J;
import g0.K;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

public final class AndroidEdgeEffectOverscrollEffect implements l0 {
    public static final int $stable;
    public i a;
    public final H b;
    public final D0 c;
    public boolean d;
    public boolean e;
    public long f;
    public x g;
    public final w h;

    public AndroidEdgeEffectOverscrollEffect(Context context0, j0 j00) {
        super();
        F f0;
        H h0 = new H(context0, e0.toArgb-8_81llA(j00.getGlowColor-0d7_KjU()));
        this.b = h0;
        M1 m10 = N1.neverEqualPolicy();
        this.c = N1.mutableStateOf(L.INSTANCE, m10);
        this.d = true;
        this.f = r.Companion.getZero-NH-jbRc();
        androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect.effectModifier.1 androidEdgeEffectOverscrollEffect$effectModifier$10 = new p(null) {
            private Object L$0;
            int label;

            {
                AndroidEdgeEffectOverscrollEffect.this = androidEdgeEffectOverscrollEffect0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect.effectModifier.1(AndroidEdgeEffectOverscrollEffect.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(androidx.compose.ui.input.pointer.H h0, d d0) {
                return ((androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect.effectModifier.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((androidx.compose.ui.input.pointer.H)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        androidx.compose.ui.input.pointer.H h0 = (androidx.compose.ui.input.pointer.H)this.L$0;
                        androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect.effectModifier.1.1 androidEdgeEffectOverscrollEffect$effectModifier$1$10 = new p(null) {
                            private Object L$0;
                            int label;

                            {
                                AndroidEdgeEffectOverscrollEffect.this = androidEdgeEffectOverscrollEffect0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect.effectModifier.1.1(AndroidEdgeEffectOverscrollEffect.this, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(c c0, d d0) {
                                return ((androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect.effectModifier.1.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((c)object0), ((d)object1));
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object3;
                                c c0;
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        c0 = (c)this.L$0;
                                        this.L$0 = c0;
                                        this.label = 1;
                                        object0 = TapGestureDetectorKt.awaitFirstDown$default(c0, false, null, this, 2, null);
                                        if(object0 == object1) {
                                            return object1;
                                        }
                                        goto label_12;
                                    }
                                    case 1: {
                                        c0 = (c)this.L$0;
                                        kotlin.r.throwOnFailure(object0);
                                    label_12:
                                        x x0 = x.box-impl(((y)object0).getId-J3iCeTQ());
                                        AndroidEdgeEffectOverscrollEffect.access$setPointerId$p(AndroidEdgeEffectOverscrollEffect.this, x0);
                                        i i0 = i.box-impl(((y)object0).getPosition-F1C5BW0());
                                        AndroidEdgeEffectOverscrollEffect.access$setPointerPosition$p(AndroidEdgeEffectOverscrollEffect.this, i0);
                                        goto label_52;
                                    }
                                    case 2: {
                                        c0 = (c)this.L$0;
                                        kotlin.r.throwOnFailure(object0);
                                        break;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                do {
                                    List list0 = ((m)object0).getChanges();
                                    ArrayList arrayList0 = new ArrayList(list0.size());
                                    int v = list0.size();
                                    int v1 = 0;
                                    for(int v2 = 0; v2 < v; ++v2) {
                                        Object object2 = list0.get(v2);
                                        if(((y)object2).getPressed()) {
                                            arrayList0.add(object2);
                                        }
                                    }
                                    AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect0 = AndroidEdgeEffectOverscrollEffect.this;
                                    int v3 = arrayList0.size();
                                    while(true) {
                                        object3 = null;
                                        if(v1 < v3) {
                                            Object object4 = arrayList0.get(v1);
                                            if(x.equals-impl(((y)object4).getId-J3iCeTQ(), AndroidEdgeEffectOverscrollEffect.access$getPointerId$p(androidEdgeEffectOverscrollEffect0))) {
                                                object3 = object4;
                                            }
                                            else {
                                                ++v1;
                                                continue;
                                            }
                                        }
                                        break;
                                    }
                                    y y0 = (y)object3;
                                    if(y0 == null) {
                                        y0 = (y)s0.firstOrNull(arrayList0);
                                    }
                                    if(y0 != null) {
                                        x x1 = x.box-impl(y0.getId-J3iCeTQ());
                                        AndroidEdgeEffectOverscrollEffect.access$setPointerId$p(AndroidEdgeEffectOverscrollEffect.this, x1);
                                        i i1 = i.box-impl(y0.getPosition-F1C5BW0());
                                        AndroidEdgeEffectOverscrollEffect.access$setPointerPosition$p(AndroidEdgeEffectOverscrollEffect.this, i1);
                                    }
                                    if(arrayList0.isEmpty()) {
                                        AndroidEdgeEffectOverscrollEffect.access$setPointerId$p(AndroidEdgeEffectOverscrollEffect.this, null);
                                        return L.INSTANCE;
                                    }
                                label_52:
                                    this.L$0 = c0;
                                    this.label = 2;
                                    object0 = c.awaitPointerEvent$default(c0, null, this, 1, null);
                                }
                                while(object0 != object1);
                                return object1;
                            }
                        };
                        this.label = 1;
                        return ForEachGestureKt.awaitEachGesture(h0, androidEdgeEffectOverscrollEffect$effectModifier$1$10, this) == object1 ? object1 : L.INSTANCE;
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
        };
        w w0 = Q.pointerInput(w.Companion, L.INSTANCE, androidEdgeEffectOverscrollEffect$effectModifier$10);
        if(Build.VERSION.SDK_INT >= 0x1F) {
            l l0 = InspectableValueKt.isDebugInspectorInfoEnabled() ? new l() {
                {
                    AndroidEdgeEffectOverscrollEffect.this = androidEdgeEffectOverscrollEffect0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((N0)object0));
                    return L.INSTANCE;
                }

                public final void invoke(N0 n00) {
                    n00.setName("overscroll");
                    n00.setValue(AndroidEdgeEffectOverscrollEffect.this);
                }
            } : InspectableValueKt.getNoInspectorInfo();
            f0 = new F(this, h0, l0);
        }
        else {
            l l1 = InspectableValueKt.isDebugInspectorInfoEnabled() ? new l() {
                {
                    AndroidEdgeEffectOverscrollEffect.this = androidEdgeEffectOverscrollEffect0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((N0)object0));
                    return L.INSTANCE;
                }

                public final void invoke(N0 n00) {
                    n00.setName("overscroll");
                    n00.setValue(AndroidEdgeEffectOverscrollEffect.this);
                }
            } : InspectableValueKt.getNoInspectorInfo();
            f0 = new E(this, h0, j00, l1);
        }
        this.h = w0.then(f0);
    }

    public final void a() {
        boolean z1;
        H h0 = this.b;
        EdgeEffect edgeEffect0 = H.access$getTopEffect$p(h0);
        boolean z = false;
        if(edgeEffect0 == null) {
            z1 = false;
        }
        else {
            edgeEffect0.onRelease();
            z1 = edgeEffect0.isFinished();
        }
        EdgeEffect edgeEffect1 = H.access$getBottomEffect$p(h0);
        if(edgeEffect1 != null) {
            edgeEffect1.onRelease();
            z1 = edgeEffect1.isFinished() || z1;
        }
        EdgeEffect edgeEffect2 = H.access$getLeftEffect$p(h0);
        if(edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z1 = edgeEffect2.isFinished() || z1;
        }
        EdgeEffect edgeEffect3 = H.access$getRightEffect$p(h0);
        if(edgeEffect3 != null) {
            edgeEffect3.onRelease();
            if(edgeEffect3.isFinished() || z1) {
                z = true;
            }
            z1 = z;
        }
        if(z1) {
            this.invalidateOverscroll$foundation_release();
        }
    }

    public static final x access$getPointerId$p(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect0) {
        return androidEdgeEffectOverscrollEffect0.g;
    }

    public static final void access$setPointerId$p(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect0, x x0) {
        androidEdgeEffectOverscrollEffect0.g = x0;
    }

    public static final void access$setPointerPosition$p(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect0, i i0) {
        androidEdgeEffectOverscrollEffect0.a = i0;
    }

    @Override  // androidx.compose.foundation.l0
    public Object applyToFling-BMRW4eQ(long v, p p0, d d0) {
        AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect0;
        long v7;
        float f1;
        float f;
        androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect.applyToFling.1 androidEdgeEffectOverscrollEffect$applyToFling$10;
        if(d0 instanceof androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect.applyToFling.1) {
            androidEdgeEffectOverscrollEffect$applyToFling$10 = (androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect.applyToFling.1)d0;
            int v1 = androidEdgeEffectOverscrollEffect$applyToFling$10.label;
            if((v1 & 0x80000000) == 0) {
                androidEdgeEffectOverscrollEffect$applyToFling$10 = new ContinuationImpl(d0) {
                    long J$0;
                    Object L$0;
                    int label;
                    Object result;

                    {
                        AndroidEdgeEffectOverscrollEffect.this = androidEdgeEffectOverscrollEffect0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AndroidEdgeEffectOverscrollEffect.this.applyToFling-BMRW4eQ(0L, null, this);
                    }
                };
            }
            else {
                androidEdgeEffectOverscrollEffect$applyToFling$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            androidEdgeEffectOverscrollEffect$applyToFling$10 = new ContinuationImpl(d0) {
                long J$0;
                Object L$0;
                int label;
                Object result;

                {
                    AndroidEdgeEffectOverscrollEffect.this = androidEdgeEffectOverscrollEffect0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AndroidEdgeEffectOverscrollEffect.this.applyToFling-BMRW4eQ(0L, null, this);
                }
            };
        }
        Object object0 = androidEdgeEffectOverscrollEffect$applyToFling$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(androidEdgeEffectOverscrollEffect$applyToFling$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                if(r.isEmpty-impl(this.f)) {
                    J j0 = J.box-impl(v);
                    androidEdgeEffectOverscrollEffect$applyToFling$10.label = 1;
                    return p0.invoke(j0, androidEdgeEffectOverscrollEffect$applyToFling$10) == object1 ? object1 : L.INSTANCE;
                }
                H h0 = this.b;
                if(Float.compare(J.getX-impl(v), 0.0f) > 0 && h0.isLeftStretched()) {
                    EdgeEffect edgeEffect0 = h0.getOrCreateLeftEffect();
                    int v2 = W7.d.roundToInt(J.getX-impl(v));
                    G.INSTANCE.onAbsorbCompat(edgeEffect0, v2);
                    f = J.getX-impl(v);
                }
                else if(J.getX-impl(v) >= 0.0f || !h0.isRightStretched()) {
                    f = 0.0f;
                }
                else {
                    EdgeEffect edgeEffect1 = h0.getOrCreateRightEffect();
                    int v3 = W7.d.roundToInt(J.getX-impl(v));
                    G.INSTANCE.onAbsorbCompat(edgeEffect1, -v3);
                    f = J.getX-impl(v);
                }
                if(J.getY-impl(v) > 0.0f && h0.isTopStretched()) {
                    EdgeEffect edgeEffect2 = h0.getOrCreateTopEffect();
                    int v4 = W7.d.roundToInt(J.getY-impl(v));
                    G.INSTANCE.onAbsorbCompat(edgeEffect2, v4);
                    f1 = J.getY-impl(v);
                }
                else if(J.getY-impl(v) >= 0.0f || !h0.isBottomStretched()) {
                    f1 = 0.0f;
                }
                else {
                    EdgeEffect edgeEffect3 = h0.getOrCreateBottomEffect();
                    int v5 = W7.d.roundToInt(J.getY-impl(v));
                    G.INSTANCE.onAbsorbCompat(edgeEffect3, -v5);
                    f1 = J.getY-impl(v);
                }
                long v6 = K.Velocity(f, f1);
                if(!J.equals-impl0(v6, J.Companion.getZero-9UxMQ8M())) {
                    this.invalidateOverscroll$foundation_release();
                }
                v7 = J.minus-AH228Gc(v, v6);
                J j1 = J.box-impl(v7);
                androidEdgeEffectOverscrollEffect$applyToFling$10.L$0 = this;
                androidEdgeEffectOverscrollEffect$applyToFling$10.J$0 = v7;
                androidEdgeEffectOverscrollEffect$applyToFling$10.label = 2;
                object0 = p0.invoke(j1, androidEdgeEffectOverscrollEffect$applyToFling$10);
                if(object0 == object1) {
                    return object1;
                }
                androidEdgeEffectOverscrollEffect0 = this;
                break;
            }
            case 1: {
                kotlin.r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            case 2: {
                v7 = androidEdgeEffectOverscrollEffect$applyToFling$10.J$0;
                androidEdgeEffectOverscrollEffect0 = (AndroidEdgeEffectOverscrollEffect)androidEdgeEffectOverscrollEffect$applyToFling$10.L$0;
                kotlin.r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        long v8 = J.minus-AH228Gc(v7, ((J)object0).unbox-impl());
        androidEdgeEffectOverscrollEffect0.e = false;
        H h1 = androidEdgeEffectOverscrollEffect0.b;
        if(Float.compare(J.getX-impl(v8), 0.0f) > 0) {
            EdgeEffect edgeEffect4 = h1.getOrCreateLeftEffect();
            int v9 = W7.d.roundToInt(J.getX-impl(v8));
            G.INSTANCE.onAbsorbCompat(edgeEffect4, v9);
        }
        else if(J.getX-impl(v8) < 0.0f) {
            EdgeEffect edgeEffect5 = h1.getOrCreateRightEffect();
            int v10 = W7.d.roundToInt(J.getX-impl(v8));
            G.INSTANCE.onAbsorbCompat(edgeEffect5, -v10);
        }
        if(J.getY-impl(v8) > 0.0f) {
            EdgeEffect edgeEffect6 = h1.getOrCreateTopEffect();
            int v11 = W7.d.roundToInt(J.getY-impl(v8));
            G.INSTANCE.onAbsorbCompat(edgeEffect6, v11);
        }
        else if(J.getY-impl(v8) < 0.0f) {
            EdgeEffect edgeEffect7 = h1.getOrCreateBottomEffect();
            int v12 = W7.d.roundToInt(J.getY-impl(v8));
            G.INSTANCE.onAbsorbCompat(edgeEffect7, -v12);
        }
        if(!J.equals-impl0(v8, J.Companion.getZero-9UxMQ8M())) {
            androidEdgeEffectOverscrollEffect0.invalidateOverscroll$foundation_release();
        }
        androidEdgeEffectOverscrollEffect0.a();
        return L.INSTANCE;
    }

    @Override  // androidx.compose.foundation.l0
    public long applyToScroll-Rhakbz0(long v, int v1, l l0) {
        int v6;
        boolean z2;
        boolean z1;
        boolean z;
        float f1;
        float f;
        if(r.isEmpty-impl(this.f)) {
            return ((i)l0.invoke(i.box-impl(v))).unbox-impl();
        }
        H h0 = this.b;
        if(!this.e) {
            if(h0.isLeftStretched()) {
                this.c(i.Companion.getZero-F1C5BW0());
            }
            if(h0.isRightStretched()) {
                this.d(i.Companion.getZero-F1C5BW0());
            }
            if(h0.isTopStretched()) {
                this.e(i.Companion.getZero-F1C5BW0());
            }
            if(h0.isBottomStretched()) {
                this.b(i.Companion.getZero-F1C5BW0());
            }
            this.e = true;
        }
        if(i.getY-impl(v) == 0.0f) {
            f = 0.0f;
        }
        else if(h0.isTopStretched()) {
            f = this.e(v);
            if(!h0.isTopStretched()) {
                h0.getOrCreateTopEffect().onRelease();
            }
        }
        else if(h0.isBottomStretched()) {
            f = this.b(v);
            if(!h0.isBottomStretched()) {
                h0.getOrCreateBottomEffect().onRelease();
            }
        }
        else {
            f = 0.0f;
        }
        if(i.getX-impl(v) == 0.0f) {
            f1 = 0.0f;
        }
        else if(h0.isLeftStretched()) {
            f1 = this.c(v);
            if(!h0.isLeftStretched()) {
                h0.getOrCreateLeftEffect().onRelease();
            }
        }
        else if(h0.isRightStretched()) {
            f1 = this.d(v);
            if(!h0.isRightStretched()) {
                h0.getOrCreateRightEffect().onRelease();
            }
        }
        else {
            f1 = 0.0f;
        }
        long v2 = j.Offset(f1, f);
        if(!i.equals-impl0(v2, i.Companion.getZero-F1C5BW0())) {
            this.invalidateOverscroll$foundation_release();
        }
        long v3 = i.minus-MK-Hz9U(v, v2);
        long v4 = ((i)l0.invoke(i.box-impl(v3))).unbox-impl();
        long v5 = i.minus-MK-Hz9U(v3, v4);
        if(e.equals-impl0(v1, e.Companion.getUserInput-WNlRxjI())) {
            if(Float.compare(i.getX-impl(v5), 0.5f) > 0) {
                this.c(v5);
                z = true;
            }
            else if(i.getX-impl(v5) < -0.5f) {
                this.d(v5);
                z = true;
            }
            else {
                z = false;
            }
            if(i.getY-impl(v5) > 0.5f) {
                this.e(v5);
                z1 = true;
            }
            else if(i.getY-impl(v5) < -0.5f) {
                this.b(v5);
                z1 = true;
            }
            else {
                z1 = false;
            }
            z2 = !z && !z1 ? false : true;
        }
        else {
            z2 = false;
        }
        if(!h0.isLeftAnimating() || i.getX-impl(v) >= 0.0f) {
            v6 = 0;
        }
        else {
            EdgeEffect edgeEffect0 = h0.getOrCreateLeftEffect();
            G.INSTANCE.onReleaseWithOppositeDelta(edgeEffect0, i.getX-impl(v));
            v6 = !h0.isLeftAnimating();
        }
        if(h0.isRightAnimating() && i.getX-impl(v) > 0.0f) {
            EdgeEffect edgeEffect1 = h0.getOrCreateRightEffect();
            G.INSTANCE.onReleaseWithOppositeDelta(edgeEffect1, i.getX-impl(v));
            v6 = v6 != 0 || !h0.isRightAnimating() ? 1 : 0;
        }
        if(h0.isTopAnimating() && i.getY-impl(v) < 0.0f) {
            EdgeEffect edgeEffect2 = h0.getOrCreateTopEffect();
            G.INSTANCE.onReleaseWithOppositeDelta(edgeEffect2, i.getY-impl(v));
            v6 = v6 != 0 || !h0.isTopAnimating() ? 1 : 0;
        }
        if(h0.isBottomAnimating() && i.getY-impl(v) > 0.0f) {
            EdgeEffect edgeEffect3 = h0.getOrCreateBottomEffect();
            G.INSTANCE.onReleaseWithOppositeDelta(edgeEffect3, i.getY-impl(v));
            v6 = v6 != 0 || !h0.isBottomAnimating() ? 1 : 0;
        }
        if(v6 != 0 || z2) {
            this.invalidateOverscroll$foundation_release();
        }
        return i.plus-MK-Hz9U(v2, v4);
    }

    public final float b(long v) {
        float f = i.getX-impl(this.displacement-F1C5BW0$foundation_release());
        float f1 = r.getHeight-impl(this.f);
        EdgeEffect edgeEffect0 = this.b.getOrCreateBottomEffect();
        float f2 = G.INSTANCE.onPullDistanceCompat(edgeEffect0, -(i.getY-impl(v) / f1), 1.0f - f);
        float f3 = r.getHeight-impl(this.f) * -f2;
        return G.INSTANCE.getDistanceCompat(edgeEffect0) == 0.0f ? f3 : i.getY-impl(v);
    }

    public final float c(long v) {
        float f = i.getY-impl(this.displacement-F1C5BW0$foundation_release());
        float f1 = r.getWidth-impl(this.f);
        EdgeEffect edgeEffect0 = this.b.getOrCreateLeftEffect();
        float f2 = G.INSTANCE.onPullDistanceCompat(edgeEffect0, i.getX-impl(v) / f1, 1.0f - f);
        float f3 = r.getWidth-impl(this.f) * f2;
        return G.INSTANCE.getDistanceCompat(edgeEffect0) == 0.0f ? f3 : i.getX-impl(v);
    }

    public final float d(long v) {
        float f = i.getY-impl(this.displacement-F1C5BW0$foundation_release());
        float f1 = r.getWidth-impl(this.f);
        EdgeEffect edgeEffect0 = this.b.getOrCreateRightEffect();
        float f2 = G.INSTANCE.onPullDistanceCompat(edgeEffect0, -(i.getX-impl(v) / f1), f);
        float f3 = r.getWidth-impl(this.f) * -f2;
        return G.INSTANCE.getDistanceCompat(edgeEffect0) == 0.0f ? f3 : i.getX-impl(v);
    }

    public final long displacement-F1C5BW0$foundation_release() {
        long v;
        i i0 = this.a;
        if(i0 != null) {
            v = i0.unbox-impl();
            return j.Offset(i.getX-impl(v) / r.getWidth-impl(this.f), i.getY-impl(v) / r.getHeight-impl(this.f));
        }
        v = s.getCenter-uvyYCjk(this.f);
        return j.Offset(i.getX-impl(v) / r.getWidth-impl(this.f), i.getY-impl(v) / r.getHeight-impl(this.f));
    }

    public final float e(long v) {
        float f = i.getX-impl(this.displacement-F1C5BW0$foundation_release());
        float f1 = r.getHeight-impl(this.f);
        EdgeEffect edgeEffect0 = this.b.getOrCreateTopEffect();
        float f2 = G.INSTANCE.onPullDistanceCompat(edgeEffect0, i.getY-impl(v) / f1, f);
        float f3 = r.getHeight-impl(this.f) * f2;
        return G.INSTANCE.getDistanceCompat(edgeEffect0) == 0.0f ? f3 : i.getY-impl(v);
    }

    @Override  // androidx.compose.foundation.l0
    public w getEffectModifier() {
        return this.h;
    }

    public final boolean getInvalidationEnabled$foundation_release() {
        return this.d;
    }

    public static void getInvalidationEnabled$foundation_release$annotations() {
    }

    public final D0 getRedrawSignal$foundation_release() {
        return this.c;
    }

    public final void invalidateOverscroll$foundation_release() {
        if(this.d) {
            this.c.setValue(L.INSTANCE);
        }
    }

    @Override  // androidx.compose.foundation.l0
    public boolean isInProgress() {
        H h0 = this.b;
        EdgeEffect edgeEffect0 = H.access$getTopEffect$p(h0);
        if(edgeEffect0 != null && G.INSTANCE.getDistanceCompat(edgeEffect0) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect1 = H.access$getBottomEffect$p(h0);
        if(edgeEffect1 != null && G.INSTANCE.getDistanceCompat(edgeEffect1) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect2 = H.access$getLeftEffect$p(h0);
        if(edgeEffect2 != null && G.INSTANCE.getDistanceCompat(edgeEffect2) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect3 = H.access$getRightEffect$p(h0);
        return edgeEffect3 != null && G.INSTANCE.getDistanceCompat(edgeEffect3) != 0.0f;
    }

    public final void setInvalidationEnabled$foundation_release(boolean z) {
        this.d = z;
    }

    public final void updateSize-uvyYCjk$foundation_release(long v) {
        boolean z = r.equals-impl0(this.f, r.Companion.getZero-NH-jbRc());
        boolean z1 = r.equals-impl0(v, this.f);
        this.f = v;
        if(!z1) {
            long v1 = B.IntSize(W7.d.roundToInt(r.getWidth-impl(v)), W7.d.roundToInt(r.getHeight-impl(v)));
            this.b.setSize-ozmzZPI(v1);
        }
        if(!z && !z1) {
            this.invalidateOverscroll$foundation_release();
            this.a();
        }
    }
}

