package kotlinx.coroutines.flow;

import U7.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.internal.AbortFlowException;

public final class FlowKt__LimitKt.transformWhile.1.invokeSuspend..inlined.collectWhile.1 implements i {
    public final q b;
    public final i c;

    public FlowKt__LimitKt.transformWhile.1.invokeSuspend..inlined.collectWhile.1(q q0, i i0) {
        this.b = q0;
        this.c = i0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        FlowKt__LimitKt.transformWhile.1.invokeSuspend..inlined.collectWhile.1 flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$10;
        kotlinx.coroutines.flow.FlowKt__LimitKt.transformWhile.1.invokeSuspend..inlined.collectWhile.1.1 flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt.transformWhile.1.invokeSuspend..inlined.collectWhile.1.1) {
            flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$10 = (kotlinx.coroutines.flow.FlowKt__LimitKt.transformWhile.1.invokeSuspend..inlined.collectWhile.1.1)d0;
            int v = flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        FlowKt__LimitKt.transformWhile.1.invokeSuspend..inlined.collectWhile.1.this = flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__LimitKt.transformWhile.1.invokeSuspend..inlined.collectWhile.1.this.emit(null, this);
                    }
                };
            }
            else {
                flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    FlowKt__LimitKt.transformWhile.1.invokeSuspend..inlined.collectWhile.1.this = flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__LimitKt.transformWhile.1.invokeSuspend..inlined.collectWhile.1.this.emit(null, this);
                }
            };
        }
        Object object1 = flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$10.L$0 = this;
                flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$10.label = 1;
                object1 = this.b.invoke(this.c, object0, flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$10);
                if(object1 == object2) {
                    return object2;
                }
                flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$10 = this;
                break;
            }
            case 1: {
                flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$10 = (FlowKt__LimitKt.transformWhile.1.invokeSuspend..inlined.collectWhile.1)flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$10.L$0;
                r.throwOnFailure(object1);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(!((Boolean)object1).booleanValue()) {
            throw new AbortFlowException(flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$10);
        }
        return L.INSTANCE;
    }
}

