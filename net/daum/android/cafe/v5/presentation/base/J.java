package net.daum.android.cafe.v5.presentation.base;

import U7.l;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class j implements h {
    public final h b;
    public final l c;

    public j(h h0, l l0) {
        this.b = h0;
        this.c = l0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        CafeFlow.Companion.mapToCafeFlow..inlined.map.1.2 cafeFlow$Companion$mapToCafeFlow$$inlined$map$1$20 = new CafeFlow.Companion.mapToCafeFlow..inlined.map.1.2(i0, this.c);
        Object object0 = this.b.collect(cafeFlow$Companion$mapToCafeFlow$$inlined$map$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

