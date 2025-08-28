package kotlinx.coroutines.flow;

import U7.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;

public final class FlowKt__TransformKt.runningFold..inlined.unsafeFlow.1 implements h {
    public final Object b;
    public final h c;
    public final q d;

    public FlowKt__TransformKt.runningFold..inlined.unsafeFlow.1(Object object0, h h0, q q0) {
        this.b = object0;
        this.c = h0;
        this.d = q0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        Ref.ObjectRef ref$ObjectRef1;
        i i1;
        FlowKt__TransformKt.runningFold..inlined.unsafeFlow.1 flowKt__TransformKt$runningFold$$inlined$unsafeFlow$10;
        kotlinx.coroutines.flow.FlowKt__TransformKt.runningFold..inlined.unsafeFlow.1.1 flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__TransformKt.runningFold..inlined.unsafeFlow.1.1) {
            flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$10 = (kotlinx.coroutines.flow.FlowKt__TransformKt.runningFold..inlined.unsafeFlow.1.1)d0;
            int v = flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        FlowKt__TransformKt.runningFold..inlined.unsafeFlow.1.this = flowKt__TransformKt$runningFold$$inlined$unsafeFlow$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__TransformKt.runningFold..inlined.unsafeFlow.1.this.collect(null, this);
                    }
                };
            }
            else {
                flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    FlowKt__TransformKt.runningFold..inlined.unsafeFlow.1.this = flowKt__TransformKt$runningFold$$inlined$unsafeFlow$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__TransformKt.runningFold..inlined.unsafeFlow.1.this.collect(null, this);
                }
            };
        }
        Object object0 = flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                ref$ObjectRef0.element = this.b;
                flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$10.L$0 = this;
                flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$10.L$1 = i0;
                flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$10.L$2 = ref$ObjectRef0;
                flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$10.label = 1;
                if(i0.emit(this.b, flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$10) == object1) {
                    return object1;
                }
                flowKt__TransformKt$runningFold$$inlined$unsafeFlow$10 = this;
                i1 = i0;
                ref$ObjectRef1 = ref$ObjectRef0;
                break;
            }
            case 1: {
                ref$ObjectRef1 = (Ref.ObjectRef)flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$10.L$2;
                i1 = (i)flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$10.L$1;
                flowKt__TransformKt$runningFold$$inlined$unsafeFlow$10 = (FlowKt__TransformKt.runningFold..inlined.unsafeFlow.1)flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$10.L$0;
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
        FlowKt__TransformKt.runningFold.1.1 flowKt__TransformKt$runningFold$1$10 = new FlowKt__TransformKt.runningFold.1.1(ref$ObjectRef1, flowKt__TransformKt$runningFold$$inlined$unsafeFlow$10.d, i1);
        flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$10.L$0 = null;
        flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$10.L$1 = null;
        flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$10.L$2 = null;
        flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$10.label = 2;
        return flowKt__TransformKt$runningFold$$inlined$unsafeFlow$10.c.collect(flowKt__TransformKt$runningFold$1$10, flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$10) == object1 ? object1 : L.INSTANCE;
    }
}

