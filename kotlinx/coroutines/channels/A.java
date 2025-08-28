package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.m;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.P;
import kotlinx.coroutines.Y;
import kotlinx.coroutines.y0;

public class a extends l implements b {
    public a(m m0, k k0, boolean z) {
        super(m0, k0, false, z);
        this.p(((N0)m0.get(N0.Key)));
    }

    @Override  // kotlinx.coroutines.JobSupport
    public final boolean o(Throwable throwable0) {
        P.handleCoroutineException(this.getContext(), throwable0);
        return true;
    }

    @Override  // kotlinx.coroutines.JobSupport
    public final void u(Throwable throwable0) {
        CancellationException cancellationException0 = null;
        if(throwable0 != null) {
            if(throwable0 instanceof CancellationException) {
                cancellationException0 = (CancellationException)throwable0;
            }
            if(cancellationException0 == null) {
                cancellationException0 = y0.CancellationException((Y.getClassSimpleName(this) + " was cancelled"), throwable0);
            }
        }
        this.e.cancel(cancellationException0);
    }
}

