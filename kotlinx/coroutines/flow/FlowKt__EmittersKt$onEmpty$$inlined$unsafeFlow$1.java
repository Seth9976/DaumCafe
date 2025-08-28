package kotlinx.coroutines.flow;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.r;
import kotlinx.coroutines.flow.internal.SafeCollector;

public final class FlowKt__EmittersKt.onEmpty..inlined.unsafeFlow.1 implements h {
    public final h b;
    public final p c;

    public FlowKt__EmittersKt.onEmpty..inlined.unsafeFlow.1(h h0, p p0) {
        this.b = h0;
        this.c = p0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        SafeCollector safeCollector0;
        Ref.BooleanRef ref$BooleanRef1;
        i i1;
        FlowKt__EmittersKt.onEmpty..inlined.unsafeFlow.1 flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$10;
        kotlinx.coroutines.flow.FlowKt__EmittersKt.onEmpty..inlined.unsafeFlow.1.1 flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__EmittersKt.onEmpty..inlined.unsafeFlow.1.1) {
            flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$10 = (kotlinx.coroutines.flow.FlowKt__EmittersKt.onEmpty..inlined.unsafeFlow.1.1)d0;
            int v = flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        FlowKt__EmittersKt.onEmpty..inlined.unsafeFlow.1.this = flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__EmittersKt.onEmpty..inlined.unsafeFlow.1.this.collect(null, this);
                    }
                };
            }
            else {
                flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    FlowKt__EmittersKt.onEmpty..inlined.unsafeFlow.1.this = flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__EmittersKt.onEmpty..inlined.unsafeFlow.1.this.collect(null, this);
                }
            };
        }
        Object object0 = flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.BooleanRef ref$BooleanRef0 = new Ref.BooleanRef();
                ref$BooleanRef0.element = true;
                FlowKt__EmittersKt.onEmpty.1.1 flowKt__EmittersKt$onEmpty$1$10 = new FlowKt__EmittersKt.onEmpty.1.1(ref$BooleanRef0, i0);
                flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$10.L$0 = this;
                flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$10.L$1 = i0;
                flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$10.L$2 = ref$BooleanRef0;
                flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$10.label = 1;
                if(this.b.collect(flowKt__EmittersKt$onEmpty$1$10, flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$10) == object1) {
                    return object1;
                }
                flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$10 = this;
                i1 = i0;
                ref$BooleanRef1 = ref$BooleanRef0;
                goto label_31;
            }
            case 1: {
                ref$BooleanRef1 = (Ref.BooleanRef)flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$10.L$2;
                i1 = (i)flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$10.L$1;
                flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$10 = (FlowKt__EmittersKt.onEmpty..inlined.unsafeFlow.1)flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$10.L$0;
                r.throwOnFailure(object0);
            label_31:
                if(ref$BooleanRef1.element) {
                    safeCollector0 = new SafeCollector(i1, flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$10.getContext());
                    try {
                        flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$10.L$0 = safeCollector0;
                        flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$10.L$1 = null;
                        flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$10.L$2 = null;
                        flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$10.label = 2;
                        if(flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$10.c.invoke(safeCollector0, flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$10) == object1) {
                            return object1;
                        }
                    }
                    catch(Throwable throwable0) {
                        safeCollector0.releaseIntercepted();
                        throw throwable0;
                    }
                    safeCollector0.releaseIntercepted();
                    return L.INSTANCE;
                }
                break;
            }
            case 2: {
                safeCollector0 = (SafeCollector)flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$10.L$0;
                try {
                    r.throwOnFailure(object0);
                }
                catch(Throwable throwable0) {
                    safeCollector0.releaseIntercepted();
                    throw throwable0;
                }
                safeCollector0.releaseIntercepted();
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return L.INSTANCE;
    }
}

