package kotlinx.coroutines.rx2;

import F7.a;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.m;
import kotlinx.coroutines.P;

public abstract class g {
    public static final void handleUndeliverableException(Throwable throwable0, m m0) {
        if(throwable0 instanceof CancellationException) {
            return;
        }
        try {
            a.onError(throwable0);
        }
        catch(Throwable throwable1) {
            kotlin.g.addSuppressed(throwable0, throwable1);
            P.handleCoroutineException(m0, throwable0);
        }
    }
}

