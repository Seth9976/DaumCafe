package net.daum.android.cafe.v5.data.repository;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.i;

public final class h implements kotlinx.coroutines.flow.h {
    public final kotlinx.coroutines.flow.h b;

    public h(kotlinx.coroutines.flow.h h0) {
        this.b = h0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        CafeCommentsRepositoryImpl.spamComment..inlined.map.1.2 cafeCommentsRepositoryImpl$spamComment$$inlined$map$1$20 = new CafeCommentsRepositoryImpl.spamComment..inlined.map.1.2(i0);
        Object object0 = this.b.collect(cafeCommentsRepositoryImpl$spamComment$$inlined$map$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

