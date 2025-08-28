package net.daum.android.cafe.v5.presentation.screen.drawer.composable;

import java.util.List;
import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.i;

public final class c implements i {
    public final a b;

    public c(a a0) {
        super();
        this.b = a0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((List)object0), d0);
    }

    public final Object emit(List list0, d d0) {
        this.b.setFilteredList(list0);
        return L.INSTANCE;
    }
}

