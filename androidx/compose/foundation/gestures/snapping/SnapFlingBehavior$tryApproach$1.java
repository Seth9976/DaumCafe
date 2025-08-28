package androidx.compose.foundation.gestures.snapping;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", f = "SnapFlingBehavior.kt", i = {}, l = {0xBB}, m = "tryApproach", n = {}, s = {})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class SnapFlingBehavior.tryApproach.1 extends ContinuationImpl {
    int label;
    Object result;

    public SnapFlingBehavior.tryApproach.1(SnapFlingBehavior snapFlingBehavior0, kotlin.coroutines.d d0) {
        SnapFlingBehavior.this = snapFlingBehavior0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return SnapFlingBehavior.access$tryApproach(SnapFlingBehavior.this, null, 0.0f, 0.0f, null, this);
    }
}

