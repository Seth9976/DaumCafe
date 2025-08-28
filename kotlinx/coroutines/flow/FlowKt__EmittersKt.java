package kotlinx.coroutines.flow;

import U7.p;
import U7.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.g;
import kotlin.r;

public abstract class FlowKt__EmittersKt {
    public static final Object access$invokeSafely$FlowKt__EmittersKt(i i0, q q0, Throwable throwable0, d d0) {
        FlowKt__EmittersKt.invokeSafely.1 flowKt__EmittersKt$invokeSafely$10;
        if(d0 instanceof FlowKt__EmittersKt.invokeSafely.1) {
            flowKt__EmittersKt$invokeSafely$10 = (FlowKt__EmittersKt.invokeSafely.1)d0;
            int v = flowKt__EmittersKt$invokeSafely$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__EmittersKt$invokeSafely$10 = new FlowKt__EmittersKt.invokeSafely.1(d0);
            }
            else {
                flowKt__EmittersKt$invokeSafely$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__EmittersKt$invokeSafely$10 = new FlowKt__EmittersKt.invokeSafely.1(d0);
        }
        Object object0 = flowKt__EmittersKt$invokeSafely$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__EmittersKt$invokeSafely$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    flowKt__EmittersKt$invokeSafely$10.L$0 = throwable0;
                    flowKt__EmittersKt$invokeSafely$10.label = 1;
                    return q0.invoke(i0, throwable0, flowKt__EmittersKt$invokeSafely$10) != object1 ? L.INSTANCE : object1;
                }
                catch(Throwable throwable1) {
                    goto label_23;
                }
                return L.INSTANCE;
            }
            case 1: {
                throwable0 = (Throwable)flowKt__EmittersKt$invokeSafely$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    return L.INSTANCE;
                }
                catch(Throwable throwable1) {
                label_23:
                    if(throwable0 != null && throwable0 != throwable1) {
                        g.addSuppressed(throwable1, throwable0);
                    }
                    throw throwable1;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final void ensureActive(i i0) {
        if(i0 instanceof h0) {
            throw ((h0)i0).e;
        }
    }

    public static final h onCompletion(h h0, q q0) {
        return new FlowKt__EmittersKt.onCompletion..inlined.unsafeFlow.1(h0, q0);
    }

    public static final h onEmpty(h h0, p p0) {
        return new FlowKt__EmittersKt.onEmpty..inlined.unsafeFlow.1(h0, p0);
    }

    public static final h onStart(h h0, p p0) {
        return new FlowKt__EmittersKt.onStart..inlined.unsafeFlow.1(p0, h0);
    }

    public static final h transform(h h0, q q0) {
        return j.flow(new p(h0, q0, null) {
            final h $this_transform;
            final q $transform;
            private Object L$0;
            int label;

            {
                this.$this_transform = h0;
                this.$transform = q0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.flow.FlowKt__EmittersKt.transform.1(this.$this_transform, this.$transform, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((kotlinx.coroutines.flow.FlowKt__EmittersKt.transform.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        FlowKt__EmittersKt.transform.1.1 flowKt__EmittersKt$transform$1$10 = new FlowKt__EmittersKt.transform.1.1(this.$transform, ((i)this.L$0));
                        this.label = 1;
                        return this.$this_transform.collect(flowKt__EmittersKt$transform$1$10, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }

            public final Object invokeSuspend$$forInline(Object object0) {
                FlowKt__EmittersKt.transform.1.1 flowKt__EmittersKt$transform$1$10 = new FlowKt__EmittersKt.transform.1.1(this.$transform, ((i)this.L$0));
                this.$this_transform.collect(flowKt__EmittersKt$transform$1$10, this);
                return L.INSTANCE;
            }
        });
    }

    public static final h unsafeTransform(h h0, q q0) {
        return new FlowKt__EmittersKt.unsafeTransform..inlined.unsafeFlow.1(h0, q0);
    }
}

