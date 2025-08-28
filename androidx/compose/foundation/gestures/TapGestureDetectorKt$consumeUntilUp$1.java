package androidx.compose.foundation.gestures;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", i = {0}, l = {0xC3}, m = "consumeUntilUp", n = {"$this$consumeUntilUp"}, s = {"L$0"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class TapGestureDetectorKt.consumeUntilUp.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public TapGestureDetectorKt.consumeUntilUp.1(kotlin.coroutines.d d0) {
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return TapGestureDetectorKt.access$consumeUntilUp(null, this);
    }
}

