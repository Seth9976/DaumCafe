package kotlinx.coroutines.flow;

import U7.p;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public final class SubscribedSharedFlow implements U {
    public final U b;
    public final p c;

    public SubscribedSharedFlow(U u0, p p0) {
        super();
        this.b = u0;
        this.c = p0;
    }

    @Override  // kotlinx.coroutines.flow.U
    public Object collect(i i0, d d0) {
        kotlinx.coroutines.flow.SubscribedSharedFlow.collect.1 subscribedSharedFlow$collect$10;
        if(d0 instanceof kotlinx.coroutines.flow.SubscribedSharedFlow.collect.1) {
            subscribedSharedFlow$collect$10 = (kotlinx.coroutines.flow.SubscribedSharedFlow.collect.1)d0;
            int v = subscribedSharedFlow$collect$10.label;
            if((v & 0x80000000) == 0) {
                subscribedSharedFlow$collect$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        SubscribedSharedFlow.this = subscribedSharedFlow0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SubscribedSharedFlow.this.collect(null, this);
                    }
                };
            }
            else {
                subscribedSharedFlow$collect$10.label = v ^ 0x80000000;
            }
        }
        else {
            subscribedSharedFlow$collect$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    SubscribedSharedFlow.this = subscribedSharedFlow0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SubscribedSharedFlow.this.collect(null, this);
                }
            };
        }
        Object object0 = subscribedSharedFlow$collect$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(subscribedSharedFlow$collect$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                SubscribedFlowCollector subscribedFlowCollector0 = new SubscribedFlowCollector(i0, this.c);
                subscribedSharedFlow$collect$10.label = 1;
                if(this.b.collect(subscribedFlowCollector0, subscribedSharedFlow$collect$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        throw new KotlinNothingValueException();
    }

    @Override  // kotlinx.coroutines.flow.U
    public List getReplayCache() {
        return this.b.getReplayCache();
    }
}

