package androidx.compose.foundation;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.compose.foundation.HoverableNode", f = "Hoverable.kt", i = {0, 0}, l = {0x6F}, m = "emitEnter", n = {"this", "interaction"}, s = {"L$0", "L$1"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class HoverableNode.emitEnter.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;

    public HoverableNode.emitEnter.1(HoverableNode hoverableNode0, kotlin.coroutines.d d0) {
        HoverableNode.this = hoverableNode0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return HoverableNode.access$emitEnter(HoverableNode.this, this);
    }
}

