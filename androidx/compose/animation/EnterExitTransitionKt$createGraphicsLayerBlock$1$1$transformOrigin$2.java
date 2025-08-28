package androidx.compose.animation;

import U7.l;
import androidx.compose.ui.graphics.J1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/EnterExitState;", "it", "Landroidx/compose/ui/graphics/J1;", "invoke-LIALnN8", "(Landroidx/compose/animation/EnterExitState;)J", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class EnterExitTransitionKt.createGraphicsLayerBlock.1.1.transformOrigin.2 extends Lambda implements l {
    final x $enter;
    final A $exit;
    final J1 $transformOriginWhenVisible;

    public EnterExitTransitionKt.createGraphicsLayerBlock.1.1.transformOrigin.2(J1 j10, x x0, A a0) {
        this.$transformOriginWhenVisible = j10;
        this.$enter = x0;
        this.$exit = a0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return J1.box-impl(this.invoke-LIALnN8(((EnterExitState)object0)));
    }

    public final long invoke-LIALnN8(EnterExitState enterExitState0) {
        J1 j10 = null;
        int v = u.$EnumSwitchMapping$0[enterExitState0.ordinal()];
        if(v == 1) {
            j10 = this.$transformOriginWhenVisible;
        }
        else {
            switch(v) {
                case 2: {
                    N n0 = this.$enter.getData$animation_release().getScale();
                    if(n0 != null) {
                        j10 = J1.box-impl(n0.getTransformOrigin-SzJe1aQ());
                        return j10 == null ? J1.Companion.getCenter-SzJe1aQ() : j10.unbox-impl();
                    }
                    n0 = this.$exit.getData$animation_release().getScale();
                    if(n0 != null) {
                        j10 = J1.box-impl(n0.getTransformOrigin-SzJe1aQ());
                        return j10 == null ? J1.Companion.getCenter-SzJe1aQ() : j10.unbox-impl();
                    }
                    break;
                }
                case 3: {
                    N n1 = this.$exit.getData$animation_release().getScale();
                    if(n1 != null) {
                        j10 = J1.box-impl(n1.getTransformOrigin-SzJe1aQ());
                        return j10 == null ? J1.Companion.getCenter-SzJe1aQ() : j10.unbox-impl();
                    }
                    n1 = this.$enter.getData$animation_release().getScale();
                    if(n1 != null) {
                        j10 = J1.box-impl(n1.getTransformOrigin-SzJe1aQ());
                        return j10 == null ? J1.Companion.getCenter-SzJe1aQ() : j10.unbox-impl();
                    }
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        return j10 == null ? J1.Companion.getCenter-SzJe1aQ() : j10.unbox-impl();
    }
}

