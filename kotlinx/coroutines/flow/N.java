package kotlinx.coroutines.flow;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.channels.c;

public final class n implements h {
    public final c b;

    public n(c c0) {
        this.b = c0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        Object object0 = j.emitAll(i0, this.b.openSubscription(), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

