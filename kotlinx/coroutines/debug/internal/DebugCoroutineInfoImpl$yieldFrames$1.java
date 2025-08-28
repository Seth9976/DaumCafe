package kotlinx.coroutines.debug.internal;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl", f = "DebugCoroutineInfoImpl.kt", i = {0, 0, 0}, l = {0xA7}, m = "yieldFrames", n = {"this", "$this$yieldFrames", "frame"}, s = {"L$0", "L$1", "L$2"})
@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class DebugCoroutineInfoImpl.yieldFrames.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;

    public DebugCoroutineInfoImpl.yieldFrames.1(h h0, kotlin.coroutines.d d0) {
        h.this = h0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return h.access$yieldFrames(h.this, null, null, this);
    }
}

