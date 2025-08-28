package kotlinx.coroutines;

import H8.k;
import H8.l;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlin.g;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.internal.S;

public abstract class g0 extends k {
    public int resumeMode;

    public g0(int v) {
        super();
        this.resumeMode = v;
    }

    public void cancelCompletedResult$kotlinx_coroutines_core(Object object0, Throwable throwable0) {
    }

    public abstract d getDelegate$kotlinx_coroutines_core();

    public Throwable getExceptionalResult$kotlinx_coroutines_core(Object object0) {
        F f0 = object0 instanceof F ? ((F)object0) : null;
        return f0 == null ? null : f0.cause;
    }

    public Object getSuccessfulResult$kotlinx_coroutines_core(Object object0) {
        return object0;
    }

    public final void handleFatalException$kotlinx_coroutines_core(Throwable throwable0, Throwable throwable1) {
        if(throwable0 == null && throwable1 == null) {
            return;
        }
        if(throwable0 != null && throwable1 != null) {
            g.addSuppressed(throwable0, throwable1);
        }
        if(throwable0 == null) {
            throwable0 = throwable1;
        }
        A.checkNotNull(throwable0);
        CoroutinesInternalError coroutinesInternalError0 = new CoroutinesInternalError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to \'handleFatalException\' method and report this incident to maintainers", throwable0);
        P.handleCoroutineException(this.getDelegate$kotlinx_coroutines_core().getContext(), coroutinesInternalError0);
    }

    @Override
    public final void run() {
        Object object3;
        Object object2;
        Object object0;
        m m0;
        d d1;
        l l0;
        try {
            l0 = this.taskContext;
            d d0 = this.getDelegate$kotlinx_coroutines_core();
            A.checkNotNull(d0, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            d1 = ((kotlinx.coroutines.internal.m)d0).continuation;
            m0 = d1.getContext();
            object0 = S.updateThreadContext(m0, ((kotlinx.coroutines.internal.m)d0).countOrElement);
            A1 a10 = object0 == S.NO_THREAD_ELEMENTS ? null : J.updateUndispatchedCompletion(d1, m0, object0);
        }
        catch(Throwable throwable0) {
            goto label_35;
        }
        try {
            m m1 = d1.getContext();
            Object object1 = this.takeState$kotlinx_coroutines_core();
            Throwable throwable2 = this.getExceptionalResult$kotlinx_coroutines_core(object1);
            N0 n00 = throwable2 != null || !h0.isCancellableMode(this.resumeMode) ? null : ((N0)m1.get(N0.Key));
            if(n00 != null && !n00.isActive()) {
                CancellationException cancellationException0 = n00.getCancellationException();
                this.cancelCompletedResult$kotlinx_coroutines_core(object1, cancellationException0);
                d1.resumeWith(Result.constructor-impl(r.createFailure(cancellationException0)));
            }
            else if(throwable2 != null) {
                d1.resumeWith(Result.constructor-impl(r.createFailure(throwable2)));
            }
            else {
                d1.resumeWith(Result.constructor-impl(this.getSuccessfulResult$kotlinx_coroutines_core(object1)));
            }
            goto label_28;
        }
        catch(Throwable throwable1) {
        }
        try {
            if(a10 == null) {
                S.restoreThreadContext(m0, object0);
            }
            else if(a10.clearThreadContext()) {
                S.restoreThreadContext(m0, object0);
            }
            throw throwable1;
        label_28:
            if(a10 == null) {
                S.restoreThreadContext(m0, object0);
            }
            else if(a10.clearThreadContext()) {
                S.restoreThreadContext(m0, object0);
            }
        }
        catch(Throwable throwable0) {
            try {
            label_35:
                ((H8.m)l0).afterTask();
                object2 = L.INSTANCE;
            }
            catch(Throwable throwable3) {
                object2 = Result.constructor-impl(r.createFailure(throwable3));
            }
            this.handleFatalException$kotlinx_coroutines_core(throwable0, Result.exceptionOrNull-impl(object2));
            return;
        }
        try {
            ((H8.m)l0).afterTask();
            object3 = L.INSTANCE;
        }
        catch(Throwable throwable4) {
            object3 = Result.constructor-impl(r.createFailure(throwable4));
        }
        this.handleFatalException$kotlinx_coroutines_core(null, Result.exceptionOrNull-impl(object3));
    }

    public abstract Object takeState$kotlinx_coroutines_core();
}

