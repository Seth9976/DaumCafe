package androidx.compose.foundation.gestures.snapping;

import O7.d;
import U7.l;
import U7.p;
import androidx.compose.animation.core.B;
import androidx.compose.animation.core.g;
import androidx.compose.animation.core.h;
import androidx.compose.foundation.gestures.J;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref.FloatRef;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1", f = "SnapFlingBehavior.kt", i = {0}, l = {0x8E, 0xA1}, m = "invokeSuspend", n = {"remainingScrollOffset"}, s = {"L$0"})
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/V;", "Landroidx/compose/foundation/gestures/snapping/a;", "", "Landroidx/compose/animation/core/i;", "<anonymous>", "(Lkotlinx/coroutines/V;)Landroidx/compose/foundation/gestures/snapping/a;"}, k = 3, mv = {1, 8, 0})
final class SnapFlingBehavior.fling.result.1 extends SuspendLambda implements p {
    final float $initialVelocity;
    final l $onRemainingScrollOffsetUpdate;
    final J $this_fling;
    Object L$0;
    int label;

    public SnapFlingBehavior.fling.result.1(SnapFlingBehavior snapFlingBehavior0, float f, l l0, J j0, kotlin.coroutines.d d0) {
        SnapFlingBehavior.this = snapFlingBehavior0;
        this.$initialVelocity = f;
        this.$onRemainingScrollOffsetUpdate = l0;
        this.$this_fling = j0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new SnapFlingBehavior.fling.result.1(SnapFlingBehavior.this, this.$initialVelocity, this.$onRemainingScrollOffsetUpdate, this.$this_fling, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((SnapFlingBehavior.fling.result.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Ref.FloatRef ref$FloatRef0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                float f = B.calculateTargetValue(SnapFlingBehavior.access$getDecayAnimationSpec$p(SnapFlingBehavior.this), 0.0f, this.$initialVelocity);
                float f1 = SnapFlingBehavior.access$getSnapLayoutInfoProvider$p(SnapFlingBehavior.this).calculateApproachOffset(this.$initialVelocity, f);
                if(Float.isNaN(f1)) {
                    throw new IllegalStateException("calculateApproachOffset returned NaN. Please use a valid value.");
                }
                ref$FloatRef0 = new Ref.FloatRef();
                float f2 = Math.signum(this.$initialVelocity) * Math.abs(f1);
                ref$FloatRef0.element = f2;
                this.$onRemainingScrollOffsetUpdate.invoke(O7.a.boxFloat(f2));
                float f3 = ref$FloatRef0.element;
                androidx.compose.foundation.gestures.snapping.SnapFlingBehavior.fling.result.1.animationState.1 snapFlingBehavior$fling$result$1$animationState$10 = new l(this.$onRemainingScrollOffsetUpdate) {
                    final l $onRemainingScrollOffsetUpdate;
                    final Ref.FloatRef $remainingScrollOffset;

                    {
                        this.$remainingScrollOffset = ref$FloatRef0;
                        this.$onRemainingScrollOffsetUpdate = l0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Number)object0).floatValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(float f) {
                        float f1 = this.$remainingScrollOffset.element - f;
                        this.$remainingScrollOffset.element = f1;
                        this.$onRemainingScrollOffsetUpdate.invoke(f1);
                    }
                };
                this.L$0 = ref$FloatRef0;
                this.label = 1;
                object0 = SnapFlingBehavior.access$tryApproach(SnapFlingBehavior.this, this.$this_fling, f3, this.$initialVelocity, snapFlingBehavior$fling$result$1$animationState$10, this);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                ref$FloatRef0 = (Ref.FloatRef)this.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                r.throwOnFailure(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        float f4 = SnapFlingBehavior.access$getSnapLayoutInfoProvider$p(SnapFlingBehavior.this).calculateSnapOffset(((Number)((g)object0).getVelocity()).floatValue());
        if(Float.isNaN(f4)) {
            throw new IllegalStateException("calculateSnapOffset returned NaN. Please use a valid value.");
        }
        ref$FloatRef0.element = f4;
        g g0 = h.copy$default(((g)object0), 0.0f, 0.0f, 0L, 0L, false, 30, null);
        androidx.compose.foundation.gestures.snapping.SnapFlingBehavior.fling.result.1.4 snapFlingBehavior$fling$result$1$40 = new l(this.$onRemainingScrollOffsetUpdate) {
            final l $onRemainingScrollOffsetUpdate;
            final Ref.FloatRef $remainingScrollOffset;

            {
                this.$remainingScrollOffset = ref$FloatRef0;
                this.$onRemainingScrollOffsetUpdate = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(float f) {
                float f1 = this.$remainingScrollOffset.element - f;
                this.$remainingScrollOffset.element = f1;
                this.$onRemainingScrollOffsetUpdate.invoke(f1);
            }
        };
        this.L$0 = null;
        this.label = 2;
        object0 = androidx.compose.foundation.gestures.snapping.l.access$animateWithTarget(this.$this_fling, f4, f4, g0, SnapFlingBehavior.access$getSnapAnimationSpec$p(SnapFlingBehavior.this), snapFlingBehavior$fling$result$1$40, this);
        return object0 == object1 ? object1 : object0;
    }
}

