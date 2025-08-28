package kotlinx.coroutines;

import kotlin.coroutines.m;

public class l1 extends a {
    public l1(m m0, boolean z) {
        super(m0, true, z);
    }

    @Override  // kotlinx.coroutines.JobSupport
    public final boolean o(Throwable throwable0) {
        P.handleCoroutineException(this.getContext(), throwable0);
        return true;
    }
}

