package kotlinx.coroutines;

import U7.a;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.internal.S;
import kotlinx.coroutines.internal.m;

public abstract class h0 {
    public static final int MODE_ATOMIC = 0;
    public static final int MODE_CANCELLABLE = 1;
    public static final int MODE_CANCELLABLE_REUSABLE = 2;
    public static final int MODE_UNDISPATCHED = 4;
    public static final int MODE_UNINITIALIZED = -1;

    public static final void dispatch(g0 g00, int v) {
        d d0 = g00.getDelegate$kotlinx_coroutines_core();
        if(v != 4 && d0 instanceof m && h0.isCancellableMode(v) == h0.isCancellableMode(g00.resumeMode)) {
            L l0 = ((m)d0).dispatcher;
            kotlin.coroutines.m m0 = d0.getContext();
            if(l0.isDispatchNeeded(m0)) {
                l0.dispatch(m0, g00);
                return;
            }
            p0 p00 = s1.INSTANCE.getEventLoop$kotlinx_coroutines_core();
            if(p00.isUnconfinedLoopActive()) {
                p00.dispatchUnconfined(g00);
                return;
            }
            p00.incrementUseCount(true);
            try {
                h0.resume(g00, g00.getDelegate$kotlinx_coroutines_core(), true);
                while(p00.processUnconfinedEvent()) {
                }
            }
            catch(Throwable throwable0) {
                try {
                    g00.handleFatalException$kotlinx_coroutines_core(throwable0, null);
                }
                catch(Throwable throwable1) {
                    p00.decrementUseCount(true);
                    throw throwable1;
                }
            }
            p00.decrementUseCount(true);
            return;
        }
        h0.resume(g00, d0, v == 4);
    }

    public static void getMODE_CANCELLABLE$annotations() {
    }

    public static final boolean isCancellableMode(int v) {
        return v == 1 || v == 2;
    }

    public static final boolean isReusableMode(int v) {
        return v == 2;
    }

    public static final void resume(g0 g00, d d0, boolean z) {
        Object object0 = g00.takeState$kotlinx_coroutines_core();
        Throwable throwable0 = g00.getExceptionalResult$kotlinx_coroutines_core(object0);
        Object object1 = throwable0 == null ? g00.getSuccessfulResult$kotlinx_coroutines_core(object0) : r.createFailure(throwable0);
        if(z) {
            A.checkNotNull(d0, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
            m m0 = (m)d0;
            kotlin.coroutines.m m1 = m0.continuation.getContext();
            Object object2 = S.updateThreadContext(m1, m0.countOrElement);
            A1 a10 = object2 == S.NO_THREAD_ELEMENTS ? null : J.updateUndispatchedCompletion(m0.continuation, m1, object2);
            try {
                m0.continuation.resumeWith(object1);
            }
            catch(Throwable throwable1) {
                if(a10 == null || a10.clearThreadContext()) {
                    S.restoreThreadContext(m1, object2);
                }
                throw throwable1;
            }
            if(a10 == null || a10.clearThreadContext()) {
                S.restoreThreadContext(m1, object2);
            }
        }
        else {
            d0.resumeWith(object1);
        }
    }

    public static final void resumeWithStackTrace(d d0, Throwable throwable0) {
        d0.resumeWith(Result.constructor-impl(r.createFailure(throwable0)));
    }

    public static final void runUnconfinedEventLoop(g0 g00, p0 p00, a a0) {
        p00.incrementUseCount(true);
        try {
            a0.invoke();
            while(p00.processUnconfinedEvent()) {
            }
        }
        catch(Throwable throwable0) {
            try {
                g00.handleFatalException$kotlinx_coroutines_core(throwable0, null);
            }
            catch(Throwable throwable1) {
                p00.decrementUseCount(true);
                throw throwable1;
            }
        }
        p00.decrementUseCount(true);
    }
}

