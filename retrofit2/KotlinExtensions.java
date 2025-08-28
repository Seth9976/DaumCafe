package retrofit2;

import O7.f;
import U7.l;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.s;

public abstract class KotlinExtensions {
    public static final Object await(h h0, d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.invokeOnCancellation(new l(h0) {
            final h $this_await$inlined;

            {
                this.$this_await$inlined = h0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                this.$this_await$inlined.cancel();
            }
        });
        h0.enqueue(new z(s0));
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    public static final Object awaitNullable(h h0, d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.invokeOnCancellation(new l(h0) {
            final h $this_await$inlined;

            {
                this.$this_await$inlined = h0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                this.$this_await$inlined.cancel();
            }
        });
        h0.enqueue(new A(s0));
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    public static final Object awaitResponse(h h0, d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.invokeOnCancellation(new l(h0) {
            final h $this_awaitResponse$inlined;

            {
                this.$this_awaitResponse$inlined = h0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                this.$this_awaitResponse$inlined.cancel();
            }
        });
        h0.enqueue(new B(s0));
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    public static final Object create(g0 g00) {
        kotlin.jvm.internal.A.checkParameterIsNotNull(g00, "$this$create");
        kotlin.jvm.internal.A.reifiedOperationMarker(4, "T");
        return g00.create(Object.class);
    }

    public static final Object suspendAndThrow(Exception exception0, d d0) {
        retrofit2.KotlinExtensions.suspendAndThrow.1 kotlinExtensions$suspendAndThrow$10;
        if(d0 instanceof retrofit2.KotlinExtensions.suspendAndThrow.1) {
            kotlinExtensions$suspendAndThrow$10 = (retrofit2.KotlinExtensions.suspendAndThrow.1)d0;
            int v = kotlinExtensions$suspendAndThrow$10.label;
            if((v & 0x80000000) == 0) {
                kotlinExtensions$suspendAndThrow$10 = new ContinuationImpl(d0) {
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
                        return KotlinExtensions.suspendAndThrow(null, this);
                    }
                };
            }
            else {
                kotlinExtensions$suspendAndThrow$10.label = v ^ 0x80000000;
            }
        }
        else {
            kotlinExtensions$suspendAndThrow$10 = new ContinuationImpl(d0) {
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
                    return KotlinExtensions.suspendAndThrow(null, this);
                }
            };
        }
        Object object0 = kotlinExtensions$suspendAndThrow$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(kotlinExtensions$suspendAndThrow$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                kotlinExtensions$suspendAndThrow$10.L$0 = exception0;
                kotlinExtensions$suspendAndThrow$10.label = 1;
                j0.getDefault().dispatch(kotlinExtensions$suspendAndThrow$10.getContext(), new C(exception0, kotlinExtensions$suspendAndThrow$10));
                Object object2 = a.getCOROUTINE_SUSPENDED();
                if(object2 == a.getCOROUTINE_SUSPENDED()) {
                    f.probeCoroutineSuspended(kotlinExtensions$suspendAndThrow$10);
                }
                return object2 == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                Exception exception1 = (Exception)kotlinExtensions$suspendAndThrow$10.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

