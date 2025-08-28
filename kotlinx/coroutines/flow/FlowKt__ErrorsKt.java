package kotlinx.coroutines.flow;

import B.e;
import U7.p;
import U7.q;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.g;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.N0;

public abstract class FlowKt__ErrorsKt {
    public static final h catch(h h0, q q0) {
        return new FlowKt__ErrorsKt.catch..inlined.unsafeFlow.1(h0, q0);
    }

    public static final Object catchImpl(h h0, i i0, d d0) {
        Ref.ObjectRef ref$ObjectRef1;
        kotlinx.coroutines.flow.FlowKt__ErrorsKt.catchImpl.1 flowKt__ErrorsKt$catchImpl$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__ErrorsKt.catchImpl.1) {
            flowKt__ErrorsKt$catchImpl$10 = (kotlinx.coroutines.flow.FlowKt__ErrorsKt.catchImpl.1)d0;
            int v = flowKt__ErrorsKt$catchImpl$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__ErrorsKt$catchImpl$10 = new ContinuationImpl(d0) {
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
                        return j.catchImpl(null, null, this);
                    }
                };
            }
            else {
                flowKt__ErrorsKt$catchImpl$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__ErrorsKt$catchImpl$10 = new ContinuationImpl(d0) {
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
                    return j.catchImpl(null, null, this);
                }
            };
        }
        Object object0 = flowKt__ErrorsKt$catchImpl$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__ErrorsKt$catchImpl$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                try {
                    FlowKt__ErrorsKt.catchImpl.2 flowKt__ErrorsKt$catchImpl$20 = new FlowKt__ErrorsKt.catchImpl.2(i0, ref$ObjectRef0);
                    flowKt__ErrorsKt$catchImpl$10.L$0 = ref$ObjectRef0;
                    flowKt__ErrorsKt$catchImpl$10.label = 1;
                    return h0.collect(flowKt__ErrorsKt$catchImpl$20, flowKt__ErrorsKt$catchImpl$10) == object1 ? object1 : null;
                }
                catch(Throwable object2) {
                    ref$ObjectRef1 = ref$ObjectRef0;
                    goto label_29;
                }
                return object1;
            }
            case 1: {
                ref$ObjectRef1 = (Ref.ObjectRef)flowKt__ErrorsKt$catchImpl$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    return null;
                }
                catch(Throwable object2) {
                }
            label_29:
                Throwable throwable0 = (Throwable)ref$ObjectRef1.element;
                if(throwable0 == null || !A.areEqual(throwable0, object2)) {
                    N0 n00 = (N0)flowKt__ErrorsKt$catchImpl$10.getContext().get(N0.Key);
                    if(n00 == null || !n00.isCancelled()) {
                        goto label_35;
                    }
                    CancellationException cancellationException0 = n00.getCancellationException();
                    if(cancellationException0 == null || !A.areEqual(cancellationException0, object2)) {
                    label_35:
                        if(throwable0 == null) {
                            return object2;
                        }
                        if(object2 instanceof CancellationException) {
                            g.addSuppressed(throwable0, ((Throwable)object2));
                            throw throwable0;
                        }
                        g.addSuppressed(((Throwable)object2), throwable0);
                        throw object2;
                    }
                }
                throw object2;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final h retry(h h0, long v, p p0) {
        if(v <= 0L) {
            throw new IllegalArgumentException(e.m(v, "Expected positive amount of retries, but had ").toString());
        }
        return j.retryWhen(h0, new U7.r(v, p0, null) {
            final p $predicate;
            final long $retries;
            long J$0;
            Object L$0;
            int label;

            {
                this.$retries = v;
                this.$predicate = p0;
                super(4, d0);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                return this.invoke(((i)object0), ((Throwable)object1), ((Number)object2).longValue(), ((d)object3));
            }

            public final Object invoke(i i0, Throwable throwable0, long v, d d0) {
                kotlinx.coroutines.flow.FlowKt__ErrorsKt.retry.3 flowKt__ErrorsKt$retry$30 = new kotlinx.coroutines.flow.FlowKt__ErrorsKt.retry.3(this.$retries, this.$predicate, d0);
                flowKt__ErrorsKt$retry$30.L$0 = throwable0;
                flowKt__ErrorsKt$retry$30.J$0 = v;
                return flowKt__ErrorsKt$retry$30.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                boolean z = true;
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        Throwable throwable0 = (Throwable)this.L$0;
                        if(this.J$0 >= this.$retries) {
                            return O7.a.boxBoolean(false);
                        }
                        this.label = 1;
                        object0 = this.$predicate.invoke(throwable0, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                if(!((Boolean)object0).booleanValue()) {
                    z = false;
                }
                return O7.a.boxBoolean(z);
            }
        });
    }

    public static h retry$default(h h0, long v, p p0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 0x7FFFFFFFFFFFFFFFL;
        }
        if((v1 & 2) != 0) {
            p0 = new p(null) {
                int label;

                {
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new kotlinx.coroutines.flow.FlowKt__ErrorsKt.retry.1(d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((Throwable)object0), ((d)object1));
                }

                public final Object invoke(Throwable throwable0, d d0) {
                    return ((kotlinx.coroutines.flow.FlowKt__ErrorsKt.retry.1)this.create(throwable0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    return O7.a.boxBoolean(true);
                }
            };
        }
        return j.retry(h0, v, p0);
    }

    public static final h retryWhen(h h0, U7.r r0) {
        return new FlowKt__ErrorsKt.retryWhen..inlined.unsafeFlow.1(h0, r0);
    }
}

