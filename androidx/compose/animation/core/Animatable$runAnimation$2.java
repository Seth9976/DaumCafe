package androidx.compose.animation.core;

import O7.d;
import U7.l;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.r;

@d(c = "androidx.compose.animation.core.Animatable$runAnimation$2", f = "Animatable.kt", i = {0, 0}, l = {312}, m = "invokeSuspend", n = {"endState", "clampingNeeded"}, s = {"L$0", "L$1"})
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\u008A@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Landroidx/compose/animation/core/m;", "V", "Landroidx/compose/animation/core/c;", "<anonymous>", "()Landroidx/compose/animation/core/c;"}, k = 3, mv = {1, 8, 0})
final class Animatable.runAnimation.2 extends SuspendLambda implements l {
    final b $animation;
    final l $block;
    final Object $initialVelocity;
    final long $startTime;
    Object L$0;
    Object L$1;
    int label;

    public Animatable.runAnimation.2(Animatable animatable0, Object object0, b b0, long v, l l0, kotlin.coroutines.d d0) {
        Animatable.this = animatable0;
        this.$initialVelocity = object0;
        this.$animation = b0;
        this.$startTime = v;
        this.$block = l0;
        super(1, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
        return new Animatable.runAnimation.2(Animatable.this, this.$initialVelocity, this.$animation, this.$startTime, this.$block, d0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((kotlin.coroutines.d)object0));
    }

    public final Object invoke(kotlin.coroutines.d d0) {
        return ((Animatable.runAnimation.2)this.create(d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Ref.BooleanRef ref$BooleanRef1;
        g g1;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    Animatable.this.getInternalState$animation_core_release().setVelocityVector$animation_core_release(((m)((G0)Animatable.this.getTypeConverter()).getConvertToVector().invoke(this.$initialVelocity)));
                    Object object2 = this.$animation.getTargetValue();
                    Animatable.access$setTargetValue(Animatable.this, object2);
                    Animatable.access$setRunning(Animatable.this, true);
                    g g0 = h.copy$default(Animatable.this.getInternalState$animation_core_release(), null, null, 0L, 0x8000000000000000L, false, 23, null);
                    Ref.BooleanRef ref$BooleanRef0 = new Ref.BooleanRef();
                    androidx.compose.animation.core.Animatable.runAnimation.2.1 animatable$runAnimation$2$10 = new l(g0, this.$block, ref$BooleanRef0) {
                        final l $block;
                        final Ref.BooleanRef $clampingNeeded;
                        final g $endState;

                        {
                            Animatable.this = animatable0;
                            this.$endState = g0;
                            this.$block = l0;
                            this.$clampingNeeded = ref$BooleanRef0;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((androidx.compose.animation.core.d)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.core.d d0) {
                            SuspendAnimationKt.updateState(d0, Animatable.this.getInternalState$animation_core_release());
                            Object object0 = d0.getValue();
                            Object object1 = Animatable.access$clampToBounds(Animatable.this, object0);
                            if(!A.areEqual(object1, d0.getValue())) {
                                Animatable.this.getInternalState$animation_core_release().setValue$animation_core_release(object1);
                                this.$endState.setValue$animation_core_release(object1);
                                l l0 = this.$block;
                                if(l0 != null) {
                                    l0.invoke(Animatable.this);
                                }
                                d0.cancelAnimation();
                                this.$clampingNeeded.element = true;
                                return;
                            }
                            l l1 = this.$block;
                            if(l1 != null) {
                                l1.invoke(Animatable.this);
                            }
                        }
                    };
                    this.L$0 = g0;
                    this.L$1 = ref$BooleanRef0;
                    this.label = 1;
                    if(SuspendAnimationKt.animate(g0, this.$animation, this.$startTime, animatable$runAnimation$2$10, this) == object1) {
                        return object1;
                    }
                    g1 = g0;
                    ref$BooleanRef1 = ref$BooleanRef0;
                    goto label_22;
                }
                catch(CancellationException cancellationException0) {
                    break;
                }
            }
            case 1: {
                ref$BooleanRef1 = (Ref.BooleanRef)this.L$1;
                g1 = (g)this.L$0;
                try {
                    r.throwOnFailure(object0);
                label_22:
                    AnimationEndReason animationEndReason0 = ref$BooleanRef1.element ? AnimationEndReason.BoundReached : AnimationEndReason.Finished;
                    Animatable.access$endAnimation(Animatable.this);
                    return new c(g1, animationEndReason0);
                }
                catch(CancellationException cancellationException0) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Animatable.access$endAnimation(Animatable.this);
        throw cancellationException0;
    }
}

