package androidx.compose.animation;

import U7.l;
import androidx.compose.animation.core.j;
import androidx.compose.ui.graphics.J1;
import androidx.compose.ui.graphics.K1;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/core/j;", "it", "Landroidx/compose/ui/graphics/J1;", "invoke-LIALnN8", "(Landroidx/compose/animation/core/j;)J", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class EnterExitTransitionKt.TransformOriginVectorConverter.2 extends Lambda implements l {
    public static final EnterExitTransitionKt.TransformOriginVectorConverter.2 INSTANCE;

    static {
        EnterExitTransitionKt.TransformOriginVectorConverter.2.INSTANCE = new EnterExitTransitionKt.TransformOriginVectorConverter.2();
    }

    public EnterExitTransitionKt.TransformOriginVectorConverter.2() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return J1.box-impl(this.invoke-LIALnN8(((j)object0)));
    }

    public final long invoke-LIALnN8(j j0) {
        return K1.TransformOrigin(j0.getV1(), j0.getV2());
    }
}

