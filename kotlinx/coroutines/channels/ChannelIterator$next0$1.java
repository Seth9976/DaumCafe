package kotlinx.coroutines.channels;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "kotlinx.coroutines.channels.ChannelIterator$DefaultImpls", f = "Channel.kt", i = {0}, l = {599}, m = "next", n = {"$this"}, s = {"L$0"})
@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class ChannelIterator.next0.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public ChannelIterator.next0.1(kotlin.coroutines.d d0) {
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return ChannelIterator.DefaultImpls.next(null, this);
    }
}

