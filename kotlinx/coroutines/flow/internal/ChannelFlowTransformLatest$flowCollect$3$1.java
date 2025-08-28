package kotlinx.coroutines.flow.internal;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.l;

public final class ChannelFlowTransformLatest.flowCollect.3.1 implements i {
    public final Ref.ObjectRef b;
    public final V c;
    public final h d;
    public final i e;

    public ChannelFlowTransformLatest.flowCollect.3.1(Ref.ObjectRef ref$ObjectRef0, V v0, h h0, i i0) {
        super();
        this.b = ref$ObjectRef0;
        this.c = v0;
        this.d = h0;
        this.e = i0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        ChannelFlowTransformLatest.flowCollect.3.1 channelFlowTransformLatest$flowCollect$3$10;
        kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest.flowCollect.3.1.emit.1 channelFlowTransformLatest$flowCollect$3$1$emit$10;
        if(d0 instanceof kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest.flowCollect.3.1.emit.1) {
            channelFlowTransformLatest$flowCollect$3$1$emit$10 = (kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest.flowCollect.3.1.emit.1)d0;
            int v = channelFlowTransformLatest$flowCollect$3$1$emit$10.label;
            if((v & 0x80000000) == 0) {
                channelFlowTransformLatest$flowCollect$3$1$emit$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        ChannelFlowTransformLatest.flowCollect.3.1.this = channelFlowTransformLatest$flowCollect$3$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return ChannelFlowTransformLatest.flowCollect.3.1.this.emit(null, this);
                    }
                };
            }
            else {
                channelFlowTransformLatest$flowCollect$3$1$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            channelFlowTransformLatest$flowCollect$3$1$emit$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    ChannelFlowTransformLatest.flowCollect.3.1.this = channelFlowTransformLatest$flowCollect$3$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return ChannelFlowTransformLatest.flowCollect.3.1.this.emit(null, this);
                }
            };
        }
        Object object1 = channelFlowTransformLatest$flowCollect$3$1$emit$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(channelFlowTransformLatest$flowCollect$3$1$emit$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                N0 n00 = (N0)this.b.element;
                if(n00 != null) {
                    n00.cancel(new ChildCancelledException());
                    channelFlowTransformLatest$flowCollect$3$1$emit$10.L$0 = this;
                    channelFlowTransformLatest$flowCollect$3$1$emit$10.L$1 = object0;
                    channelFlowTransformLatest$flowCollect$3$1$emit$10.L$2 = n00;
                    channelFlowTransformLatest$flowCollect$3$1$emit$10.label = 1;
                    if(n00.join(channelFlowTransformLatest$flowCollect$3$1$emit$10) == object2) {
                        return object2;
                    }
                }
                channelFlowTransformLatest$flowCollect$3$10 = this;
                break;
            }
            case 1: {
                N0 n01 = (N0)channelFlowTransformLatest$flowCollect$3$1$emit$10.L$2;
                object0 = channelFlowTransformLatest$flowCollect$3$1$emit$10.L$1;
                channelFlowTransformLatest$flowCollect$3$10 = (ChannelFlowTransformLatest.flowCollect.3.1)channelFlowTransformLatest$flowCollect$3$1$emit$10.L$0;
                r.throwOnFailure(object1);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest.flowCollect.3.1.2 channelFlowTransformLatest$flowCollect$3$1$20 = new p(channelFlowTransformLatest$flowCollect$3$10.e, object0, null) {
            final i $collector;
            final Object $value;
            int label;

            {
                h.this = h0;
                this.$collector = i0;
                this.$value = object0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest.flowCollect.3.1.2(h.this, this.$collector, this.$value, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest.flowCollect.3.1.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return h.access$getTransform$p(h.this).invoke(this.$collector, this.$value, this) == object1 ? object1 : L.INSTANCE;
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
        };
        channelFlowTransformLatest$flowCollect$3$10.b.element = l.launch$default(channelFlowTransformLatest$flowCollect$3$10.c, null, CoroutineStart.UNDISPATCHED, channelFlowTransformLatest$flowCollect$3$1$20, 1, null);
        return L.INSTANCE;
    }
}

