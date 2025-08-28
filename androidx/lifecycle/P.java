package androidx.lifecycle;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.i;

public final class p implements i {
    public final T b;

    public p(T t0) {
        super();
        this.b = t0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        Object object1 = ((LiveDataScopeImpl)this.b).emit(object0, d0);
        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }
}

