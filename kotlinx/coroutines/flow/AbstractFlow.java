package kotlinx.coroutines.flow;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.internal.SafeCollector;

public abstract class AbstractFlow implements b, h {
    public AbstractFlow() {
        super();
    }

    @Override  // kotlinx.coroutines.flow.h, kotlinx.coroutines.flow.b
    public final Object collect(i i0, d d0) {
        SafeCollector safeCollector1;
        Throwable throwable1;
        kotlinx.coroutines.flow.AbstractFlow.collect.1 abstractFlow$collect$10;
        if(d0 instanceof kotlinx.coroutines.flow.AbstractFlow.collect.1) {
            abstractFlow$collect$10 = (kotlinx.coroutines.flow.AbstractFlow.collect.1)d0;
            int v = abstractFlow$collect$10.label;
            if((v & 0x80000000) == 0) {
                abstractFlow$collect$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        AbstractFlow.this = abstractFlow0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AbstractFlow.this.collect(null, this);
                    }
                };
            }
            else {
                abstractFlow$collect$10.label = v ^ 0x80000000;
            }
        }
        else {
            abstractFlow$collect$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    AbstractFlow.this = abstractFlow0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AbstractFlow.this.collect(null, this);
                }
            };
        }
        Object object0 = abstractFlow$collect$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(abstractFlow$collect$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                SafeCollector safeCollector0 = new SafeCollector(i0, abstractFlow$collect$10.getContext());
                try {
                    abstractFlow$collect$10.L$0 = safeCollector0;
                    abstractFlow$collect$10.label = 1;
                    if(this.collectSafely(safeCollector0, abstractFlow$collect$10) == object1) {
                        return object1;
                    }
                }
                catch(Throwable throwable0) {
                    throwable1 = throwable0;
                    safeCollector1 = safeCollector0;
                    safeCollector1.releaseIntercepted();
                    throw throwable1;
                }
                safeCollector1 = safeCollector0;
                break;
            }
            case 1: {
                safeCollector1 = (SafeCollector)abstractFlow$collect$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable1) {
                }
                safeCollector1.releaseIntercepted();
                throw throwable1;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        safeCollector1.releaseIntercepted();
        return L.INSTANCE;
    }

    public abstract Object collectSafely(i arg1, d arg2);
}

