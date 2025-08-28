package androidx.compose.foundation.gestures.snapping;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", f = "SnapFlingBehavior.kt", i = {0}, l = {0x7B}, m = "fling", n = {"onRemainingScrollOffsetUpdate"}, s = {"L$0"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class SnapFlingBehavior.fling.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public SnapFlingBehavior.fling.1(SnapFlingBehavior snapFlingBehavior0, kotlin.coroutines.d d0) {
        SnapFlingBehavior.this = snapFlingBehavior0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return SnapFlingBehavior.access$fling(SnapFlingBehavior.this, null, 0.0f, null, this);
    }
}

