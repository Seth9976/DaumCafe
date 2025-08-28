package kotlinx.coroutines.flow;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;

public final class FlowKt__ErrorsKt.catchImpl.2 implements i {
    public final i b;
    public final Ref.ObjectRef c;

    public FlowKt__ErrorsKt.catchImpl.2(i i0, Ref.ObjectRef ref$ObjectRef0) {
        super();
        this.b = i0;
        this.c = ref$ObjectRef0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        FlowKt__ErrorsKt.catchImpl.2 flowKt__ErrorsKt$catchImpl$20;
        kotlinx.coroutines.flow.FlowKt__ErrorsKt.catchImpl.2.emit.1 flowKt__ErrorsKt$catchImpl$2$emit$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__ErrorsKt.catchImpl.2.emit.1) {
            flowKt__ErrorsKt$catchImpl$2$emit$10 = (kotlinx.coroutines.flow.FlowKt__ErrorsKt.catchImpl.2.emit.1)d0;
            int v = flowKt__ErrorsKt$catchImpl$2$emit$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__ErrorsKt$catchImpl$2$emit$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        FlowKt__ErrorsKt.catchImpl.2.this = flowKt__ErrorsKt$catchImpl$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__ErrorsKt.catchImpl.2.this.emit(null, this);
                    }
                };
            }
            else {
                flowKt__ErrorsKt$catchImpl$2$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__ErrorsKt$catchImpl$2$emit$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    FlowKt__ErrorsKt.catchImpl.2.this = flowKt__ErrorsKt$catchImpl$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__ErrorsKt.catchImpl.2.this.emit(null, this);
                }
            };
        }
        Object object1 = flowKt__ErrorsKt$catchImpl$2$emit$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__ErrorsKt$catchImpl$2$emit$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                try {
                    flowKt__ErrorsKt$catchImpl$2$emit$10.L$0 = this;
                    flowKt__ErrorsKt$catchImpl$2$emit$10.label = 1;
                    return this.b.emit(object0, flowKt__ErrorsKt$catchImpl$2$emit$10) == object2 ? object2 : L.INSTANCE;
                }
                catch(Throwable throwable0) {
                    flowKt__ErrorsKt$catchImpl$20 = this;
                    flowKt__ErrorsKt$catchImpl$20.c.element = throwable0;
                    throw throwable0;
                }
            }
            case 1: {
                flowKt__ErrorsKt$catchImpl$20 = (FlowKt__ErrorsKt.catchImpl.2)flowKt__ErrorsKt$catchImpl$2$emit$10.L$0;
                try {
                    r.throwOnFailure(object1);
                    return L.INSTANCE;
                }
                catch(Throwable throwable0) {
                }
                flowKt__ErrorsKt$catchImpl$20.c.element = throwable0;
                throw throwable0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

