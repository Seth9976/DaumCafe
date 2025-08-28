package net.daum.android.cafe.v5.domain.usecase;

import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.i;

public final class n implements i {
    public final y b;

    public n(y y0) {
        super();
        this.b = y0;
    }

    public final Object emit(float f, d d0) {
        l l0 = new l(f);
        this.b.trySend-JP2dKIU(l0);
        return L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((Number)object0).floatValue(), d0);
    }
}

