package kotlinx.coroutines;

import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlinx.coroutines.internal.J;

public final class m1 extends J {
    public m1(m m0, d d0) {
        super(m0, d0);
    }

    @Override  // kotlinx.coroutines.JobSupport
    public boolean childCancelled(Throwable throwable0) {
        return false;
    }
}

