package androidx.compose.foundation.text;

import O.i;
import U7.p;
import androidx.compose.ui.input.pointer.y;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/input/pointer/y;", "<anonymous parameter 0>", "LO/i;", "offset", "Lkotlin/L;", "invoke-Uv8p0NA", "(Landroidx/compose/ui/input/pointer/y;J)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LongPressTextDragObserverKt.detectDragGesturesWithObserver.5 extends Lambda implements p {
    final P $observer;

    public LongPressTextDragObserverKt.detectDragGesturesWithObserver.5(P p0) {
        this.$observer = p0;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke-Uv8p0NA(((y)object0), ((i)object1).unbox-impl());
        return L.INSTANCE;
    }

    public final void invoke-Uv8p0NA(y y0, long v) {
        this.$observer.onDrag-k-4lQ0M(v);
    }
}

