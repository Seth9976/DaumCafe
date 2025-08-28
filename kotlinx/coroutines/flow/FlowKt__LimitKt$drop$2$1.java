package kotlinx.coroutines.flow;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.r;

public final class FlowKt__LimitKt.drop.2.1 implements i {
    public final Ref.IntRef b;
    public final int c;
    public final i d;

    public FlowKt__LimitKt.drop.2.1(Ref.IntRef ref$IntRef0, int v, i i0) {
        super();
        this.b = ref$IntRef0;
        this.c = v;
        this.d = i0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        kotlinx.coroutines.flow.FlowKt__LimitKt.drop.2.1.emit.1 flowKt__LimitKt$drop$2$1$emit$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt.drop.2.1.emit.1) {
            flowKt__LimitKt$drop$2$1$emit$10 = (kotlinx.coroutines.flow.FlowKt__LimitKt.drop.2.1.emit.1)d0;
            int v = flowKt__LimitKt$drop$2$1$emit$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__LimitKt$drop$2$1$emit$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        FlowKt__LimitKt.drop.2.1.this = flowKt__LimitKt$drop$2$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__LimitKt.drop.2.1.this.emit(null, this);
                    }
                };
            }
            else {
                flowKt__LimitKt$drop$2$1$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__LimitKt$drop$2$1$emit$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    FlowKt__LimitKt.drop.2.1.this = flowKt__LimitKt$drop$2$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__LimitKt.drop.2.1.this.emit(null, this);
                }
            };
        }
        Object object1 = flowKt__LimitKt$drop$2$1$emit$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__LimitKt$drop$2$1$emit$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                Ref.IntRef ref$IntRef0 = this.b;
                int v1 = ref$IntRef0.element;
                if(v1 >= this.c) {
                    flowKt__LimitKt$drop$2$1$emit$10.label = 1;
                    return this.d.emit(object0, flowKt__LimitKt$drop$2$1$emit$10) == object2 ? object2 : L.INSTANCE;
                }
                ref$IntRef0.element = v1 + 1;
                return L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

