package kotlinx.coroutines;

import kotlin.L;
import kotlin.coroutines.d;

public final class j1 extends S0 {
    public final d e;

    public j1(d d0) {
        super();
        this.e = d0;
    }

    @Override  // kotlinx.coroutines.S0
    public void invoke(Throwable throwable0) {
        this.e.resumeWith(L.INSTANCE);
    }
}

