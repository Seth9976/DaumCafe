package kotlinx.coroutines.flow;

import U7.p;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.r;

public abstract class FlowKt__CountKt {
    public static final Object count(h h0, p p0, d d0) {
        kotlinx.coroutines.flow.FlowKt__CountKt.count.3 flowKt__CountKt$count$30;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__CountKt.count.3) {
            flowKt__CountKt$count$30 = (kotlinx.coroutines.flow.FlowKt__CountKt.count.3)d0;
            int v = flowKt__CountKt$count$30.label;
            if((v & 0x80000000) == 0) {
                flowKt__CountKt$count$30 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return j.count(null, null, this);
                    }
                };
            }
            else {
                flowKt__CountKt$count$30.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__CountKt$count$30 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return j.count(null, null, this);
                }
            };
        }
        Object object0 = flowKt__CountKt$count$30.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__CountKt$count$30.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.IntRef ref$IntRef0 = new Ref.IntRef();
                FlowKt__CountKt.count.4 flowKt__CountKt$count$40 = new FlowKt__CountKt.count.4(p0, ref$IntRef0);
                flowKt__CountKt$count$30.L$0 = ref$IntRef0;
                flowKt__CountKt$count$30.label = 1;
                return h0.collect(flowKt__CountKt$count$40, flowKt__CountKt$count$30) == object1 ? object1 : O7.a.boxInt(ref$IntRef0.element);
            }
            case 1: {
                Ref.IntRef ref$IntRef1 = (Ref.IntRef)flowKt__CountKt$count$30.L$0;
                r.throwOnFailure(object0);
                return O7.a.boxInt(ref$IntRef1.element);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final Object count(h h0, d d0) {
        kotlinx.coroutines.flow.FlowKt__CountKt.count.1 flowKt__CountKt$count$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__CountKt.count.1) {
            flowKt__CountKt$count$10 = (kotlinx.coroutines.flow.FlowKt__CountKt.count.1)d0;
            int v = flowKt__CountKt$count$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__CountKt$count$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return j.count(null, this);
                    }
                };
            }
            else {
                flowKt__CountKt$count$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__CountKt$count$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return j.count(null, this);
                }
            };
        }
        Object object0 = flowKt__CountKt$count$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__CountKt$count$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.IntRef ref$IntRef0 = new Ref.IntRef();
                kotlinx.coroutines.flow.r r0 = new kotlinx.coroutines.flow.r(ref$IntRef0);
                flowKt__CountKt$count$10.L$0 = ref$IntRef0;
                flowKt__CountKt$count$10.label = 1;
                return h0.collect(r0, flowKt__CountKt$count$10) == object1 ? object1 : O7.a.boxInt(ref$IntRef0.element);
            }
            case 1: {
                Ref.IntRef ref$IntRef1 = (Ref.IntRef)flowKt__CountKt$count$10.L$0;
                r.throwOnFailure(object0);
                return O7.a.boxInt(ref$IntRef1.element);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

