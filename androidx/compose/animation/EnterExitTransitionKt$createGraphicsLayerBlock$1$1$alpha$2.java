package androidx.compose.animation;

import U7.l;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Landroidx/compose/animation/EnterExitState;", "invoke", "(Landroidx/compose/animation/EnterExitState;)Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class EnterExitTransitionKt.createGraphicsLayerBlock.1.1.alpha.2 extends Lambda implements l {
    final x $enter;
    final A $exit;

    public EnterExitTransitionKt.createGraphicsLayerBlock.1.1.alpha.2(x x0, A a0) {
        this.$enter = x0;
        this.$exit = a0;
        super(1);
    }

    public final Float invoke(EnterExitState enterExitState0) {
        float f = 1.0f;
        switch(s.$EnumSwitchMapping$0[enterExitState0.ordinal()]) {
            case 1: {
                break;
            }
            case 2: {
                C c1 = this.$enter.getData$animation_release().getFade();
                if(c1 != null) {
                    f = c1.getAlpha();
                }
                break;
            }
            case 3: {
                C c0 = this.$exit.getData$animation_release().getFade();
                return c0 == null ? 1.0f : c0.getAlpha();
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

