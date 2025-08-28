package kotlinx.coroutines.flow;

import Z7.q;
import java.util.Iterator;
import kotlin.L;
import kotlin.collections.A0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public final class FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.9 implements h {
    public final q b;

    public FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.9(q q0) {
        this.b = q0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        Iterator iterator0;
        i i1;
        kotlinx.coroutines.flow.FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.9.1 flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.9.1) {
            flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9$10 = (kotlinx.coroutines.flow.FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.9.1)d0;
            int v = flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.9.this = flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$90;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.9.this.collect(null, this);
                    }
                };
            }
            else {
                flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.9.this = flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$90;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.9.this.collect(null, this);
                }
            };
        }
        Object object0 = flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                i1 = i0;
                iterator0 = this.b.iterator();
                break;
            }
            case 1: {
                iterator0 = (Iterator)flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9$10.L$1;
                i i2 = (i)flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9$10.L$0;
                r.throwOnFailure(object0);
                i1 = i2;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(iterator0.hasNext()) {
            Integer integer0 = O7.a.boxInt(((A0)iterator0).nextInt());
            flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9$10.L$0 = i1;
            flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9$10.L$1 = iterator0;
            flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9$10.label = 1;
            if(i1.emit(integer0, flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9$10) == object1) {
                return object1;
            }
            if(false) {
                break;
            }
        }
        return L.INSTANCE;
    }
}

