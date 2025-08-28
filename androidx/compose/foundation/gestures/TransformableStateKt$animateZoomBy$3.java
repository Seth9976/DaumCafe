package androidx.compose.foundation.gestures;

import O7.d;
import U7.l;
import U7.p;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.animation.core.e;
import androidx.compose.animation.core.g;
import androidx.compose.animation.core.h;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref.FloatRef;
import kotlin.r;

@d(c = "androidx.compose.foundation.gestures.TransformableStateKt$animateZoomBy$3", f = "TransformableState.kt", i = {}, l = {0x8A}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/c0;", "Lkotlin/L;", "<anonymous>", "(Landroidx/compose/foundation/gestures/c0;)V"}, k = 3, mv = {1, 8, 0})
final class TransformableStateKt.animateZoomBy.3 extends SuspendLambda implements p {
    final e $animationSpec;
    final Ref.FloatRef $previous;
    final float $zoomFactor;
    private Object L$0;
    int label;

    public TransformableStateKt.animateZoomBy.3(Ref.FloatRef ref$FloatRef0, float f, e e0, kotlin.coroutines.d d0) {
        this.$previous = ref$FloatRef0;
        this.$zoomFactor = f;
        this.$animationSpec = e0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new TransformableStateKt.animateZoomBy.3(this.$previous, this.$zoomFactor, this.$animationSpec, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(c0 c00, kotlin.coroutines.d d0) {
        return ((TransformableStateKt.animateZoomBy.3)this.create(c00, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((c0)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                c0 c00 = (c0)this.L$0;
                g g0 = h.AnimationState$default(this.$previous.element, 0.0f, 0L, 0L, false, 30, null);
                androidx.compose.foundation.gestures.TransformableStateKt.animateZoomBy.3.1 transformableStateKt$animateZoomBy$3$10 = new l(c00) {
                    final c0 $$this$transform;
                    final Ref.FloatRef $previous;

                    {
                        this.$previous = ref$FloatRef0;
                        this.$$this$transform = c00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.animation.core.d)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.core.d d0) {
                        float f = this.$previous.element == 0.0f ? 1.0f : ((Number)d0.getValue()).floatValue() / this.$previous.element;
                        c0.transformBy-d-4ec7I$default(this.$$this$transform, f, 0L, 0.0f, 6, null);
                        this.$previous.element = ((Number)d0.getValue()).floatValue();
                    }
                };
                this.label = 1;
                return SuspendAnimationKt.animateTo$default(g0, O7.a.boxFloat(this.$zoomFactor), this.$animationSpec, false, transformableStateKt$animateZoomBy$3$10, this, 4, null) == object1 ? object1 : L.INSTANCE;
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
}

