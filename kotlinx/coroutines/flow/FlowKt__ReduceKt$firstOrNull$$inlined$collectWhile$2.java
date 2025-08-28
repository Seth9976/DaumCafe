package kotlinx.coroutines.flow;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.flow.internal.AbortFlowException;

public final class FlowKt__ReduceKt.firstOrNull..inlined.collectWhile.2 implements i {
    public final p b;
    public final Ref.ObjectRef c;

    public FlowKt__ReduceKt.firstOrNull..inlined.collectWhile.2(p p0, Ref.ObjectRef ref$ObjectRef0) {
        this.b = p0;
        this.c = ref$ObjectRef0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        FlowKt__ReduceKt.firstOrNull..inlined.collectWhile.2 flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$20;
        kotlinx.coroutines.flow.FlowKt__ReduceKt.firstOrNull..inlined.collectWhile.2.1 flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt.firstOrNull..inlined.collectWhile.2.1) {
            flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$10 = (kotlinx.coroutines.flow.FlowKt__ReduceKt.firstOrNull..inlined.collectWhile.2.1)d0;
            int v = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        FlowKt__ReduceKt.firstOrNull..inlined.collectWhile.2.this = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__ReduceKt.firstOrNull..inlined.collectWhile.2.this.emit(null, this);
                    }
                };
            }
            else {
                flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    FlowKt__ReduceKt.firstOrNull..inlined.collectWhile.2.this = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__ReduceKt.firstOrNull..inlined.collectWhile.2.this.emit(null, this);
                }
            };
        }
        Object object1 = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$10.L$0 = this;
                flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$10.L$1 = object0;
                flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$10.label = 1;
                object1 = this.b.invoke(object0, flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$10);
                if(object1 == object2) {
                    return object2;
                }
                flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$20 = this;
                break;
            }
            case 1: {
                object0 = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$10.L$1;
                flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$20 = (FlowKt__ReduceKt.firstOrNull..inlined.collectWhile.2)flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$10.L$0;
                r.throwOnFailure(object1);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(!((Boolean)object1).booleanValue()) {
            return L.INSTANCE;
        }
        flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$20.c.element = object0;
        throw new AbortFlowException(flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$20);
    }
}

