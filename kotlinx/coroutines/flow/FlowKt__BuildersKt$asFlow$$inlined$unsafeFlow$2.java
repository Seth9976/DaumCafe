package kotlinx.coroutines.flow;

import U7.l;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public final class FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.2 implements h {
    public final l b;

    public FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.2(l l0) {
        this.b = l0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        kotlinx.coroutines.flow.FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.2.1 flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.2.1) {
            flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2$10 = (kotlinx.coroutines.flow.FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.2.1)d0;
            int v = flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.2.this = flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.2.this.collect(null, this);
                    }
                };
            }
            else {
                flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.2.this = flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.2.this.collect(null, this);
                }
            };
        }
        Object object0 = flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2$10.L$0 = i0;
                flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2$10.label = 1;
                object0 = this.b.invoke(flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                i0 = (i)flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2$10.L$0 = null;
        flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2$10.label = 2;
        return i0.emit(object0, flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2$10) == object1 ? object1 : L.INSTANCE;
    }
}

