package kotlinx.coroutines;

import O7.f;
import U7.l;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.internal.m;

public abstract class u {
    public static final void disposeOnCancellation(r r0, l0 l00) {
        u.invokeOnCancellation(r0, new m0(l00));
    }

    public static final s getOrCreateCancellableContinuation(d d0) {
        if(!(d0 instanceof m)) {
            return new s(d0, 1);
        }
        s s0 = ((m)d0).claimReusableCancellableContinuation$kotlinx_coroutines_core();
        if(s0 != null) {
            if(!s0.resetStateReusable()) {
                s0 = null;
            }
            return s0 == null ? new s(d0, 2) : s0;
        }
        return new s(d0, 2);
    }

    public static final void invokeOnCancellation(r r0, p p0) {
        if(!(r0 instanceof s)) {
            throw new UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((s)r0).invokeOnCancellationInternal$kotlinx_coroutines_core(p0);
    }

    public static final Object suspendCancellableCoroutine(l l0, d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        l0.invoke(s0);
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    public static final Object suspendCancellableCoroutineReusable(l l0, d d0) {
        s s0 = u.getOrCreateCancellableContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0));
        try {
            l0.invoke(s0);
        }
        catch(Throwable throwable0) {
            s0.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw throwable0;
        }
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }
}

