package kotlinx.coroutines.flow;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;

public final class FlowKt__TransformKt.filterIsInstance..inlined.filter.1.2 implements i {
    public final i b;

    public FlowKt__TransformKt.filterIsInstance..inlined.filter.1.2(i i0) {
        this.b = i0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        kotlinx.coroutines.flow.FlowKt__TransformKt.filterIsInstance..inlined.filter.1.2.1 flowKt__TransformKt$filterIsInstance$$inlined$filter$1$2$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__TransformKt.filterIsInstance..inlined.filter.1.2.1) {
            flowKt__TransformKt$filterIsInstance$$inlined$filter$1$2$10 = (kotlinx.coroutines.flow.FlowKt__TransformKt.filterIsInstance..inlined.filter.1.2.1)d0;
            int v = flowKt__TransformKt$filterIsInstance$$inlined$filter$1$2$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__TransformKt$filterIsInstance$$inlined$filter$1$2$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        FlowKt__TransformKt.filterIsInstance..inlined.filter.1.2.this = flowKt__TransformKt$filterIsInstance$$inlined$filter$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__TransformKt.filterIsInstance..inlined.filter.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                flowKt__TransformKt$filterIsInstance$$inlined$filter$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__TransformKt$filterIsInstance$$inlined$filter$1$2$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    FlowKt__TransformKt.filterIsInstance..inlined.filter.1.2.this = flowKt__TransformKt$filterIsInstance$$inlined$filter$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__TransformKt.filterIsInstance..inlined.filter.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = flowKt__TransformKt$filterIsInstance$$inlined$filter$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__TransformKt$filterIsInstance$$inlined$filter$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                A.reifiedOperationMarker(3, "R");
                if(object0 != null) {
                    flowKt__TransformKt$filterIsInstance$$inlined$filter$1$2$10.label = 1;
                    if(this.b.emit(object0, flowKt__TransformKt$filterIsInstance$$inlined$filter$1$2$10) == object2) {
                        return object2;
                    }
                }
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

    public final Object emit$$forInline(Object object0, d d0) {
        new kotlinx.coroutines.flow.FlowKt__TransformKt.filterIsInstance..inlined.filter.1.2.1(this, d0);
        A.reifiedOperationMarker(3, "R");
        if(object0 != null) {
            this.b.emit(object0, d0);
        }
        return L.INSTANCE;
    }
}

