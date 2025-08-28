package kotlinx.coroutines.flow;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.n;

public final class FlowKt__LimitKt.takeWhile..inlined.unsafeFlow.1 implements h {
    public final h b;
    public final p c;

    public FlowKt__LimitKt.takeWhile..inlined.unsafeFlow.1(h h0, p p0) {
        this.b = h0;
        this.c = p0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        FlowKt__LimitKt.takeWhile.lambda.6..inlined.collectWhile.1 flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$10;
        kotlinx.coroutines.flow.FlowKt__LimitKt.takeWhile..inlined.unsafeFlow.1.1 flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt.takeWhile..inlined.unsafeFlow.1.1) {
            flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$10 = (kotlinx.coroutines.flow.FlowKt__LimitKt.takeWhile..inlined.unsafeFlow.1.1)d0;
            int v = flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        FlowKt__LimitKt.takeWhile..inlined.unsafeFlow.1.this = flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__LimitKt.takeWhile..inlined.unsafeFlow.1.this.collect(null, this);
                    }
                };
            }
            else {
                flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    FlowKt__LimitKt.takeWhile..inlined.unsafeFlow.1.this = flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__LimitKt.takeWhile..inlined.unsafeFlow.1.this.collect(null, this);
                }
            };
        }
        Object object0 = flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                FlowKt__LimitKt.takeWhile.lambda.6..inlined.collectWhile.1 flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$11 = new FlowKt__LimitKt.takeWhile.lambda.6..inlined.collectWhile.1(this.c, i0);
                try {
                    flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$10.L$0 = flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$11;
                    flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$10.label = 1;
                    return this.b.collect(flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$11, flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$10) == object1 ? object1 : L.INSTANCE;
                }
                catch(AbortFlowException abortFlowException0) {
                    flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$10 = flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$11;
                }
                n.checkOwnership(abortFlowException0, flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$10);
                return L.INSTANCE;
            }
            case 1: {
                flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$10 = (FlowKt__LimitKt.takeWhile.lambda.6..inlined.collectWhile.1)flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$10.L$0;
                try {
                    r.throwOnFailure(object0);
                }
                catch(AbortFlowException abortFlowException0) {
                    n.checkOwnership(abortFlowException0, flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$10);
                }
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

