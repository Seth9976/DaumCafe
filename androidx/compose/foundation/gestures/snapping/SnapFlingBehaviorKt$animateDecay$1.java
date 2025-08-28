package androidx.compose.foundation.gestures.snapping;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt", f = "SnapFlingBehavior.kt", i = {0, 0, 0}, l = {334}, m = "animateDecay", n = {"animationState", "previousValue", "targetOffset"}, s = {"L$0", "L$1", "F$0"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class SnapFlingBehaviorKt.animateDecay.1 extends ContinuationImpl {
    float F$0;
    Object L$0;
    Object L$1;
    int label;
    Object result;

    public SnapFlingBehaviorKt.animateDecay.1(kotlin.coroutines.d d0) {
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return l.access$animateDecay(null, 0.0f, null, null, null, this);
    }
}

