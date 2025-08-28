package kotlinx.coroutines.flow;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.m;
import kotlin.r;
import kotlinx.coroutines.flow.internal.SafeCollector;

public final class SubscribedFlowCollector implements i {
    public final i b;
    public final p c;

    public SubscribedFlowCollector(i i0, p p0) {
        super();
        this.b = i0;
        this.c = p0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.b.emit(object0, d0);
    }

    public final Object onSubscription(d d0) {
        SubscribedFlowCollector subscribedFlowCollector0;
        SafeCollector safeCollector0;
        kotlinx.coroutines.flow.SubscribedFlowCollector.onSubscription.1 subscribedFlowCollector$onSubscription$10;
        if(d0 instanceof kotlinx.coroutines.flow.SubscribedFlowCollector.onSubscription.1) {
            subscribedFlowCollector$onSubscription$10 = (kotlinx.coroutines.flow.SubscribedFlowCollector.onSubscription.1)d0;
            int v = subscribedFlowCollector$onSubscription$10.label;
            if((v & 0x80000000) == 0) {
                subscribedFlowCollector$onSubscription$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        SubscribedFlowCollector.this = subscribedFlowCollector0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SubscribedFlowCollector.this.onSubscription(this);
                    }
                };
            }
            else {
                subscribedFlowCollector$onSubscription$10.label = v ^ 0x80000000;
            }
        }
        else {
            subscribedFlowCollector$onSubscription$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    SubscribedFlowCollector.this = subscribedFlowCollector0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SubscribedFlowCollector.this.onSubscription(this);
                }
            };
        }
        Object object0 = subscribedFlowCollector$onSubscription$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(subscribedFlowCollector$onSubscription$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                m m0 = subscribedFlowCollector$onSubscription$10.getContext();
                safeCollector0 = new SafeCollector(this.b, m0);
                try {
                    subscribedFlowCollector$onSubscription$10.L$0 = this;
                    subscribedFlowCollector$onSubscription$10.L$1 = safeCollector0;
                    subscribedFlowCollector$onSubscription$10.label = 1;
                    if(this.c.invoke(safeCollector0, subscribedFlowCollector$onSubscription$10) == object1) {
                        return object1;
                    }
                }
                catch(Throwable throwable0) {
                    safeCollector0.releaseIntercepted();
                    throw throwable0;
                }
                subscribedFlowCollector0 = this;
                break;
            }
            case 1: {
                safeCollector0 = (SafeCollector)subscribedFlowCollector$onSubscription$10.L$1;
                subscribedFlowCollector0 = (SubscribedFlowCollector)subscribedFlowCollector$onSubscription$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable0) {
                    safeCollector0.releaseIntercepted();
                    throw throwable0;
                }
            }
            case 2: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        safeCollector0.releaseIntercepted();
        i i0 = subscribedFlowCollector0.b;
        if(i0 instanceof SubscribedFlowCollector) {
            subscribedFlowCollector$onSubscription$10.L$0 = null;
            subscribedFlowCollector$onSubscription$10.L$1 = null;
            subscribedFlowCollector$onSubscription$10.label = 2;
            return ((SubscribedFlowCollector)i0).onSubscription(subscribedFlowCollector$onSubscription$10) == object1 ? object1 : L.INSTANCE;
        }
        return L.INSTANCE;
    }
}

