package kotlin.coroutines.intrinsics;

import O7.f;
import U7.l;
import U7.p;
import U7.q;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.RestrictedContinuationImpl;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;
import kotlin.r;

public class IntrinsicsKt__IntrinsicsJvmKt {
    public IntrinsicsKt__IntrinsicsJvmKt() {
        super();
    }

    public static final BaseContinuationImpl a(d d0) {
        m m0 = d0.getContext();
        return m0 == EmptyCoroutineContext.INSTANCE ? new IntrinsicsKt__IntrinsicsJvmKt.createSimpleCoroutineForSuspendFunction.1(d0) : new IntrinsicsKt__IntrinsicsJvmKt.createSimpleCoroutineForSuspendFunction.2(d0, m0);
    }

    public static d createCoroutineUnintercepted(l l0, d d0) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(d0, "completion");
        d d1 = f.probeCoroutineCreated(d0);
        if(l0 instanceof BaseContinuationImpl) {
            return ((BaseContinuationImpl)l0).create(d1);
        }
        m m0 = d1.getContext();
        return m0 == EmptyCoroutineContext.INSTANCE ? new RestrictedContinuationImpl(d1, l0) {
            final l $this_createCoroutineUnintercepted$inlined;
            private int label;

            {
                this.$this_createCoroutineUnintercepted$inlined = l0;
                A.checkNotNull(d0, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
                super(d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object object0) {
                switch(this.label) {
                    case 0: {
                        this.label = 1;
                        r.throwOnFailure(object0);
                        A.checkNotNull(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                        return ((l)M.beforeCheckcastToFunctionOfArity(this.$this_createCoroutineUnintercepted$inlined, 1)).invoke(this);
                    }
                    case 1: {
                        this.label = 2;
                        r.throwOnFailure(object0);
                        return object0;
                    }
                    default: {
                        throw new IllegalStateException("This coroutine had already completed");
                    }
                }
            }
        } : new ContinuationImpl(d1, m0, l0) {
            final l $this_createCoroutineUnintercepted$inlined;
            private int label;

            {
                this.$this_createCoroutineUnintercepted$inlined = l0;
                A.checkNotNull(d0, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
                super(d0, m0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object object0) {
                switch(this.label) {
                    case 0: {
                        this.label = 1;
                        r.throwOnFailure(object0);
                        A.checkNotNull(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                        return ((l)M.beforeCheckcastToFunctionOfArity(this.$this_createCoroutineUnintercepted$inlined, 1)).invoke(this);
                    }
                    case 1: {
                        this.label = 2;
                        r.throwOnFailure(object0);
                        return object0;
                    }
                    default: {
                        throw new IllegalStateException("This coroutine had already completed");
                    }
                }
            }
        };
    }

    public static d createCoroutineUnintercepted(p p0, Object object0, d d0) {
        A.checkNotNullParameter(p0, "<this>");
        A.checkNotNullParameter(d0, "completion");
        d d1 = f.probeCoroutineCreated(d0);
        if(p0 instanceof BaseContinuationImpl) {
            return ((BaseContinuationImpl)p0).create(object0, d1);
        }
        m m0 = d1.getContext();
        return m0 == EmptyCoroutineContext.INSTANCE ? new RestrictedContinuationImpl(d1, p0, object0) {
            final Object $receiver$inlined;
            final p $this_createCoroutineUnintercepted$inlined;
            private int label;

            {
                this.$this_createCoroutineUnintercepted$inlined = p0;
                this.$receiver$inlined = object0;
                A.checkNotNull(d0, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
                super(d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object object0) {
                switch(this.label) {
                    case 0: {
                        this.label = 1;
                        r.throwOnFailure(object0);
                        A.checkNotNull(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                        return ((p)M.beforeCheckcastToFunctionOfArity(this.$this_createCoroutineUnintercepted$inlined, 2)).invoke(this.$receiver$inlined, this);
                    }
                    case 1: {
                        this.label = 2;
                        r.throwOnFailure(object0);
                        return object0;
                    }
                    default: {
                        throw new IllegalStateException("This coroutine had already completed");
                    }
                }
            }
        } : new ContinuationImpl(d1, m0, p0, object0) {
            final Object $receiver$inlined;
            final p $this_createCoroutineUnintercepted$inlined;
            private int label;

            {
                this.$this_createCoroutineUnintercepted$inlined = p0;
                this.$receiver$inlined = object0;
                A.checkNotNull(d0, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
                super(d0, m0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object object0) {
                switch(this.label) {
                    case 0: {
                        this.label = 1;
                        r.throwOnFailure(object0);
                        A.checkNotNull(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                        return ((p)M.beforeCheckcastToFunctionOfArity(this.$this_createCoroutineUnintercepted$inlined, 2)).invoke(this.$receiver$inlined, this);
                    }
                    case 1: {
                        this.label = 2;
                        r.throwOnFailure(object0);
                        return object0;
                    }
                    default: {
                        throw new IllegalStateException("This coroutine had already completed");
                    }
                }
            }
        };
    }

    public static d intercepted(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        ContinuationImpl continuationImpl0 = d0 instanceof ContinuationImpl ? ((ContinuationImpl)d0) : null;
        if(continuationImpl0 != null) {
            d d1 = continuationImpl0.intercepted();
            return d1 == null ? d0 : d1;
        }
        return d0;
    }

    public static Object wrapWithContinuationImpl(l l0, d d0) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(d0, "completion");
        BaseContinuationImpl baseContinuationImpl0 = IntrinsicsKt__IntrinsicsJvmKt.a(f.probeCoroutineCreated(d0));
        return ((l)M.beforeCheckcastToFunctionOfArity(l0, 1)).invoke(baseContinuationImpl0);
    }

    public static Object wrapWithContinuationImpl(p p0, Object object0, d d0) {
        A.checkNotNullParameter(p0, "<this>");
        A.checkNotNullParameter(d0, "completion");
        BaseContinuationImpl baseContinuationImpl0 = IntrinsicsKt__IntrinsicsJvmKt.a(f.probeCoroutineCreated(d0));
        return ((p)M.beforeCheckcastToFunctionOfArity(p0, 2)).invoke(object0, baseContinuationImpl0);
    }

    public static Object wrapWithContinuationImpl(q q0, Object object0, Object object1, d d0) {
        A.checkNotNullParameter(q0, "<this>");
        A.checkNotNullParameter(d0, "completion");
        BaseContinuationImpl baseContinuationImpl0 = IntrinsicsKt__IntrinsicsJvmKt.a(f.probeCoroutineCreated(d0));
        return ((q)M.beforeCheckcastToFunctionOfArity(q0, 3)).invoke(object0, object1, baseContinuationImpl0);
    }
}

