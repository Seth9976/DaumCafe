package kotlinx.coroutines.flow;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.r;

public final class FlowKt__LimitKt.dropWhile.1.1 implements i {
    public final Ref.BooleanRef b;
    public final i c;
    public final p d;

    public FlowKt__LimitKt.dropWhile.1.1(Ref.BooleanRef ref$BooleanRef0, i i0, p p0) {
        super();
        this.b = ref$BooleanRef0;
        this.c = i0;
        this.d = p0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        FlowKt__LimitKt.dropWhile.1.1 flowKt__LimitKt$dropWhile$1$10;
        kotlinx.coroutines.flow.FlowKt__LimitKt.dropWhile.1.1.emit.1 flowKt__LimitKt$dropWhile$1$1$emit$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt.dropWhile.1.1.emit.1) {
            flowKt__LimitKt$dropWhile$1$1$emit$10 = (kotlinx.coroutines.flow.FlowKt__LimitKt.dropWhile.1.1.emit.1)d0;
            int v = flowKt__LimitKt$dropWhile$1$1$emit$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__LimitKt$dropWhile$1$1$emit$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        FlowKt__LimitKt.dropWhile.1.1.this = flowKt__LimitKt$dropWhile$1$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FlowKt__LimitKt.dropWhile.1.1.this.emit(null, this);
                    }
                };
            }
            else {
                flowKt__LimitKt$dropWhile$1$1$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__LimitKt$dropWhile$1$1$emit$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    FlowKt__LimitKt.dropWhile.1.1.this = flowKt__LimitKt$dropWhile$1$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FlowKt__LimitKt.dropWhile.1.1.this.emit(null, this);
                }
            };
        }
        Object object1 = flowKt__LimitKt$dropWhile$1$1$emit$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__LimitKt$dropWhile$1$1$emit$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                if(this.b.element) {
                    flowKt__LimitKt$dropWhile$1$1$emit$10.label = 1;
                    return this.c.emit(object0, flowKt__LimitKt$dropWhile$1$1$emit$10) == object2 ? object2 : L.INSTANCE;
                }
                flowKt__LimitKt$dropWhile$1$1$emit$10.L$0 = this;
                flowKt__LimitKt$dropWhile$1$1$emit$10.L$1 = object0;
                flowKt__LimitKt$dropWhile$1$1$emit$10.label = 2;
                object1 = this.d.invoke(object0, flowKt__LimitKt$dropWhile$1$1$emit$10);
                if(object1 == object2) {
                    return object2;
                }
                flowKt__LimitKt$dropWhile$1$10 = this;
                break;
            }
            case 1: {
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            case 2: {
                object0 = flowKt__LimitKt$dropWhile$1$1$emit$10.L$1;
                flowKt__LimitKt$dropWhile$1$10 = (FlowKt__LimitKt.dropWhile.1.1)flowKt__LimitKt$dropWhile$1$1$emit$10.L$0;
                r.throwOnFailure(object1);
                break;
            }
            case 3: {
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(!((Boolean)object1).booleanValue()) {
            flowKt__LimitKt$dropWhile$1$10.b.element = true;
            flowKt__LimitKt$dropWhile$1$1$emit$10.L$0 = null;
            flowKt__LimitKt$dropWhile$1$1$emit$10.L$1 = null;
            flowKt__LimitKt$dropWhile$1$1$emit$10.label = 3;
            return flowKt__LimitKt$dropWhile$1$10.c.emit(object0, flowKt__LimitKt$dropWhile$1$1$emit$10) == object2 ? object2 : L.INSTANCE;
        }
        return L.INSTANCE;
    }
}

