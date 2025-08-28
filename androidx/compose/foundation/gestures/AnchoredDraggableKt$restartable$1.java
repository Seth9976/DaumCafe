package androidx.compose.foundation.gestures;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt", f = "AnchoredDraggable.kt", i = {}, l = {0x457}, m = "restartable", n = {}, s = {})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class AnchoredDraggableKt.restartable.1 extends ContinuationImpl {
    int label;
    Object result;

    public AnchoredDraggableKt.restartable.1(kotlin.coroutines.d d0) {
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return AnchoredDraggableKt.access$restartable(null, null, this);
    }
}

