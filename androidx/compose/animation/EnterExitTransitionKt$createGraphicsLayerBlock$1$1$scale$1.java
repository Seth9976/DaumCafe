package androidx.compose.animation;

import U7.l;
import androidx.compose.animation.core.H;
import androidx.compose.animation.core.u0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/u0;", "Landroidx/compose/animation/EnterExitState;", "Landroidx/compose/animation/core/H;", "", "invoke", "(Landroidx/compose/animation/core/u0;)Landroidx/compose/animation/core/H;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class EnterExitTransitionKt.createGraphicsLayerBlock.1.1.scale.1 extends Lambda implements l {
    final x $enter;
    final A $exit;

    public EnterExitTransitionKt.createGraphicsLayerBlock.1.1.scale.1(x x0, A a0) {
        this.$enter = x0;
        this.$exit = a0;
        super(1);
    }

    public final H invoke(u0 u00) {
        H h0;
        EnterExitState enterExitState0 = EnterExitState.Visible;
        if(u00.isTransitioningTo(EnterExitState.PreEnter, enterExitState0)) {
            N n0 = this.$enter.getData$animation_release().getScale();
            if(n0 != null) {
                h0 = n0.getAnimationSpec();
                return h0 == null ? EnterExitTransitionKt.access$getDefaultAlphaAndScaleSpring$p() : h0;
            }
            return EnterExitTransitionKt.access$getDefaultAlphaAndScaleSpring$p();
        }
        if(u00.isTransitioningTo(enterExitState0, EnterExitState.PostExit)) {
            N n1 = this.$exit.getData$animation_release().getScale();
            if(n1 != null) {
                h0 = n1.getAnimationSpec();
                if(h0 != null) {
                    return h0;
                }
            }
            return EnterExitTransitionKt.access$getDefaultAlphaAndScaleSpring$p();
        }
        return EnterExitTransitionKt.access$getDefaultAlphaAndScaleSpring$p();
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((u0)object0));
    }
}

