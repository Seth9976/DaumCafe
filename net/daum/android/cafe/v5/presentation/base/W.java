package net.daum.android.cafe.v5.presentation.base;

import U7.l;
import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.v5.presentation.screen.composable.foundation.lazy.PagingLoadType;

public final class w implements i {
    public final CafeStateStoreFlow b;
    public final l c;
    public final PagingLoadType d;

    public w(CafeStateStoreFlow cafeStateStoreFlow0, l l0, PagingLoadType pagingLoadType0) {
        super();
        this.b = cafeStateStoreFlow0;
        this.c = l0;
        this.d = pagingLoadType0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((W)object0), d0);
    }

    public final Object emit(W w0, d d0) {
        this.b.getStateStore().setState(new D(this.c, 1, w0, this.d));
        return L.INSTANCE;
    }
}

