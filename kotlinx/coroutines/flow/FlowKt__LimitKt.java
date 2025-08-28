package kotlinx.coroutines.flow;

import U7.p;
import U7.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.n;

public abstract class FlowKt__LimitKt {
    public static final Object access$emitAbort$FlowKt__LimitKt(i i0, Object object0, Object object1, d d0) {
        FlowKt__LimitKt.emitAbort.1 flowKt__LimitKt$emitAbort$10;
        if(d0 instanceof FlowKt__LimitKt.emitAbort.1) {
            flowKt__LimitKt$emitAbort$10 = (FlowKt__LimitKt.emitAbort.1)d0;
            int v = flowKt__LimitKt$emitAbort$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__LimitKt$emitAbort$10 = new FlowKt__LimitKt.emitAbort.1(d0);
            }
            else {
                flowKt__LimitKt$emitAbort$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__LimitKt$emitAbort$10 = new FlowKt__LimitKt.emitAbort.1(d0);
        }
        Object object2 = flowKt__LimitKt$emitAbort$10.result;
        Object object3 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__LimitKt$emitAbort$10.label) {
            case 0: {
                r.throwOnFailure(object2);
                flowKt__LimitKt$emitAbort$10.L$0 = object1;
                flowKt__LimitKt$emitAbort$10.label = 1;
                if(i0.emit(object0, flowKt__LimitKt$emitAbort$10) == object3) {
                    return object3;
                }
                break;
            }
            case 1: {
                object1 = flowKt__LimitKt$emitAbort$10.L$0;
                r.throwOnFailure(object2);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        throw new AbortFlowException(object1);
    }

    public static final Object collectWhile(h h0, p p0, d d0) {
        FlowKt__LimitKt.collectWhile.collector.1 flowKt__LimitKt$collectWhile$collector$10;
        kotlinx.coroutines.flow.FlowKt__LimitKt.collectWhile.1 flowKt__LimitKt$collectWhile$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt.collectWhile.1) {
            flowKt__LimitKt$collectWhile$10 = (kotlinx.coroutines.flow.FlowKt__LimitKt.collectWhile.1)d0;
            int v = flowKt__LimitKt$collectWhile$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__LimitKt$collectWhile$10 = new ContinuationImpl(d0) {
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
                        return FlowKt__LimitKt.collectWhile(null, null, this);
                    }
                };
            }
            else {
                flowKt__LimitKt$collectWhile$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__LimitKt$collectWhile$10 = new ContinuationImpl(d0) {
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
                    return FlowKt__LimitKt.collectWhile(null, null, this);
                }
            };
        }
        Object object0 = flowKt__LimitKt$collectWhile$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__LimitKt$collectWhile$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                FlowKt__LimitKt.collectWhile.collector.1 flowKt__LimitKt$collectWhile$collector$11 = new FlowKt__LimitKt.collectWhile.collector.1(p0);
                try {
                    flowKt__LimitKt$collectWhile$10.L$0 = flowKt__LimitKt$collectWhile$collector$11;
                    flowKt__LimitKt$collectWhile$10.label = 1;
                    return h0.collect(flowKt__LimitKt$collectWhile$collector$11, flowKt__LimitKt$collectWhile$10) == object1 ? object1 : L.INSTANCE;
                }
                catch(AbortFlowException abortFlowException0) {
                    flowKt__LimitKt$collectWhile$collector$10 = flowKt__LimitKt$collectWhile$collector$11;
                }
                n.checkOwnership(abortFlowException0, flowKt__LimitKt$collectWhile$collector$10);
                return L.INSTANCE;
            }
            case 1: {
                flowKt__LimitKt$collectWhile$collector$10 = (FlowKt__LimitKt.collectWhile.collector.1)flowKt__LimitKt$collectWhile$10.L$0;
                try {
                    r.throwOnFailure(object0);
                }
                catch(AbortFlowException abortFlowException0) {
                    n.checkOwnership(abortFlowException0, flowKt__LimitKt$collectWhile$collector$10);
                }
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final h drop(h h0, int v) {
        if(v < 0) {
            throw new IllegalArgumentException(("Drop count should be non-negative, but had " + v).toString());
        }
        return new t(h0, v);
    }

    public static final h dropWhile(h h0, p p0) {
        return new u(h0, p0);
    }

    public static final h take(h h0, int v) {
        if(v <= 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " should be positive").toString());
        }
        return new FlowKt__LimitKt.take..inlined.unsafeFlow.1(h0, v);
    }

    public static final h takeWhile(h h0, p p0) {
        return new FlowKt__LimitKt.takeWhile..inlined.unsafeFlow.1(h0, p0);
    }

    public static final h transformWhile(h h0, q q0) {
        return j.flow(new p(h0, q0, null) {
            final h $this_transformWhile;
            final q $transform;
            private Object L$0;
            int label;

            {
                this.$this_transformWhile = h0;
                this.$transform = q0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.flow.FlowKt__LimitKt.transformWhile.1(this.$this_transformWhile, this.$transform, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((kotlinx.coroutines.flow.FlowKt__LimitKt.transformWhile.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                FlowKt__LimitKt.transformWhile.1.invokeSuspend..inlined.collectWhile.1 flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$10;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        FlowKt__LimitKt.transformWhile.1.invokeSuspend..inlined.collectWhile.1 flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$11 = new FlowKt__LimitKt.transformWhile.1.invokeSuspend..inlined.collectWhile.1(this.$transform, ((i)this.L$0));
                        try {
                            this.L$0 = flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$11;
                            this.label = 1;
                            return this.$this_transformWhile.collect(flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$11, this) == object1 ? object1 : L.INSTANCE;
                        }
                        catch(AbortFlowException abortFlowException0) {
                            flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$10 = flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$11;
                        }
                        n.checkOwnership(abortFlowException0, flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$10);
                        return L.INSTANCE;
                    }
                    case 1: {
                        flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$10 = (FlowKt__LimitKt.transformWhile.1.invokeSuspend..inlined.collectWhile.1)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                        }
                        catch(AbortFlowException abortFlowException0) {
                            n.checkOwnership(abortFlowException0, flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$10);
                        }
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
    }
}

