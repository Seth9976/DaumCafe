package androidx.compose.foundation.gestures.snapping;

import U7.l;
import androidx.compose.animation.core.d;
import androidx.compose.foundation.gestures.J;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.FloatRef;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u000E\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/d;", "", "Landroidx/compose/animation/core/i;", "Lkotlin/L;", "invoke", "(Landroidx/compose/animation/core/d;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SnapFlingBehaviorKt.animateDecay.2 extends Lambda implements l {
    final l $onAnimationStep;
    final Ref.FloatRef $previousValue;
    final float $targetOffset;
    final J $this_animateDecay;

    public SnapFlingBehaviorKt.animateDecay.2(float f, Ref.FloatRef ref$FloatRef0, J j0, l l0) {
        this.$targetOffset = f;
        this.$previousValue = ref$FloatRef0;
        this.$this_animateDecay = j0;
        this.$onAnimationStep = l0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((d)object0));
        return L.INSTANCE;
    }

    public final void invoke(d d0) {
        if(Math.abs(((Number)d0.getValue()).floatValue()) >= Math.abs(this.$targetOffset)) {
            float f = androidx.compose.foundation.gestures.snapping.l.access$coerceToTarget(((Number)d0.getValue()).floatValue(), this.$targetOffset);
            androidx.compose.foundation.gestures.snapping.l.access$animateDecay$consumeDelta(d0, this.$this_animateDecay, this.$onAnimationStep, f - this.$previousValue.element);
            d0.cancelAnimation();
            this.$previousValue.element = f;
            return;
        }
        float f1 = ((Number)d0.getValue()).floatValue();
        androidx.compose.foundation.gestures.snapping.l.access$animateDecay$consumeDelta(d0, this.$this_animateDecay, this.$onAnimationStep, f1 - this.$previousValue.element);
        this.$previousValue.element = ((Number)d0.getValue()).floatValue();
    }
}

