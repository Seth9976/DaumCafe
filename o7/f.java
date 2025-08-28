package O7;

import kotlin.coroutines.d;
import kotlin.jvm.internal.A;

public abstract class f {
    public static final d probeCoroutineCreated(d d0) {
        A.checkNotNullParameter(d0, "completion");
        return d0;
    }

    public static final void probeCoroutineResumed(d d0) {
        A.checkNotNullParameter(d0, "frame");
    }

    public static final void probeCoroutineSuspended(d d0) {
        A.checkNotNullParameter(d0, "frame");
    }
}

