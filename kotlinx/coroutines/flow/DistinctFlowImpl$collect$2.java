package kotlinx.coroutines.flow;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.flow.internal.s;

public final class DistinctFlowImpl.collect.2 implements i {
    public final f b;
    public final Ref.ObjectRef c;
    public final i d;

    public DistinctFlowImpl.collect.2(f f0, Ref.ObjectRef ref$ObjectRef0, i i0) {
        super();
        this.b = f0;
        this.c = ref$ObjectRef0;
        this.d = i0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        kotlinx.coroutines.flow.DistinctFlowImpl.collect.2.emit.1 distinctFlowImpl$collect$2$emit$10;
        if(d0 instanceof kotlinx.coroutines.flow.DistinctFlowImpl.collect.2.emit.1) {
            distinctFlowImpl$collect$2$emit$10 = (kotlinx.coroutines.flow.DistinctFlowImpl.collect.2.emit.1)d0;
            int v = distinctFlowImpl$collect$2$emit$10.label;
            if((v & 0x80000000) == 0) {
                distinctFlowImpl$collect$2$emit$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        DistinctFlowImpl.collect.2.this = distinctFlowImpl$collect$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DistinctFlowImpl.collect.2.this.emit(null, this);
                    }
                };
            }
            else {
                distinctFlowImpl$collect$2$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            distinctFlowImpl$collect$2$emit$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    DistinctFlowImpl.collect.2.this = distinctFlowImpl$collect$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DistinctFlowImpl.collect.2.this.emit(null, this);
                }
            };
        }
        Object object1 = distinctFlowImpl$collect$2$emit$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(distinctFlowImpl$collect$2$emit$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                Object object3 = this.b.keySelector.invoke(object0);
                Ref.ObjectRef ref$ObjectRef0 = this.c;
                if(ref$ObjectRef0.element != s.NULL && ((Boolean)this.b.areEquivalent.invoke(ref$ObjectRef0.element, object3)).booleanValue()) {
                    return L.INSTANCE;
                }
                ref$ObjectRef0.element = object3;
                distinctFlowImpl$collect$2$emit$10.label = 1;
                return this.d.emit(object0, distinctFlowImpl$collect$2$emit$10) == object2 ? object2 : L.INSTANCE;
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

