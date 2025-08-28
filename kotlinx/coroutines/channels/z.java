package kotlinx.coroutines.channels;

import kotlinx.coroutines.C1;
import kotlinx.coroutines.internal.K;
import kotlinx.coroutines.s;

public final class z implements C1 {
    public final s cont;

    public z(s s0) {
        super();
        this.cont = s0;
    }

    @Override  // kotlinx.coroutines.C1
    public void invokeOnCancellation(K k0, int v) {
        this.cont.invokeOnCancellation(k0, v);
    }
}

