package kotlinx.coroutines.channels;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "kotlinx.coroutines.channels.TickerChannelsKt", f = "TickerChannels.kt", i = {0, 0, 1, 1, 2, 2}, l = {102, 104, 105}, m = "fixedDelayTicker", n = {"channel", "delayMillis", "channel", "delayMillis", "channel", "delayMillis"}, s = {"L$0", "J$0", "L$0", "J$0", "L$0", "J$0"})
@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class TickerChannelsKt.fixedDelayTicker.1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    Object result;

    public TickerChannelsKt.fixedDelayTicker.1(kotlin.coroutines.d d0) {
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return TickerChannelsKt.access$fixedDelayTicker(0L, 0L, null, this);
    }
}

