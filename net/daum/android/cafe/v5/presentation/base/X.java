package net.daum.android.cafe.v5.presentation.base;

import U7.l;
import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.activity.setting.keyword.j;

public final class x implements i {
    public final CafeStateStoreFlow b;
    public final l c;

    public x(CafeStateStoreFlow cafeStateStoreFlow0, l l0) {
        super();
        this.b = cafeStateStoreFlow0;
        this.c = l0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((W)object0), d0);
    }

    public final Object emit(W w0, d d0) {
        this.b.getStateStore().setState(new j(6, this.c, w0));
        return L.INSTANCE;
    }
}

