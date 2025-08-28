package kotlin;

import O7.f;
import U7.q;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;

public final class e extends c implements d {
    public q b;
    public Object c;
    public d d;
    public Object e;

    public e(q q0, Object object0) {
        A.checkNotNullParameter(q0, "block");
        super(null);
        this.b = q0;
        this.c = object0;
        A.checkNotNull(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.d = this;
        this.e = b.a;
    }

    public static final void access$setCont$p(e e0, d d0) {
        e0.d = d0;
    }

    public static final void access$setFunction$p(e e0, q q0) {
        e0.b = q0;
    }

    public static final void access$setResult$p(e e0, Object object0) {
        e0.e = object0;
    }

    @Override  // kotlin.c
    public Object callRecursive(Object object0, d d0) {
        A.checkNotNull(d0, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.d = d0;
        this.c = object0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        if(object1 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object1;
    }

    @Override  // kotlin.c
    public Object callRecursive(kotlin.a a0, Object object0, d d0) {
        q q0 = a0.getBlock$kotlin_stdlib();
        A.checkNotNull(q0, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.coroutines.SuspendFunction2<kotlin.DeepRecursiveScope<*, *>, kotlin.Any?, kotlin.Any?>");
        q q1 = this.b;
        if(q0 == q1) {
            A.checkNotNull(d0, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            this.d = d0;
        }
        else {
            this.b = q0;
            A.checkNotNull(d0, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            this.d = new kotlin.d(EmptyCoroutineContext.INSTANCE, this, q1, d0);
        }
        this.c = object0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        if(object1 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object1;
    }

    @Override  // kotlin.coroutines.d
    public m getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    @Override  // kotlin.coroutines.d
    public void resumeWith(Object object0) {
        this.d = null;
        this.e = object0;
    }

    public final Object runCallLoop() {
        Object object2;
        Object object0;
        while(true) {
            object0 = this.e;
            d d0 = this.d;
            if(d0 == null) {
                break;
            }
            if(Result.equals-impl0(b.a, object0)) {
                try {
                    q q0 = this.b;
                    Object object1 = this.c;
                    object2 = q0 instanceof BaseContinuationImpl ? ((q)M.beforeCheckcastToFunctionOfArity(q0, 3)).invoke(this, object1, d0) : IntrinsicsKt__IntrinsicsJvmKt.wrapWithContinuationImpl(q0, this, object1, d0);
                }
                catch(Throwable throwable0) {
                    d0.resumeWith(Result.constructor-impl(r.createFailure(throwable0)));
                    continue;
                }
                if(object2 == a.getCOROUTINE_SUSPENDED()) {
                    continue;
                }
                d0.resumeWith(object2);
            }
            else {
                this.e = b.a;
                d0.resumeWith(object0);
            }
        }
        r.throwOnFailure(object0);
        return object0;
    }
}

