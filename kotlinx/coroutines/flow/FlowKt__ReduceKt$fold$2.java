package kotlinx.coroutines.flow;

import U7.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;

public final class FlowKt__ReduceKt.fold.2 implements i {
    public final Ref.ObjectRef b;
    public final q c;

    public FlowKt__ReduceKt.fold.2(Ref.ObjectRef ref$ObjectRef0, q q0) {
        this.b = ref$ObjectRef0;
        this.c = q0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        Ref.ObjectRef ref$ObjectRef1;
        kotlinx.coroutines.flow.FlowKt__ReduceKt.fold.2.emit.1 flowKt__ReduceKt$fold$2$emit$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt.fold.2.emit.1) {
            flowKt__ReduceKt$fold$2$emit$10 = (kotlinx.coroutines.flow.FlowKt__ReduceKt.fold.2.emit.1)d0;
            int v = flowKt__ReduceKt$fold$2$emit$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__ReduceKt$fold$2$emit$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        FlowKt__ReduceKt.fold.2.this = flowKt__ReduceKt$fold$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__ReduceKt.fold.2.this.emit(null, this);
                    }
                };
            }
            else {
                flowKt__ReduceKt$fold$2$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__ReduceKt$fold$2$emit$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    FlowKt__ReduceKt.fold.2.this = flowKt__ReduceKt$fold$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__ReduceKt.fold.2.this.emit(null, this);
                }
            };
        }
        Object object1 = flowKt__ReduceKt$fold$2$emit$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__ReduceKt$fold$2$emit$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                Ref.ObjectRef ref$ObjectRef0 = this.b;
                flowKt__ReduceKt$fold$2$emit$10.L$0 = ref$ObjectRef0;
                flowKt__ReduceKt$fold$2$emit$10.label = 1;
                Object object3 = this.c.invoke(ref$ObjectRef0.element, object0, flowKt__ReduceKt$fold$2$emit$10);
                if(object3 == object2) {
                    return object2;
                }
                object1 = object3;
                ref$ObjectRef1 = ref$ObjectRef0;
                break;
            }
            case 1: {
                ref$ObjectRef1 = (Ref.ObjectRef)flowKt__ReduceKt$fold$2$emit$10.L$0;
                r.throwOnFailure(object1);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        ref$ObjectRef1.element = object1;
        return L.INSTANCE;
    }

    public final Object emit$$forInline(Object object0, d d0) {
        new kotlinx.coroutines.flow.FlowKt__ReduceKt.fold.2.emit.1(this, d0);
        this.b.element = this.c.invoke(this.b.element, object0, d0);
        return L.INSTANCE;
    }
}

