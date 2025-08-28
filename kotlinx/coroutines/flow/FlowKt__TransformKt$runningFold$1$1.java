package kotlinx.coroutines.flow;

import U7.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;

public final class FlowKt__TransformKt.runningFold.1.1 implements i {
    public final Ref.ObjectRef b;
    public final q c;
    public final i d;

    public FlowKt__TransformKt.runningFold.1.1(Ref.ObjectRef ref$ObjectRef0, q q0, i i0) {
        super();
        this.b = ref$ObjectRef0;
        this.c = q0;
        this.d = i0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        Ref.ObjectRef ref$ObjectRef1;
        FlowKt__TransformKt.runningFold.1.1 flowKt__TransformKt$runningFold$1$10;
        kotlinx.coroutines.flow.FlowKt__TransformKt.runningFold.1.1.emit.1 flowKt__TransformKt$runningFold$1$1$emit$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__TransformKt.runningFold.1.1.emit.1) {
            flowKt__TransformKt$runningFold$1$1$emit$10 = (kotlinx.coroutines.flow.FlowKt__TransformKt.runningFold.1.1.emit.1)d0;
            int v = flowKt__TransformKt$runningFold$1$1$emit$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__TransformKt$runningFold$1$1$emit$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        FlowKt__TransformKt.runningFold.1.1.this = flowKt__TransformKt$runningFold$1$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__TransformKt.runningFold.1.1.this.emit(null, this);
                    }
                };
            }
            else {
                flowKt__TransformKt$runningFold$1$1$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__TransformKt$runningFold$1$1$emit$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    FlowKt__TransformKt.runningFold.1.1.this = flowKt__TransformKt$runningFold$1$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__TransformKt.runningFold.1.1.this.emit(null, this);
                }
            };
        }
        Object object1 = flowKt__TransformKt$runningFold$1$1$emit$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__TransformKt$runningFold$1$1$emit$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                Ref.ObjectRef ref$ObjectRef0 = this.b;
                flowKt__TransformKt$runningFold$1$1$emit$10.L$0 = this;
                flowKt__TransformKt$runningFold$1$1$emit$10.L$1 = ref$ObjectRef0;
                flowKt__TransformKt$runningFold$1$1$emit$10.label = 1;
                Object object3 = this.c.invoke(ref$ObjectRef0.element, object0, flowKt__TransformKt$runningFold$1$1$emit$10);
                if(object3 == object2) {
                    return object2;
                }
                flowKt__TransformKt$runningFold$1$10 = this;
                object1 = object3;
                ref$ObjectRef1 = ref$ObjectRef0;
                break;
            }
            case 1: {
                ref$ObjectRef1 = (Ref.ObjectRef)flowKt__TransformKt$runningFold$1$1$emit$10.L$1;
                flowKt__TransformKt$runningFold$1$10 = (FlowKt__TransformKt.runningFold.1.1)flowKt__TransformKt$runningFold$1$1$emit$10.L$0;
                r.throwOnFailure(object1);
                break;
            }
            case 2: {
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        ref$ObjectRef1.element = object1;
        flowKt__TransformKt$runningFold$1$1$emit$10.L$0 = null;
        flowKt__TransformKt$runningFold$1$1$emit$10.L$1 = null;
        flowKt__TransformKt$runningFold$1$1$emit$10.label = 2;
        return flowKt__TransformKt$runningFold$1$10.d.emit(flowKt__TransformKt$runningFold$1$10.b.element, flowKt__TransformKt$runningFold$1$1$emit$10) == object2 ? object2 : L.INSTANCE;
    }
}

