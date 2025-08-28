package kotlinx.coroutines.flow.internal;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.channels.C;
import kotlinx.coroutines.flow.i;

public final class u implements i {
    public final C b;

    public u(C c0) {
        super();
        this.b = c0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        Object object1 = this.b.send(object0, d0);
        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }
}

