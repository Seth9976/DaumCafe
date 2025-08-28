package kotlinx.coroutines.flow;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.internal.SafeCollector;

public final class FlowKt__EmittersKt.onStart..inlined.unsafeFlow.1 implements h {
    public final p b;
    public final h c;

    public FlowKt__EmittersKt.onStart..inlined.unsafeFlow.1(p p0, h h0) {
        this.b = p0;
        this.c = h0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        i i1;
        FlowKt__EmittersKt.onStart..inlined.unsafeFlow.1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$10;
        SafeCollector safeCollector1;
        Throwable throwable1;
        kotlinx.coroutines.flow.FlowKt__EmittersKt.onStart..inlined.unsafeFlow.1.1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__EmittersKt.onStart..inlined.unsafeFlow.1.1) {
            flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$10 = (kotlinx.coroutines.flow.FlowKt__EmittersKt.onStart..inlined.unsafeFlow.1.1)d0;
            int v = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        FlowKt__EmittersKt.onStart..inlined.unsafeFlow.1.this = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__EmittersKt.onStart..inlined.unsafeFlow.1.this.collect(null, this);
                    }
                };
            }
            else {
                flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    FlowKt__EmittersKt.onStart..inlined.unsafeFlow.1.this = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__EmittersKt.onStart..inlined.unsafeFlow.1.this.collect(null, this);
                }
            };
        }
        Object object0 = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                SafeCollector safeCollector0 = new SafeCollector(i0, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$10.getContext());
                try {
                    flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$10.L$0 = this;
                    flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$10.L$1 = i0;
                    flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$10.L$2 = safeCollector0;
                    flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$10.label = 1;
                    if(this.b.invoke(safeCollector0, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$10) == object1) {
                        return object1;
                    }
                }
                catch(Throwable throwable0) {
                    throwable1 = throwable0;
                    safeCollector1 = safeCollector0;
                    safeCollector1.releaseIntercepted();
                    throw throwable1;
                }
                flowKt__EmittersKt$onStart$$inlined$unsafeFlow$10 = this;
                i1 = i0;
                safeCollector1 = safeCollector0;
                break;
            }
            case 1: {
                safeCollector1 = (SafeCollector)flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$10.L$2;
                i1 = (i)flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$10.L$1;
                flowKt__EmittersKt$onStart$$inlined$unsafeFlow$10 = (FlowKt__EmittersKt.onStart..inlined.unsafeFlow.1)flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable1) {
                }
                safeCollector1.releaseIntercepted();
                throw throwable1;
            }
            case 2: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        safeCollector1.releaseIntercepted();
        flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$10.L$0 = null;
        flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$10.L$1 = null;
        flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$10.L$2 = null;
        flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$10.label = 2;
        return flowKt__EmittersKt$onStart$$inlined$unsafeFlow$10.c.collect(i1, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$10) == object1 ? object1 : L.INSTANCE;
    }
}

