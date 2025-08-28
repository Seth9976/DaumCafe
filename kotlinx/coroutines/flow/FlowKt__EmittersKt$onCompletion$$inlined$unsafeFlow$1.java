package kotlinx.coroutines.flow;

import U7.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.internal.SafeCollector;

public final class FlowKt__EmittersKt.onCompletion..inlined.unsafeFlow.1 implements h {
    public final h b;
    public final q c;

    public FlowKt__EmittersKt.onCompletion..inlined.unsafeFlow.1(h h0, q q0) {
        this.b = h0;
        this.c = q0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        SafeCollector safeCollector1;
        Throwable throwable2;
        FlowKt__EmittersKt.onCompletion..inlined.unsafeFlow.1 flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$10;
        kotlinx.coroutines.flow.FlowKt__EmittersKt.onCompletion..inlined.unsafeFlow.1.1 flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__EmittersKt.onCompletion..inlined.unsafeFlow.1.1) {
            flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10 = (kotlinx.coroutines.flow.FlowKt__EmittersKt.onCompletion..inlined.unsafeFlow.1.1)d0;
            int v = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        FlowKt__EmittersKt.onCompletion..inlined.unsafeFlow.1.this = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__EmittersKt.onCompletion..inlined.unsafeFlow.1.this.collect(null, this);
                    }
                };
            }
            else {
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    FlowKt__EmittersKt.onCompletion..inlined.unsafeFlow.1.this = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__EmittersKt.onCompletion..inlined.unsafeFlow.1.this.collect(null, this);
                }
            };
        }
        Object object0 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10.L$0 = this;
                    flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10.L$1 = i0;
                    flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10.label = 1;
                    if(this.b.collect(i0, flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10) == object1) {
                        return object1;
                    }
                }
                catch(Throwable throwable0) {
                    flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$10 = this;
                    goto label_30;
                }
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$10 = this;
                goto label_36;
            }
            case 1: {
                i0 = (i)flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10.L$1;
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$10 = (FlowKt__EmittersKt.onCompletion..inlined.unsafeFlow.1)flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    goto label_36;
                }
                catch(Throwable throwable0) {
                }
            label_30:
                h0 h00 = new h0(throwable0);
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10.L$0 = throwable0;
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10.L$1 = null;
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10.label = 2;
                if(FlowKt__EmittersKt.access$invokeSafely$FlowKt__EmittersKt(h00, flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$10.c, throwable0, flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10) != object1) {
                    throw throwable0;
                }
                return object1;
            label_36:
                SafeCollector safeCollector0 = new SafeCollector(i0, flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10.getContext());
                try {
                    flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10.L$0 = safeCollector0;
                    flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10.L$1 = null;
                    flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10.label = 3;
                    if(flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$10.c.invoke(safeCollector0, null, flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10) == object1) {
                        return object1;
                    }
                }
                catch(Throwable throwable1) {
                    throwable2 = throwable1;
                    safeCollector1 = safeCollector0;
                    safeCollector1.releaseIntercepted();
                    throw throwable2;
                }
                safeCollector1 = safeCollector0;
                break;
            }
            case 2: {
                throwable0 = (Throwable)flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10.L$0;
                r.throwOnFailure(object0);
                throw throwable0;
            }
            case 3: {
                safeCollector1 = (SafeCollector)flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable2) {
                }
                safeCollector1.releaseIntercepted();
                throw throwable2;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        safeCollector1.releaseIntercepted();
        return L.INSTANCE;
    }
}

