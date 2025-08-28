package kotlinx.coroutines.flow;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public final class FlowKt__TransformKt.mapNotNull..inlined.unsafeTransform.1.2 implements i {
    public final i b;
    public final p c;

    public FlowKt__TransformKt.mapNotNull..inlined.unsafeTransform.1.2(i i0, p p0) {
        this.b = i0;
        this.c = p0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        i i1;
        kotlinx.coroutines.flow.FlowKt__TransformKt.mapNotNull..inlined.unsafeTransform.1.2.1 flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__TransformKt.mapNotNull..inlined.unsafeTransform.1.2.1) {
            flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2$10 = (kotlinx.coroutines.flow.FlowKt__TransformKt.mapNotNull..inlined.unsafeTransform.1.2.1)d0;
            int v = flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        FlowKt__TransformKt.mapNotNull..inlined.unsafeTransform.1.2.this = flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__TransformKt.mapNotNull..inlined.unsafeTransform.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    FlowKt__TransformKt.mapNotNull..inlined.unsafeTransform.1.2.this = flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__TransformKt.mapNotNull..inlined.unsafeTransform.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                i i0 = this.b;
                flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2$10.L$0 = i0;
                flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2$10.label = 1;
                Object object3 = this.c.invoke(object0, flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2$10);
                if(object3 == object2) {
                    return object2;
                }
                object1 = object3;
                i1 = i0;
                break;
            }
            case 1: {
                i1 = (i)flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2$10.L$0;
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
        if(object1 != null) {
            flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2$10.L$0 = null;
            flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2$10.label = 2;
            if(i1.emit(object1, flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2$10) == object2) {
                return object2;
            }
        }
        return L.INSTANCE;
    }

    public final Object emit$$forInline(Object object0, d d0) {
        new kotlinx.coroutines.flow.FlowKt__TransformKt.mapNotNull..inlined.unsafeTransform.1.2.1(this, d0);
        Object object1 = this.c.invoke(object0, d0);
        if(object1 != null) {
            this.b.emit(object1, d0);
        }
        return L.INSTANCE;
    }
}

