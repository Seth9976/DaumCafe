package kotlinx.coroutines.internal;

import U7.l;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlin.r;
import kotlinx.coroutines.A1;
import kotlinx.coroutines.H;
import kotlinx.coroutines.J;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.s1;

public abstract class n {
    public static final N REUSABLE_CLAIMED;
    public static final N a;

    static {
        n.a = new N("UNDEFINED");
        n.REUSABLE_CLAIMED = new N("REUSABLE_CLAIMED");
    }

    public static final N access$getUNDEFINED$p() {
        return n.a;
    }

    public static final void resumeCancellableWith(d d0, Object object0, l l0) {
        Object object2;
        m m3;
        if(d0 instanceof kotlinx.coroutines.internal.m) {
            kotlinx.coroutines.internal.m m0 = (kotlinx.coroutines.internal.m)d0;
            Object object1 = H.toState(object0, l0);
            m m1 = m0.getContext();
            if(m0.dispatcher.isDispatchNeeded(m1)) {
                m0._state = object1;
                m0.resumeMode = 1;
                m m2 = m0.getContext();
                m0.dispatcher.dispatch(m2, m0);
                return;
            }
            p0 p00 = s1.INSTANCE.getEventLoop$kotlinx_coroutines_core();
            if(p00.isUnconfinedLoopActive()) {
                m0._state = object1;
                m0.resumeMode = 1;
                p00.dispatchUnconfined(m0);
                return;
            }
            p00.incrementUseCount(true);
            try {
                N0 n00 = (N0)m0.getContext().get(N0.Key);
                if(n00 == null || n00.isActive()) {
                    m3 = m0.continuation.getContext();
                    object2 = S.updateThreadContext(m3, m0.countOrElement);
                    A1 a10 = object2 == S.NO_THREAD_ELEMENTS ? null : J.updateUndispatchedCompletion(m0.continuation, m3, object2);
                    goto label_26;
                }
                else {
                    CancellationException cancellationException0 = n00.getCancellationException();
                    m0.cancelCompletedResult$kotlinx_coroutines_core(object1, cancellationException0);
                    m0.resumeWith(Result.constructor-impl(r.createFailure(cancellationException0)));
                }
                goto label_40;
            }
            catch(Throwable throwable0) {
                goto label_43;
            }
            try {
            label_26:
                m0.continuation.resumeWith(object0);
                goto label_35;
            }
            catch(Throwable throwable1) {
                try {
                    if(a10 == null) {
                        S.restoreThreadContext(m3, object2);
                    }
                    else if(a10.clearThreadContext()) {
                        S.restoreThreadContext(m3, object2);
                    }
                    throw throwable1;
                label_35:
                    if(a10 == null) {
                        S.restoreThreadContext(m3, object2);
                    }
                    else if(a10.clearThreadContext()) {
                        S.restoreThreadContext(m3, object2);
                    }
                    while(true) {
                    label_40:
                        if(!p00.processUnconfinedEvent()) {
                            goto label_48;
                        }
                    }
                }
                catch(Throwable throwable0) {
                }
            }
            try {
            label_43:
                m0.handleFatalException$kotlinx_coroutines_core(throwable0, null);
            }
            catch(Throwable throwable2) {
                p00.decrementUseCount(true);
                throw throwable2;
            }
        label_48:
            p00.decrementUseCount(true);
            return;
        }
        d0.resumeWith(object0);
    }

    public static void resumeCancellableWith$default(d d0, Object object0, l l0, int v, Object object1) {
        if((v & 2) != 0) {
            l0 = null;
        }
        n.resumeCancellableWith(d0, object0, l0);
    }

    public static final boolean yieldUndispatched(kotlinx.coroutines.internal.m m0) {
        L l0 = L.INSTANCE;
        p0 p00 = s1.INSTANCE.getEventLoop$kotlinx_coroutines_core();
        if(!p00.isUnconfinedQueueEmpty()) {
            if(p00.isUnconfinedLoopActive()) {
                m0._state = l0;
                m0.resumeMode = 1;
                p00.dispatchUnconfined(m0);
                return true;
            }
            p00.incrementUseCount(true);
            try {
                m0.run();
                while(p00.processUnconfinedEvent()) {
                }
            }
            catch(Throwable throwable0) {
                try {
                    m0.handleFatalException$kotlinx_coroutines_core(throwable0, null);
                }
                catch(Throwable throwable1) {
                    p00.decrementUseCount(true);
                    throw throwable1;
                }
            }
            p00.decrementUseCount(true);
            return false;
        }
        return false;
    }
}

