package kotlinx.coroutines.flow;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public final class FlowKt__MergeKt.flattenConcat.1.1 implements i {
    public final i b;

    public FlowKt__MergeKt.flattenConcat.1.1(i i0) {
        super();
        this.b = i0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((h)object0), d0);
    }

    public final Object emit(h h0, d d0) {
        kotlinx.coroutines.flow.FlowKt__MergeKt.flattenConcat.1.1.emit.1 flowKt__MergeKt$flattenConcat$1$1$emit$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__MergeKt.flattenConcat.1.1.emit.1) {
            flowKt__MergeKt$flattenConcat$1$1$emit$10 = (kotlinx.coroutines.flow.FlowKt__MergeKt.flattenConcat.1.1.emit.1)d0;
            int v = flowKt__MergeKt$flattenConcat$1$1$emit$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__MergeKt$flattenConcat$1$1$emit$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        FlowKt__MergeKt.flattenConcat.1.1.this = flowKt__MergeKt$flattenConcat$1$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__MergeKt.flattenConcat.1.1.this.emit(null, this);
                    }
                };
            }
            else {
                flowKt__MergeKt$flattenConcat$1$1$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__MergeKt$flattenConcat$1$1$emit$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    FlowKt__MergeKt.flattenConcat.1.1.this = flowKt__MergeKt$flattenConcat$1$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__MergeKt.flattenConcat.1.1.this.emit(null, this);
                }
            };
        }
        Object object0 = flowKt__MergeKt$flattenConcat$1$1$emit$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__MergeKt$flattenConcat$1$1$emit$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                flowKt__MergeKt$flattenConcat$1$1$emit$10.label = 1;
                return j.emitAll(this.b, h0, flowKt__MergeKt$flattenConcat$1$1$emit$10) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

