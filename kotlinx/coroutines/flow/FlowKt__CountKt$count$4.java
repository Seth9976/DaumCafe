package kotlinx.coroutines.flow;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.r;

public final class FlowKt__CountKt.count.4 implements i {
    public final p b;
    public final Ref.IntRef c;

    public FlowKt__CountKt.count.4(p p0, Ref.IntRef ref$IntRef0) {
        super();
        this.b = p0;
        this.c = ref$IntRef0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        FlowKt__CountKt.count.4 flowKt__CountKt$count$40;
        kotlinx.coroutines.flow.FlowKt__CountKt.count.4.emit.1 flowKt__CountKt$count$4$emit$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__CountKt.count.4.emit.1) {
            flowKt__CountKt$count$4$emit$10 = (kotlinx.coroutines.flow.FlowKt__CountKt.count.4.emit.1)d0;
            int v = flowKt__CountKt$count$4$emit$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__CountKt$count$4$emit$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        FlowKt__CountKt.count.4.this = flowKt__CountKt$count$40;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__CountKt.count.4.this.emit(null, this);
                    }
                };
            }
            else {
                flowKt__CountKt$count$4$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__CountKt$count$4$emit$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    FlowKt__CountKt.count.4.this = flowKt__CountKt$count$40;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__CountKt.count.4.this.emit(null, this);
                }
            };
        }
        Object object1 = flowKt__CountKt$count$4$emit$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__CountKt$count$4$emit$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                flowKt__CountKt$count$4$emit$10.L$0 = this;
                flowKt__CountKt$count$4$emit$10.label = 1;
                object1 = this.b.invoke(object0, flowKt__CountKt$count$4$emit$10);
                if(object1 == object2) {
                    return object2;
                }
                flowKt__CountKt$count$40 = this;
                break;
            }
            case 1: {
                flowKt__CountKt$count$40 = (FlowKt__CountKt.count.4)flowKt__CountKt$count$4$emit$10.L$0;
                r.throwOnFailure(object1);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(((Boolean)object1).booleanValue()) {
            ++flowKt__CountKt$count$40.c.element;
        }
        return L.INSTANCE;
    }
}

