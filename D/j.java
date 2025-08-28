package d;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class j implements h {
    public final h a;

    public j(g g0) {
        this.a = g0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public final Object collect(i i0, d d0) {
        d.h h0 = new d.h(i0);
        Object object0 = this.a.collect(h0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

