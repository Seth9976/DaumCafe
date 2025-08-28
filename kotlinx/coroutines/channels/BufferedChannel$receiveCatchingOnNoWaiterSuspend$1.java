package kotlinx.coroutines.channels;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "kotlinx.coroutines.channels.BufferedChannel", f = "BufferedChannel.kt", i = {0, 0, 0, 0}, l = {0xC0F}, m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk", n = {"this", "segment", "index", "r"}, s = {"L$0", "L$1", "I$0", "J$0"})
@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class BufferedChannel.receiveCatchingOnNoWaiterSuspend.1 extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    Object result;

    public BufferedChannel.receiveCatchingOnNoWaiterSuspend.1(BufferedChannel bufferedChannel0, kotlin.coroutines.d d0) {
        BufferedChannel.this = bufferedChannel0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        Object object1 = BufferedChannel.this.r(null, 0, 0L, this);
        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : r.box-impl(object1);
    }
}

