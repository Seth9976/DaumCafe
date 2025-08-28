package d;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class e implements h {
    public final h a;

    public e(e0 e00) {
        this.a = e00;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public final Object collect(i i0, d d0) {
        d.d d1 = new d.d(i0);
        Object object0 = this.a.collect(d1, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

