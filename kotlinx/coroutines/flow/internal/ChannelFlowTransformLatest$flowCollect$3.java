package kotlinx.coroutines.flow.internal;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.i;

@d(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", f = "Merge.kt", i = {}, l = {23}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001A\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H\u008A@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 9, 0})
final class ChannelFlowTransformLatest.flowCollect.3 extends SuspendLambda implements p {
    final i $collector;
    private Object L$0;
    int label;

    public ChannelFlowTransformLatest.flowCollect.3(h h0, i i0, kotlin.coroutines.d d0) {
        h.this = h0;
        this.$collector = i0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new ChannelFlowTransformLatest.flowCollect.3(h.this, this.$collector, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((ChannelFlowTransformLatest.flowCollect.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                V v0 = (V)this.L$0;
                ChannelFlowTransformLatest.flowCollect.3.1 channelFlowTransformLatest$flowCollect$3$10 = new ChannelFlowTransformLatest.flowCollect.3.1(new Ref.ObjectRef(), v0, h.this, this.$collector);
                this.label = 1;
                return h.this.b.collect(channelFlowTransformLatest$flowCollect$3$10, this) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

