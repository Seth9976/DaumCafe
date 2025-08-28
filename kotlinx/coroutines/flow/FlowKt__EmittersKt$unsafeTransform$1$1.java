package kotlinx.coroutines.flow;

import U7.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public final class FlowKt__EmittersKt.unsafeTransform.1.1 implements i {
    public final q b;
    public final i c;

    public FlowKt__EmittersKt.unsafeTransform.1.1(q q0, i i0) {
        this.b = q0;
        this.c = i0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        kotlinx.coroutines.flow.FlowKt__EmittersKt.unsafeTransform.1.1.emit.1 flowKt__EmittersKt$unsafeTransform$1$1$emit$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__EmittersKt.unsafeTransform.1.1.emit.1) {
            flowKt__EmittersKt$unsafeTransform$1$1$emit$10 = (kotlinx.coroutines.flow.FlowKt__EmittersKt.unsafeTransform.1.1.emit.1)d0;
            int v = flowKt__EmittersKt$unsafeTransform$1$1$emit$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__EmittersKt$unsafeTransform$1$1$emit$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        FlowKt__EmittersKt.unsafeTransform.1.1.this = flowKt__EmittersKt$unsafeTransform$1$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__EmittersKt.unsafeTransform.1.1.this.emit(null, this);
                    }
                };
            }
            else {
                flowKt__EmittersKt$unsafeTransform$1$1$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__EmittersKt$unsafeTransform$1$1$emit$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    FlowKt__EmittersKt.unsafeTransform.1.1.this = flowKt__EmittersKt$unsafeTransform$1$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__EmittersKt.unsafeTransform.1.1.this.emit(null, this);
                }
            };
        }
        Object object1 = flowKt__EmittersKt$unsafeTransform$1$1$emit$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__EmittersKt$unsafeTransform$1$1$emit$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                flowKt__EmittersKt$unsafeTransform$1$1$emit$10.label = 1;
                return this.b.invoke(this.c, object0, flowKt__EmittersKt$unsafeTransform$1$1$emit$10) == object2 ? object2 : L.INSTANCE;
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
        new kotlinx.coroutines.flow.FlowKt__EmittersKt.unsafeTransform.1.1.emit.1(this, d0);
        this.b.invoke(this.c, object0, d0);
        return L.INSTANCE;
    }
}

