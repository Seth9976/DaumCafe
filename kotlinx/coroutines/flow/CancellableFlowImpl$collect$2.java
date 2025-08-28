package kotlinx.coroutines.flow;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.Q0;

public final class CancellableFlowImpl.collect.2 implements i {
    public final i b;

    public CancellableFlowImpl.collect.2(i i0) {
        super();
        this.b = i0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        kotlinx.coroutines.flow.CancellableFlowImpl.collect.2.emit.1 cancellableFlowImpl$collect$2$emit$10;
        if(d0 instanceof kotlinx.coroutines.flow.CancellableFlowImpl.collect.2.emit.1) {
            cancellableFlowImpl$collect$2$emit$10 = (kotlinx.coroutines.flow.CancellableFlowImpl.collect.2.emit.1)d0;
            int v = cancellableFlowImpl$collect$2$emit$10.label;
            if((v & 0x80000000) == 0) {
                cancellableFlowImpl$collect$2$emit$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        CancellableFlowImpl.collect.2.this = cancellableFlowImpl$collect$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return CancellableFlowImpl.collect.2.this.emit(null, this);
                    }
                };
            }
            else {
                cancellableFlowImpl$collect$2$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            cancellableFlowImpl$collect$2$emit$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    CancellableFlowImpl.collect.2.this = cancellableFlowImpl$collect$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return CancellableFlowImpl.collect.2.this.emit(null, this);
                }
            };
        }
        Object object1 = cancellableFlowImpl$collect$2$emit$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(cancellableFlowImpl$collect$2$emit$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                Q0.ensureActive(cancellableFlowImpl$collect$2$emit$10.getContext());
                cancellableFlowImpl$collect$2$emit$10.label = 1;
                return this.b.emit(object0, cancellableFlowImpl$collect$2$emit$10) == object2 ? object2 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

