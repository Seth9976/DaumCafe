package kotlinx.coroutines.flow;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.internal.AbortFlowException;

public final class FlowKt__LimitKt.takeWhile.lambda.6..inlined.collectWhile.1 implements i {
    public final p b;
    public final i c;

    public FlowKt__LimitKt.takeWhile.lambda.6..inlined.collectWhile.1(p p0, i i0) {
        this.b = p0;
        this.c = i0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        FlowKt__LimitKt.takeWhile.lambda.6..inlined.collectWhile.1 flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$10;
        Object object5;
        Object object4;
        kotlinx.coroutines.flow.FlowKt__LimitKt.takeWhile.lambda.6..inlined.collectWhile.1.1 flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt.takeWhile.lambda.6..inlined.collectWhile.1.1) {
            flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1$10 = (kotlinx.coroutines.flow.FlowKt__LimitKt.takeWhile.lambda.6..inlined.collectWhile.1.1)d0;
            int v = flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        FlowKt__LimitKt.takeWhile.lambda.6..inlined.collectWhile.1.this = flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__LimitKt.takeWhile.lambda.6..inlined.collectWhile.1.this.emit(null, this);
                    }
                };
            }
            else {
                flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    FlowKt__LimitKt.takeWhile.lambda.6..inlined.collectWhile.1.this = flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__LimitKt.takeWhile.lambda.6..inlined.collectWhile.1.this.emit(null, this);
                }
            };
        }
        Object object1 = flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        boolean z = true;
        switch(flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1$10.L$0 = this;
                flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1$10.L$1 = object0;
                flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1$10.label = 1;
                Object object3 = this.b.invoke(object0, flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1$10);
                if(object3 == object2) {
                    return object2;
                }
                object4 = object3;
                object5 = object0;
                flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$10 = this;
                goto label_31;
            }
            case 1: {
                Object object6 = flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1$10.L$1;
                FlowKt__LimitKt.takeWhile.lambda.6..inlined.collectWhile.1 flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$11 = (FlowKt__LimitKt.takeWhile.lambda.6..inlined.collectWhile.1)flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1$10.L$0;
                r.throwOnFailure(object1);
                object5 = object6;
                flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$10 = flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$11;
                object4 = object1;
            label_31:
                if(((Boolean)object4).booleanValue()) {
                    flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1$10.L$0 = flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$10;
                    flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1$10.L$1 = null;
                    flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1$10.label = 2;
                    if(flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$10.c.emit(object5, flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1$10) == object2) {
                        return object2;
                    }
                }
                else {
                    z = false;
                }
                break;
            }
            case 2: {
                flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$10 = (FlowKt__LimitKt.takeWhile.lambda.6..inlined.collectWhile.1)flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1$10.L$0;
                r.throwOnFailure(object1);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(!z) {
            throw new AbortFlowException(flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$10);
        }
        return L.INSTANCE;
    }
}

