package net.daum.android.cafe.v5.presentation.base;

import U7.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class y implements h {
    public final h b;
    public final q c;

    public y(h h0, q q0) {
        this.b = h0;
        this.c = q0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        CafeStateStoreFlow.mapIfError..inlined.map.1.2 cafeStateStoreFlow$mapIfError$$inlined$map$1$20 = new CafeStateStoreFlow.mapIfError..inlined.map.1.2(i0, this.c);
        Object object0 = this.b.collect(cafeStateStoreFlow$mapIfError$$inlined$map$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

