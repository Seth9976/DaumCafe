package net.daum.android.cafe.feature.login.daum.repository;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class c implements h {
    public final h b;
    public final DaumLoginRepositoryImpl c;

    public c(h h0, DaumLoginRepositoryImpl daumLoginRepositoryImpl0) {
        this.b = h0;
        this.c = daumLoginRepositoryImpl0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        DaumLoginRepositoryImpl.special..inlined.map.2.2 daumLoginRepositoryImpl$special$$inlined$map$2$20 = new DaumLoginRepositoryImpl.special..inlined.map.2.2(i0, this.c);
        Object object0 = this.b.collect(daumLoginRepositoryImpl$special$$inlined$map$2$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

