package d;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class o implements h {
    public final h a;

    public o(h h0) {
        this.a = h0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public final Object collect(i i0, d d0) {
        m m0 = new m(i0);
        Object object0 = this.a.collect(m0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

