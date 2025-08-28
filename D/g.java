package d;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class g implements h {
    public final h a;

    public g(h h0) {
        this.a = h0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public final Object collect(i i0, d d0) {
        f f0 = new f(i0);
        Object object0 = this.a.collect(f0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

