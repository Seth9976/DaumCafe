package androidx.compose.foundation.gestures.snapping;

import Z7.B;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.animation.core.e;
import androidx.compose.animation.core.f;
import androidx.compose.animation.core.g;
import androidx.compose.animation.core.h;
import androidx.compose.animation.core.z;
import androidx.compose.animation.m0;
import androidx.compose.foundation.gestures.J;
import androidx.compose.foundation.gestures.V;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.CompositionLocalsKt;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Ref.FloatRef;
import kotlin.r;

public abstract class l {
    public static final float NoDistance;
    public static final float NoVelocity;
    public static final float a;

    static {
        l.a = 400.0f;
    }

    public static final Object access$animateDecay(J j0, float f, g g0, z z0, U7.l l0, d d0) {
        SnapFlingBehaviorKt.animateDecay.1 snapFlingBehaviorKt$animateDecay$10;
        if(d0 instanceof SnapFlingBehaviorKt.animateDecay.1) {
            snapFlingBehaviorKt$animateDecay$10 = (SnapFlingBehaviorKt.animateDecay.1)d0;
            int v = snapFlingBehaviorKt$animateDecay$10.label;
            if((v & 0x80000000) == 0) {
                snapFlingBehaviorKt$animateDecay$10 = new SnapFlingBehaviorKt.animateDecay.1(d0);
            }
            else {
                snapFlingBehaviorKt$animateDecay$10.label = v ^ 0x80000000;
            }
        }
        else {
            snapFlingBehaviorKt$animateDecay$10 = new SnapFlingBehaviorKt.animateDecay.1(d0);
        }
        Object object0 = snapFlingBehaviorKt$animateDecay$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(snapFlingBehaviorKt$animateDecay$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.FloatRef ref$FloatRef0 = new Ref.FloatRef();
                int v1 = ((Number)g0.getVelocity()).floatValue() == 0.0f ? 1 : 0;
                SnapFlingBehaviorKt.animateDecay.2 snapFlingBehaviorKt$animateDecay$20 = new SnapFlingBehaviorKt.animateDecay.2(f, ref$FloatRef0, j0, l0);
                snapFlingBehaviorKt$animateDecay$10.L$0 = g0;
                snapFlingBehaviorKt$animateDecay$10.L$1 = ref$FloatRef0;
                snapFlingBehaviorKt$animateDecay$10.F$0 = f;
                snapFlingBehaviorKt$animateDecay$10.label = 1;
                return SuspendAnimationKt.animateDecay(g0, z0, ((boolean)(v1 ^ 1)), snapFlingBehaviorKt$animateDecay$20, snapFlingBehaviorKt$animateDecay$10) != object1 ? new androidx.compose.foundation.gestures.snapping.a(O7.a.boxFloat(f - ref$FloatRef0.element), g0) : object1;
            }
            case 1: {
                f = snapFlingBehaviorKt$animateDecay$10.F$0;
                Ref.FloatRef ref$FloatRef1 = (Ref.FloatRef)snapFlingBehaviorKt$animateDecay$10.L$1;
                g0 = (g)snapFlingBehaviorKt$animateDecay$10.L$0;
                r.throwOnFailure(object0);
                return new androidx.compose.foundation.gestures.snapping.a(O7.a.boxFloat(f - ref$FloatRef1.element), g0);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final void access$animateDecay$consumeDelta(androidx.compose.animation.core.d d0, J j0, U7.l l0, float f) {
        float f1 = j0.scrollBy(f);
        l0.invoke(f1);
        if(Math.abs(f - f1) > 0.5f) {
            d0.cancelAnimation();
        }
    }

    public static final Object access$animateWithTarget(J j0, float f, float f1, g g0, e e0, U7.l l0, d d0) {
        g g1;
        float f4;
        Ref.FloatRef ref$FloatRef1;
        float f3;
        SnapFlingBehaviorKt.animateWithTarget.1 snapFlingBehaviorKt$animateWithTarget$10;
        if(d0 instanceof SnapFlingBehaviorKt.animateWithTarget.1) {
            snapFlingBehaviorKt$animateWithTarget$10 = (SnapFlingBehaviorKt.animateWithTarget.1)d0;
            int v = snapFlingBehaviorKt$animateWithTarget$10.label;
            if((v & 0x80000000) == 0) {
                snapFlingBehaviorKt$animateWithTarget$10 = new SnapFlingBehaviorKt.animateWithTarget.1(d0);
            }
            else {
                snapFlingBehaviorKt$animateWithTarget$10.label = v ^ 0x80000000;
            }
        }
        else {
            snapFlingBehaviorKt$animateWithTarget$10 = new SnapFlingBehaviorKt.animateWithTarget.1(d0);
        }
        Object object0 = snapFlingBehaviorKt$animateWithTarget$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(snapFlingBehaviorKt$animateWithTarget$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.FloatRef ref$FloatRef0 = new Ref.FloatRef();
                float f2 = ((Number)g0.getVelocity()).floatValue();
                int v1 = ((Number)g0.getVelocity()).floatValue() == 0.0f ? 1 : 0;
                SnapFlingBehaviorKt.animateWithTarget.2 snapFlingBehaviorKt$animateWithTarget$20 = new SnapFlingBehaviorKt.animateWithTarget.2(f1, ref$FloatRef0, j0, l0);
                snapFlingBehaviorKt$animateWithTarget$10.L$0 = g0;
                snapFlingBehaviorKt$animateWithTarget$10.L$1 = ref$FloatRef0;
                f3 = f;
                snapFlingBehaviorKt$animateWithTarget$10.F$0 = f3;
                snapFlingBehaviorKt$animateWithTarget$10.F$1 = f2;
                snapFlingBehaviorKt$animateWithTarget$10.label = 1;
                if(SuspendAnimationKt.animateTo(g0, O7.a.boxFloat(f), e0, ((boolean)(v1 ^ 1)), snapFlingBehaviorKt$animateWithTarget$20, snapFlingBehaviorKt$animateWithTarget$10) != object1) {
                    ref$FloatRef1 = ref$FloatRef0;
                    f4 = f2;
                    g1 = g0;
                    break;
                }
                return object1;
            }
            case 1: {
                f4 = snapFlingBehaviorKt$animateWithTarget$10.F$1;
                float f5 = snapFlingBehaviorKt$animateWithTarget$10.F$0;
                ref$FloatRef1 = (Ref.FloatRef)snapFlingBehaviorKt$animateWithTarget$10.L$1;
                g g2 = (g)snapFlingBehaviorKt$animateWithTarget$10.L$0;
                r.throwOnFailure(object0);
                f3 = f5;
                g1 = g2;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        float f6 = ((Number)g1.getVelocity()).floatValue();
        if(f4 != 0.0f) {
            return f4 > 0.0f ? new androidx.compose.foundation.gestures.snapping.a(O7.a.boxFloat(f3 - ref$FloatRef1.element), h.copy$default(g1, 0.0f, B.coerceAtMost(f6, f4), 0L, 0L, false, 29, null)) : new androidx.compose.foundation.gestures.snapping.a(O7.a.boxFloat(f3 - ref$FloatRef1.element), h.copy$default(g1, 0.0f, B.coerceAtLeast(f6, f4), 0L, 0L, false, 29, null));
        }
        return new androidx.compose.foundation.gestures.snapping.a(O7.a.boxFloat(f3 - ref$FloatRef1.element), h.copy$default(g1, 0.0f, 0.0f, 0L, 0L, false, 29, null));
    }

    public static final Object access$approach(J j0, float f, float f1, b b0, U7.l l0, d d0) {
        return b0.approachAnimation(j0, O7.a.boxFloat(f), O7.a.boxFloat(f1), l0, d0);
    }

    public static final float access$coerceToTarget(float f, float f1) {
        if(f1 != 0.0f) {
            return f1 > 0.0f ? B.coerceAtMost(f, f1) : B.coerceAtLeast(f, f1);
        }
        return 0.0f;
    }

    public static final float calculateFinalOffset-Fhqu1e0(int v, float f, float f1) {
        androidx.compose.foundation.gestures.snapping.d d0 = androidx.compose.foundation.gestures.snapping.e.Companion;
        if(!androidx.compose.foundation.gestures.snapping.e.equals-impl0(v, d0.getClosestItem-bbeMdSM())) {
            if(androidx.compose.foundation.gestures.snapping.e.equals-impl0(v, d0.getNextItem-bbeMdSM())) {
                return f1 == Infinityf || f1 == -Infinityf ? 0.0f : f1;
            }
            if(!androidx.compose.foundation.gestures.snapping.e.equals-impl0(v, d0.getPreviousItem-bbeMdSM())) {
                f = 0.0f;
            }
        }
        else if(Math.abs(f1) <= Math.abs(f)) {
            return f1 == Infinityf || f1 == -Infinityf ? 0.0f : f1;
        }
        return f == Infinityf || f == -Infinityf ? 0.0f : f;
    }

    public static final float getMinFlingVelocityDp() {
        return l.a;
    }

    public static final V rememberSnapFlingBehavior(m m0, o o0, int v) {
        g0.e e0 = (g0.e)((s)o0).consume(CompositionLocalsKt.getLocalDensity());
        boolean z = false;
        z z1 = m0.rememberSplineBasedDecay(((s)o0), 0);
        if((v & 14 ^ 6) > 4 && ((s)o0).changed(m0) || (v & 6) == 4) {
            z = true;
        }
        boolean z2 = ((s)o0).changed(z1);
        boolean z3 = ((s)o0).changed(e0);
        Object object0 = ((s)o0).rememberedValue();
        if((z2 | z | z3) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = l.snapFlingBehavior(m0, z1, f.spring$default(0.0f, 400.0f, null, 5, null));
            ((s)o0).updateRememberedValue(object0);
        }
        return (V)object0;
    }

    public static final V snapFlingBehavior(m m0, z z0, e e0) {
        return new SnapFlingBehavior(m0, z0, e0);
    }
}

