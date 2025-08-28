package androidx.compose.foundation.gestures;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.compose.foundation.gestures.ScrollableKt", f = "Scrollable.kt", i = {0, 0}, l = {966}, m = "semanticsScrollBy-d-4ec7I", n = {"$this$semanticsScrollBy_u2dd_u2d4ec7I", "previousValue"}, s = {"L$0", "L$1"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class ScrollableKt.semanticsScrollBy.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;

    public ScrollableKt.semanticsScrollBy.1(kotlin.coroutines.d d0) {
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return Q.access$semanticsScrollBy-d-4ec7I(null, 0L, this);
    }
}

