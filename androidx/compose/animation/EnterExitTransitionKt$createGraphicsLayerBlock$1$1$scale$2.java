package androidx.compose.animation;

import U7.l;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Landroidx/compose/animation/EnterExitState;", "invoke", "(Landroidx/compose/animation/EnterExitState;)Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class EnterExitTransitionKt.createGraphicsLayerBlock.1.1.scale.2 extends Lambda implements l {
    final x $enter;
    final A $exit;

    public EnterExitTransitionKt.createGraphicsLayerBlock.1.1.scale.2(x x0, A a0) {
        this.$enter = x0;
        this.$exit = a0;
        super(1);
    }

    public final Float invoke(EnterExitState enterExitState0) {
        float f = 1.0f;
        switch(t.$EnumSwitchMapping$0[enterExitState0.ordinal()]) {
            case 1: {
                break;
            }
            case 2: {
                N n1 = this.$enter.getData$animation_release().getScale();
                if(n1 != null) {
                    f = n1.getScale();
                }
                break;
            }
            case 3: {
                N n0 = this.$exit.getData$animation_release().getScale();
                return n0 == null ? 1.0f : n0.getScale();
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return f;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((EnterExitState)object0));
    }
}

