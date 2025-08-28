package kotlinx.coroutines.flow;

import U7.r;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

public final class FlowKt__ErrorsKt.retryWhen..inlined.unsafeFlow.1 implements h {
    public final h b;
    public final r c;

    public FlowKt__ErrorsKt.retryWhen..inlined.unsafeFlow.1(h h0, r r0) {
        this.b = h0;
        this.c = r0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        Throwable throwable0;
        FlowKt__ErrorsKt.retryWhen..inlined.unsafeFlow.1 flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$11;
        i i1;
        int v2;
        FlowKt__ErrorsKt.retryWhen..inlined.unsafeFlow.1 flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$10;
        long v1;
        kotlinx.coroutines.flow.FlowKt__ErrorsKt.retryWhen..inlined.unsafeFlow.1.1 flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__ErrorsKt.retryWhen..inlined.unsafeFlow.1.1) {
            flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10 = (kotlinx.coroutines.flow.FlowKt__ErrorsKt.retryWhen..inlined.unsafeFlow.1.1)d0;
            int v = flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10 = new ContinuationImpl(d0) {
                    int I$0;
                    long J$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        FlowKt__ErrorsKt.retryWhen..inlined.unsafeFlow.1.this = flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__ErrorsKt.retryWhen..inlined.unsafeFlow.1.this.collect(null, this);
                    }
                };
            }
            else {
                flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10 = new ContinuationImpl(d0) {
                int I$0;
                long J$0;
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    FlowKt__ErrorsKt.retryWhen..inlined.unsafeFlow.1.this = flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__ErrorsKt.retryWhen..inlined.unsafeFlow.1.this.collect(null, this);
                }
            };
        }
        Object object0 = flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                v1 = 0L;
                flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$10 = this;
                goto label_35;
            }
            case 1: {
                v2 = flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10.I$0;
                v1 = flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10.J$0;
                i1 = (i)flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10.L$1;
                flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$11 = (FlowKt__ErrorsKt.retryWhen..inlined.unsafeFlow.1)flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10.L$0;
                kotlin.r.throwOnFailure(object0);
                goto label_48;
            }
            case 2: {
                v1 = flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10.J$0;
                throwable0 = (Throwable)flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10.L$2;
                i1 = (i)flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10.L$1;
                flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$11 = (FlowKt__ErrorsKt.retryWhen..inlined.unsafeFlow.1)flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10.L$0;
                kotlin.r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(((Boolean)object0).booleanValue()) {
            ++v1;
            v2 = 1;
            do {
                flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$10 = flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$11;
                if(v2 == 0) {
                    return L.INSTANCE;
                }
                i0 = i1;
            label_35:
                flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10.L$0 = flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$10;
                flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10.L$1 = i0;
                flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10.L$2 = null;
                flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10.J$0 = v1;
                flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10.I$0 = 0;
                flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10.label = 1;
                Object object2 = j.catchImpl(flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$10.b, i0, flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10);
                if(object2 == object1) {
                    return object1;
                }
                i1 = i0;
                v2 = 0;
                flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$11 = flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$10;
                object0 = object2;
            label_48:
            }
            while(((Throwable)object0) == null);
            flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10.L$0 = flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$11;
            flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10.L$1 = i1;
            flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10.L$2 = (Throwable)object0;
            flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10.J$0 = v1;
            flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10.label = 2;
            Object object3 = flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$11.c.invoke(i1, ((Throwable)object0), O7.a.boxLong(v1), flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$10);
            if(object3 == object1) {
                return object1;
            }
            Throwable throwable1 = (Throwable)object0;
            object0 = object3;
            throwable0 = throwable1;
        }
        throw throwable0;
    }
}

