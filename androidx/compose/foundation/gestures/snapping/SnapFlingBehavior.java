package androidx.compose.foundation.gestures.snapping;

import U7.l;
import androidx.compose.animation.core.B;
import androidx.compose.animation.core.e;
import androidx.compose.animation.core.h;
import androidx.compose.animation.core.z;
import androidx.compose.foundation.gestures.J;
import androidx.compose.foundation.gestures.Q;
import androidx.compose.foundation.gestures.V;
import androidx.compose.ui.A;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.j;

public final class SnapFlingBehavior implements V {
    public static final int $stable;
    public final m a;
    public final z b;
    public final e c;
    public A d;

    public SnapFlingBehavior(m m0, z z0, e e0) {
        super();
        this.a = m0;
        this.b = z0;
        this.c = e0;
        this.d = Q.getDefaultScrollMotionDurationScale();
    }

    public final Object a(J j0, float f, l l0, d d0) {
        SnapFlingBehavior.fling.1 snapFlingBehavior$fling$10;
        if(d0 instanceof SnapFlingBehavior.fling.1) {
            snapFlingBehavior$fling$10 = (SnapFlingBehavior.fling.1)d0;
            int v = snapFlingBehavior$fling$10.label;
            if((v & 0x80000000) == 0) {
                snapFlingBehavior$fling$10 = new SnapFlingBehavior.fling.1(this, d0);
            }
            else {
                snapFlingBehavior$fling$10.label = v ^ 0x80000000;
            }
        }
        else {
            snapFlingBehavior$fling$10 = new SnapFlingBehavior.fling.1(this, d0);
        }
        Object object0 = snapFlingBehavior$fling$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(snapFlingBehavior$fling$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                A a0 = this.d;
                SnapFlingBehavior.fling.result.1 snapFlingBehavior$fling$result$10 = new SnapFlingBehavior.fling.result.1(this, f, l0, j0, null);
                snapFlingBehavior$fling$10.L$0 = l0;
                snapFlingBehavior$fling$10.label = 1;
                object0 = j.withContext(a0, snapFlingBehavior$fling$result$10, snapFlingBehavior$fling$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                l0 = (l)snapFlingBehavior$fling$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        l0.invoke(O7.a.boxFloat(0.0f));
        return (androidx.compose.foundation.gestures.snapping.a)object0;
    }

    public static final Object access$fling(SnapFlingBehavior snapFlingBehavior0, J j0, float f, l l0, d d0) {
        return snapFlingBehavior0.a(j0, f, l0, d0);
    }

    public static final z access$getDecayAnimationSpec$p(SnapFlingBehavior snapFlingBehavior0) {
        return snapFlingBehavior0.b;
    }

    public static final e access$getSnapAnimationSpec$p(SnapFlingBehavior snapFlingBehavior0) {
        return snapFlingBehavior0.c;
    }

    public static final m access$getSnapLayoutInfoProvider$p(SnapFlingBehavior snapFlingBehavior0) {
        return snapFlingBehavior0.a;
    }

    public static final Object access$runApproach(SnapFlingBehavior snapFlingBehavior0, J j0, float f, float f1, l l0, d d0) {
        return snapFlingBehavior0.b(j0, f, f1, l0, d0);
    }

    public static final Object access$tryApproach(SnapFlingBehavior snapFlingBehavior0, J j0, float f, float f1, l l0, d d0) {
        SnapFlingBehavior.tryApproach.1 snapFlingBehavior$tryApproach$10;
        snapFlingBehavior0.getClass();
        if(d0 instanceof SnapFlingBehavior.tryApproach.1) {
            snapFlingBehavior$tryApproach$10 = (SnapFlingBehavior.tryApproach.1)d0;
            int v = snapFlingBehavior$tryApproach$10.label;
            if((v & 0x80000000) == 0) {
                snapFlingBehavior$tryApproach$10 = new SnapFlingBehavior.tryApproach.1(snapFlingBehavior0, d0);
            }
            else {
                snapFlingBehavior$tryApproach$10.label = v ^ 0x80000000;
            }
        }
        else {
            snapFlingBehavior$tryApproach$10 = new SnapFlingBehavior.tryApproach.1(snapFlingBehavior0, d0);
        }
        Object object0 = snapFlingBehavior$tryApproach$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(snapFlingBehavior$tryApproach$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(Math.abs(f) == 0.0f || Math.abs(f1) == 0.0f) {
                    return h.AnimationState$default(f, f1, 0L, 0L, false, 28, null);
                }
                snapFlingBehavior$tryApproach$10.label = 1;
                object0 = snapFlingBehavior0.b(j0, f, f1, l0, snapFlingBehavior$tryApproach$10);
                return object0 != object1 ? ((androidx.compose.foundation.gestures.snapping.a)object0).getCurrentAnimationState() : object1;
            }
            case 1: {
                r.throwOnFailure(object0);
                return ((androidx.compose.foundation.gestures.snapping.a)object0).getCurrentAnimationState();
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public final Object b(J j0, float f, float f1, l l0, d d0) {
        return Math.abs(B.calculateTargetValue(this.b, 0.0f, f1)) >= Math.abs(f) ? androidx.compose.foundation.gestures.snapping.l.access$approach(j0, f, f1, new c(this.b), l0, d0) : androidx.compose.foundation.gestures.snapping.l.access$approach(j0, f, f1, new androidx.compose.foundation.gestures.snapping.r(this.c), l0, d0);
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof SnapFlingBehavior && kotlin.jvm.internal.A.areEqual(((SnapFlingBehavior)object0).c, this.c) && kotlin.jvm.internal.A.areEqual(((SnapFlingBehavior)object0).b, this.b) && kotlin.jvm.internal.A.areEqual(((SnapFlingBehavior)object0).a, this.a);
    }

    public final A getMotionScaleDuration$foundation_release() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() + this.c.hashCode() * 0x1F) * 0x1F;
    }

    @Override  // androidx.compose.foundation.gestures.V
    public Object performFling(J j0, float f, l l0, d d0) {
        androidx.compose.foundation.gestures.snapping.SnapFlingBehavior.performFling.1 snapFlingBehavior$performFling$10;
        if(d0 instanceof androidx.compose.foundation.gestures.snapping.SnapFlingBehavior.performFling.1) {
            snapFlingBehavior$performFling$10 = (androidx.compose.foundation.gestures.snapping.SnapFlingBehavior.performFling.1)d0;
            int v = snapFlingBehavior$performFling$10.label;
            if((v & 0x80000000) == 0) {
                snapFlingBehavior$performFling$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        SnapFlingBehavior.this = snapFlingBehavior0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SnapFlingBehavior.this.performFling(null, 0.0f, null, this);
                    }
                };
            }
            else {
                snapFlingBehavior$performFling$10.label = v ^ 0x80000000;
            }
        }
        else {
            snapFlingBehavior$performFling$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    SnapFlingBehavior.this = snapFlingBehavior0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SnapFlingBehavior.this.performFling(null, 0.0f, null, this);
                }
            };
        }
        Object object0 = snapFlingBehavior$performFling$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(snapFlingBehavior$performFling$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                snapFlingBehavior$performFling$10.label = 1;
                object0 = this.a(j0, f, l0, snapFlingBehavior$performFling$10);
                return object0 == object1 ? object1 : O7.a.boxFloat((((Number)((androidx.compose.foundation.gestures.snapping.a)object0).component1()).floatValue() == 0.0f ? 0.0f : ((Number)((androidx.compose.foundation.gestures.snapping.a)object0).component2().getVelocity()).floatValue()));
            }
            case 1: {
                r.throwOnFailure(object0);
                return O7.a.boxFloat((((Number)((androidx.compose.foundation.gestures.snapping.a)object0).component1()).floatValue() == 0.0f ? 0.0f : ((Number)((androidx.compose.foundation.gestures.snapping.a)object0).component2().getVelocity()).floatValue()));
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    @Override  // androidx.compose.foundation.gestures.V
    public Object performFling(J j0, float f, d d0) {
        return V.super.performFling(j0, f, d0);
    }

    public final void setMotionScaleDuration$foundation_release(A a0) {
        this.d = a0;
    }
}

