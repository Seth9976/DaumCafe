package androidx.compose.material3;

import U7.p;
import androidx.compose.ui.input.pointer.y;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.FloatRef;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/input/pointer/y;", "pointerInput", "", "offset", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/input/pointer/y;F)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SliderKt.awaitSlop.postPointerSlop.1 extends Lambda implements p {
    final Ref.FloatRef $initialDelta;

    public SliderKt.awaitSlop.postPointerSlop.1(Ref.FloatRef ref$FloatRef0) {
        this.$initialDelta = ref$FloatRef0;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((y)object0), ((Number)object1).floatValue());
        return L.INSTANCE;
    }

    public final void invoke(y y0, float f) {
        y0.consume();
        this.$initialDelta.element = f;
    }
}

