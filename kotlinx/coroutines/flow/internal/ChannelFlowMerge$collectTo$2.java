package kotlinx.coroutines.flow.internal;

import U7.p;
import kotlin.L;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.l;
import kotlinx.coroutines.sync.SemaphoreImpl;
import kotlinx.coroutines.sync.d;

public final class ChannelFlowMerge.collectTo.2 implements i {
    public final N0 b;
    public final d c;
    public final y d;
    public final u e;

    public ChannelFlowMerge.collectTo.2(N0 n00, d d0, y y0, u u0) {
        super();
        this.b = n00;
        this.c = d0;
        this.d = y0;
        this.e = u0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, kotlin.coroutines.d d0) {
        return this.emit(((h)object0), d0);
    }

    public final Object emit(h h0, kotlin.coroutines.d d0) {
        ChannelFlowMerge.collectTo.2 channelFlowMerge$collectTo$20;
        kotlinx.coroutines.flow.internal.ChannelFlowMerge.collectTo.2.emit.1 channelFlowMerge$collectTo$2$emit$10;
        if(d0 instanceof kotlinx.coroutines.flow.internal.ChannelFlowMerge.collectTo.2.emit.1) {
            channelFlowMerge$collectTo$2$emit$10 = (kotlinx.coroutines.flow.internal.ChannelFlowMerge.collectTo.2.emit.1)d0;
            int v = channelFlowMerge$collectTo$2$emit$10.label;
            if((v & 0x80000000) == 0) {
                channelFlowMerge$collectTo$2$emit$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        ChannelFlowMerge.collectTo.2.this = channelFlowMerge$collectTo$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return ChannelFlowMerge.collectTo.2.this.emit(null, this);
                    }
                };
            }
            else {
                channelFlowMerge$collectTo$2$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            channelFlowMerge$collectTo$2$emit$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    ChannelFlowMerge.collectTo.2.this = channelFlowMerge$collectTo$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return ChannelFlowMerge.collectTo.2.this.emit(null, this);
                }
            };
        }
        Object object0 = channelFlowMerge$collectTo$2$emit$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(channelFlowMerge$collectTo$2$emit$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                N0 n00 = this.b;
                if(n00 != null) {
                    Q0.ensureActive(n00);
                }
                channelFlowMerge$collectTo$2$emit$10.L$0 = this;
                channelFlowMerge$collectTo$2$emit$10.L$1 = h0;
                channelFlowMerge$collectTo$2$emit$10.label = 1;
                if(((SemaphoreImpl)this.c).acquire(channelFlowMerge$collectTo$2$emit$10) == object1) {
                    return object1;
                }
                channelFlowMerge$collectTo$20 = this;
                break;
            }
            case 1: {
                h0 = (h)channelFlowMerge$collectTo$2$emit$10.L$1;
                channelFlowMerge$collectTo$20 = (ChannelFlowMerge.collectTo.2)channelFlowMerge$collectTo$2$emit$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        kotlinx.coroutines.flow.internal.ChannelFlowMerge.collectTo.2.1 channelFlowMerge$collectTo$2$10 = new p(channelFlowMerge$collectTo$20.e, channelFlowMerge$collectTo$20.c, null) {
            final u $collector;
            final h $inner;
            final d $semaphore;
            int label;

            {
                this.$inner = h0;
                this.$collector = u0;
                this.$semaphore = d0;
                super(2, d1);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new kotlinx.coroutines.flow.internal.ChannelFlowMerge.collectTo.2.1(this.$inner, this.$collector, this.$semaphore, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((kotlinx.coroutines.flow.internal.ChannelFlowMerge.collectTo.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            this.label = 1;
                            if(this.$inner.collect(this.$collector, this) == object1) {
                                return object1;
                            label_7:
                                r.throwOnFailure(object0);
                            }
                            break;
                        }
                        catch(Throwable throwable0) {
                            ((SemaphoreImpl)this.$semaphore).release();
                            throw throwable0;
                        }
                    }
                    case 1: {
                        goto label_7;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                ((SemaphoreImpl)this.$semaphore).release();
                return L.INSTANCE;
            }
        };
        l.launch$default(channelFlowMerge$collectTo$20.d, null, null, channelFlowMerge$collectTo$2$10, 3, null);
        return L.INSTANCE;
    }
}

