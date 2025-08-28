package kotlinx.coroutines.flow;

import U7.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public final class FlowKt__ErrorsKt.catch..inlined.unsafeFlow.1 implements h {
    public final h b;
    public final q c;

    public FlowKt__ErrorsKt.catch..inlined.unsafeFlow.1(h h0, q q0) {
        this.b = h0;
        this.c = q0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        FlowKt__ErrorsKt.catch..inlined.unsafeFlow.1 flowKt__ErrorsKt$catch$$inlined$unsafeFlow$10;
        kotlinx.coroutines.flow.FlowKt__ErrorsKt.catch..inlined.unsafeFlow.1.1 flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__ErrorsKt.catch..inlined.unsafeFlow.1.1) {
            flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$10 = (kotlinx.coroutines.flow.FlowKt__ErrorsKt.catch..inlined.unsafeFlow.1.1)d0;
            int v = flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        FlowKt__ErrorsKt.catch..inlined.unsafeFlow.1.this = flowKt__ErrorsKt$catch$$inlined$unsafeFlow$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__ErrorsKt.catch..inlined.unsafeFlow.1.this.collect(null, this);
                    }
                };
            }
            else {
                flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    FlowKt__ErrorsKt.catch..inlined.unsafeFlow.1.this = flowKt__ErrorsKt$catch$$inlined$unsafeFlow$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__ErrorsKt.catch..inlined.unsafeFlow.1.this.collect(null, this);
                }
            };
        }
        Object object0 = flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$10.L$0 = this;
                flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$10.L$1 = i0;
                flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$10.label = 1;
                object0 = j.catchImpl(this.b, i0, flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$10);
                if(object0 == object1) {
                    return object1;
                }
                flowKt__ErrorsKt$catch$$inlined$unsafeFlow$10 = this;
                break;
            }
            case 1: {
                i0 = (i)flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$10.L$1;
                flowKt__ErrorsKt$catch$$inlined$unsafeFlow$10 = (FlowKt__ErrorsKt.catch..inlined.unsafeFlow.1)flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$10.L$0;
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
        if(((Throwable)object0) != null) {
            flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$10.L$0 = null;
            flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$10.L$1 = null;
            flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$10.label = 2;
            if(flowKt__ErrorsKt$catch$$inlined$unsafeFlow$10.c.invoke(i0, ((Throwable)object0), flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$10) == object1) {
                return object1;
            }
        }
        return L.INSTANCE;
    }
}

