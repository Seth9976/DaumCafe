package net.daum.android.cafe.v5.data.local;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class b implements h {
    public final h b;
    public final CafeDataStore c;

    public b(h h0, CafeDataStore cafeDataStore0) {
        this.b = h0;
        this.c = cafeDataStore0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        CafeDataStore.getInitInfo..inlined.map.1.2 cafeDataStore$getInitInfo$$inlined$map$1$20 = new CafeDataStore.getInitInfo..inlined.map.1.2(i0, this.c);
        Object object0 = this.b.collect(cafeDataStore$getInitInfo$$inlined$map$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

