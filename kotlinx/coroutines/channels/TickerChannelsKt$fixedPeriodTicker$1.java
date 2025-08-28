package kotlinx.coroutines.channels;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "kotlinx.coroutines.channels.TickerChannelsKt", f = "TickerChannels.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3}, l = {80, 84, 90, 92}, m = "fixedPeriodTicker", n = {"channel", "delayMillis", "deadline", "channel", "deadline", "delayNs", "channel", "deadline", "delayNs", "channel", "deadline", "delayNs"}, s = {"L$0", "J$0", "J$1", "L$0", "J$0", "J$1", "L$0", "J$0", "J$1", "L$0", "J$0", "J$1"})
@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class TickerChannelsKt.fixedPeriodTicker.1 extends ContinuationImpl {
    long J$0;
    long J$1;
    Object L$0;
    int label;
    Object result;

    public TickerChannelsKt.fixedPeriodTicker.1(kotlin.coroutines.d d0) {
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return TickerChannelsKt.access$fixedPeriodTicker(0L, 0L, null, this);
    }
}

