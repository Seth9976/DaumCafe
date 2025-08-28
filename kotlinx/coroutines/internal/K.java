package kotlinx.coroutines.internal;

import kotlin.coroutines.m;
import kotlin.g;
import kotlinx.coroutines.N;
import kotlinx.coroutines.P;

public abstract class k {
    public static final void handleUncaughtCoroutineException(m m0, Throwable throwable0) {
        for(Object object0: j.getPlatformExceptionHandlers()) {
            N n0 = (N)object0;
            try {
                n0.handleException(m0, throwable0);
            }
            catch(ExceptionSuccessfullyProcessed unused_ex) {
                return;
            }
            catch(Throwable throwable1) {
                j.propagateExceptionFinalResort(P.handlerException(throwable0, throwable1));
            }
        }
        try {
            g.addSuppressed(throwable0, new DiagnosticCoroutineContextException(m0));
        }
        catch(Throwable unused_ex) {
        }
        j.propagateExceptionFinalResort(throwable0);
    }
}

