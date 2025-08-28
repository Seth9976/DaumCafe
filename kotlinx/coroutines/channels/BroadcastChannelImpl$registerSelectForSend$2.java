package kotlinx.coroutines.channels;

import O7.d;
import U7.p;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.selects.TrySelectDetailedResult;
import kotlinx.coroutines.selects.m;
import kotlinx.coroutines.selects.n;

@d(c = "kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2", f = "BroadcastChannel.kt", i = {}, l = {0x120}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001A\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"E", "Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 9, 0})
final class BroadcastChannelImpl.registerSelectForSend.2 extends SuspendLambda implements p {
    final Object $element;
    final n $select;
    int label;

    public BroadcastChannelImpl.registerSelectForSend.2(BroadcastChannelImpl broadcastChannelImpl0, Object object0, n n0, kotlin.coroutines.d d0) {
        BroadcastChannelImpl.this = broadcastChannelImpl0;
        this.$element = object0;
        this.$select = n0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new BroadcastChannelImpl.registerSelectForSend.2(BroadcastChannelImpl.this, this.$element, this.$select, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((BroadcastChannelImpl.registerSelectForSend.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object2;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        boolean z = true;
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    this.label = 1;
                    if(BroadcastChannelImpl.this.send(this.$element, this) == object1) {
                        return object1;
                    label_8:
                        r.throwOnFailure(object0);
                    }
                    break;
                }
                catch(Throwable throwable0) {
                    goto label_11;
                }
            }
            case 1: {
                goto label_8;
            label_11:
                if(!BroadcastChannelImpl.this.isClosedForSend() || !(throwable0 instanceof ClosedSendChannelException) && BroadcastChannelImpl.this.i() != throwable0) {
                    throw throwable0;
                }
                z = false;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        ReentrantLock reentrantLock0 = BroadcastChannelImpl.access$getLock$p(BroadcastChannelImpl.this);
        BroadcastChannelImpl broadcastChannelImpl0 = BroadcastChannelImpl.this;
        n n0 = this.$select;
        reentrantLock0.lock();
        try {
            HashMap hashMap0 = BroadcastChannelImpl.access$getOnSendInternalResult$p(broadcastChannelImpl0);
            L l0 = z ? L.INSTANCE : BufferedChannelKt.getCHANNEL_CLOSED();
            hashMap0.put(n0, l0);
            A.checkNotNull(n0, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            m m0 = (m)n0;
            object2 = L.INSTANCE;
            if(((m)n0).trySelectDetailed(broadcastChannelImpl0, object2) != TrySelectDetailedResult.REREGISTER) {
                BroadcastChannelImpl.access$getOnSendInternalResult$p(broadcastChannelImpl0).remove(n0);
            }
        }
        catch(Throwable throwable1) {
            reentrantLock0.unlock();
            throw throwable1;
        }
        reentrantLock0.unlock();
        return object2;
    }
}

