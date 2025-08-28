package androidx.compose.animation;

import U7.l;
import androidx.compose.animation.core.j;
import androidx.compose.ui.graphics.J1;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/graphics/J1;", "it", "Landroidx/compose/animation/core/j;", "invoke-__ExYCQ", "(J)Landroidx/compose/animation/core/j;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class EnterExitTransitionKt.TransformOriginVectorConverter.1 extends Lambda implements l {
    public static final EnterExitTransitionKt.TransformOriginVectorConverter.1 INSTANCE;

    static {
        EnterExitTransitionKt.TransformOriginVectorConverter.1.INSTANCE = new EnterExitTransitionKt.TransformOriginVectorConverter.1();
    }

    public EnterExitTransitionKt.TransformOriginVectorConverter.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke-__ExYCQ(((J1)object0).unbox-impl());
    }

    public final j invoke-__ExYCQ(long v) {
        return new j(J1.getPivotFractionX-impl(v), J1.getPivotFractionY-impl(v));
    }
}

