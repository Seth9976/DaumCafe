package kotlinx.coroutines.flow;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public final class FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.8 implements h {
    public final long[] b;

    public FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.8(long[] arr_v) {
        this.b = arr_v;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        long[] arr_v;
        int v2;
        int v1;
        i i1;
        kotlinx.coroutines.flow.FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.8.1 flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.8.1) {
            flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$10 = (kotlinx.coroutines.flow.FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.8.1)d0;
            int v = flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$10 = new ContinuationImpl(d0) {
                    int I$0;
                    int I$1;
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.8.this = flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$80;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.8.this.collect(null, this);
                    }
                };
            }
            else {
                flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$10 = new ContinuationImpl(d0) {
                int I$0;
                int I$1;
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.8.this = flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$80;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.8.this.collect(null, this);
                }
            };
        }
        Object object0 = flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                i1 = i0;
                v1 = this.b.length;
                v2 = 0;
                arr_v = this.b;
                goto label_26;
            }
            case 1: {
                v1 = flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$10.I$1;
                v2 = flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$10.I$0;
                arr_v = (long[])flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$10.L$1;
                i i2 = (i)flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$10.L$0;
                r.throwOnFailure(object0);
                i1 = i2;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(true) {
            ++v2;
        label_26:
            if(v2 >= v1) {
                break;
            }
            flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$10.L$0 = i1;
            flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$10.L$1 = arr_v;
            flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$10.I$0 = v2;
            flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$10.I$1 = v1;
            flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$10.label = 1;
            if(i1.emit(O7.a.boxLong(arr_v[v2]), flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$10) != object1) {
                continue;
            }
            return object1;
        }
        return L.INSTANCE;
    }
}

