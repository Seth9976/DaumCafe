package kotlinx.coroutines.flow;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", f = "Channels.kt", i = {0, 0, 0, 1, 1, 1}, l = {0x20, 33}, m = "emitAllImpl$FlowKt__ChannelsKt", n = {"$this$emitAllImpl", "channel", "consume", "$this$emitAllImpl", "channel", "consume"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"})
@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class FlowKt__ChannelsKt.emitAllImpl.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    Object result;

    public FlowKt__ChannelsKt.emitAllImpl.1(kotlin.coroutines.d d0) {
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return o.access$emitAllImpl$FlowKt__ChannelsKt(null, null, false, this);
    }
}

