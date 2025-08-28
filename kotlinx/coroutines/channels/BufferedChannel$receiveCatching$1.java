package kotlinx.coroutines.channels;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "kotlinx.coroutines.channels.BufferedChannel", f = "BufferedChannel.kt", i = {}, l = {0x2FA}, m = "receiveCatching-JP2dKIU$suspendImpl", n = {}, s = {})
@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class BufferedChannel.receiveCatching.1 extends ContinuationImpl {
    int label;
    Object result;

    public BufferedChannel.receiveCatching.1(BufferedChannel bufferedChannel0, kotlin.coroutines.d d0) {
        BufferedChannel.this = bufferedChannel0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        Object object1 = BufferedChannel.q(BufferedChannel.this, this);
        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : r.box-impl(object1);
    }
}

