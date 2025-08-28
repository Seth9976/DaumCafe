package kotlinx.coroutines.channels;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "kotlinx.coroutines.channels.ReceiveChannel$DefaultImpls", f = "Channel.kt", i = {}, l = {380}, m = "receiveOrNull", n = {}, s = {})
@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class ReceiveChannel.receiveOrNull.1 extends ContinuationImpl {
    int label;
    Object result;

    public ReceiveChannel.receiveOrNull.1(kotlin.coroutines.d d0) {
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return ReceiveChannel.DefaultImpls.receiveOrNull(null, this);
    }
}

