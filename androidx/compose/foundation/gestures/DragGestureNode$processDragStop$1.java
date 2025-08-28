package androidx.compose.foundation.gestures;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.compose.foundation.gestures.DragGestureNode", f = "Draggable.kt", i = {0, 0}, l = {558}, m = "processDragStop", n = {"this", "event"}, s = {"L$0", "L$1"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class DragGestureNode.processDragStop.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;

    public DragGestureNode.processDragStop.1(DragGestureNode dragGestureNode0, kotlin.coroutines.d d0) {
        DragGestureNode.this = dragGestureNode0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return DragGestureNode.access$processDragStop(DragGestureNode.this, null, this);
    }
}

