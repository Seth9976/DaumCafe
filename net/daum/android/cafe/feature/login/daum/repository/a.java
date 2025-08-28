package net.daum.android.cafe.feature.login.daum.repository;

import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class a implements h {
    public final h b;

    public a(h h0) {
        this.b = h0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        DaumLoginRepositoryImpl.special..inlined.filterIsInstance.1.2 daumLoginRepositoryImpl$special$$inlined$filterIsInstance$1$20 = new DaumLoginRepositoryImpl.special..inlined.filterIsInstance.1.2(i0);
        Object object0 = this.b.collect(daumLoginRepositoryImpl$special$$inlined$filterIsInstance$1$20, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

