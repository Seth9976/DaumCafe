package androidx.lifecycle;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.i;

public final class n implements i {
    public final y b;

    public n(y y0) {
        super();
        this.b = y0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        Object object1 = this.b.send(object0, d0);
        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }
}

