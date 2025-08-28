package androidx.compose.foundation.gestures;

import U7.l;
import androidx.compose.ui.input.pointer.M;
import androidx.compose.ui.input.pointer.y;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/input/pointer/y;", "change", "", "invoke", "(Landroidx/compose/ui/input/pointer/y;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ScrollableKt.CanDragCalculation.1 extends Lambda implements l {
    public static final ScrollableKt.CanDragCalculation.1 INSTANCE;

    static {
        ScrollableKt.CanDragCalculation.1.INSTANCE = new ScrollableKt.CanDragCalculation.1();
    }

    public ScrollableKt.CanDragCalculation.1() {
        super(1);
    }

    public final Boolean invoke(y y0) {
        return Boolean.valueOf(!M.equals-impl0(y0.getType-T8wyACA(), M.Companion.getMouse-T8wyACA()));
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((y)object0));
    }
}

