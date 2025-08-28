package net.daum.android.cafe.v5.presentation.base;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class z implements h {
    public final h b;
    public final p c;

    public z(h h0, p p0) {
        this.b = h0;
        this.c = p0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        CafeStateStoreFlow.mapIfLoading..inlined.map.1.2 cafeStateStoreFlow$mapIfLoading$$inlined$map$1$20 = new CafeStateStoreFlow.mapIfLoading..inlined.map.1.2(i0, this.c);
        Object object0 = this.b.collect(cafeStateStoreFlow$mapIfLoading$$inlined$map$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

