package net.daum.android.cafe.v5.presentation.base;

import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.i;

public final class v implements i {
    public final CafeStateStoreFlow b;

    public v(CafeStateStoreFlow cafeStateStoreFlow0) {
        super();
        this.b = cafeStateStoreFlow0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((W)object0), d0);
    }

    public final Object emit(W w0, d d0) {
        this.b.getStateStore().setState(new S(w0, 2));
        return L.INSTANCE;
    }
}

