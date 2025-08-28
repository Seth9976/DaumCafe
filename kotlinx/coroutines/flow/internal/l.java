package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlinx.coroutines.internal.J;

public final class l extends J {
    public l(m m0, d d0) {
        super(m0, d0);
    }

    // 去混淆评级： 低(20)
    @Override  // kotlinx.coroutines.JobSupport
    public boolean childCancelled(Throwable throwable0) {
        return throwable0 instanceof ChildCancelledException ? true : this.cancelImpl$kotlinx_coroutines_core(throwable0);
    }
}

