package kotlinx.coroutines.flow;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.internal.s;

public final class FlowKt__DelayKt.debounceInternal.1.values.1.1 implements i {
    public final y b;

    public FlowKt__DelayKt.debounceInternal.1.values.1.1(y y0) {
        super();
        this.b = y0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        kotlinx.coroutines.flow.FlowKt__DelayKt.debounceInternal.1.values.1.1.emit.1 flowKt__DelayKt$debounceInternal$1$values$1$1$emit$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__DelayKt.debounceInternal.1.values.1.1.emit.1) {
            flowKt__DelayKt$debounceInternal$1$values$1$1$emit$10 = (kotlinx.coroutines.flow.FlowKt__DelayKt.debounceInternal.1.values.1.1.emit.1)d0;
            int v = flowKt__DelayKt$debounceInternal$1$values$1$1$emit$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__DelayKt$debounceInternal$1$values$1$1$emit$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        FlowKt__DelayKt.debounceInternal.1.values.1.1.this = flowKt__DelayKt$debounceInternal$1$values$1$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__DelayKt.debounceInternal.1.values.1.1.this.emit(null, this);
                    }
                };
            }
            else {
                flowKt__DelayKt$debounceInternal$1$values$1$1$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__DelayKt$debounceInternal$1$values$1$1$emit$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    FlowKt__DelayKt.debounceInternal.1.values.1.1.this = flowKt__DelayKt$debounceInternal$1$values$1$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__DelayKt.debounceInternal.1.values.1.1.this.emit(null, this);
                }
            };
        }
        Object object1 = flowKt__DelayKt$debounceInternal$1$values$1$1$emit$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__DelayKt$debounceInternal$1$values$1$1$emit$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                if(object0 == null) {
                    object0 = s.NULL;
                }
                flowKt__DelayKt$debounceInternal$1$values$1$1$emit$10.label = 1;
                return this.b.send(object0, flowKt__DelayKt$debounceInternal$1$values$1$1$emit$10) == object2 ? object2 : L.INSTANCE;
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

