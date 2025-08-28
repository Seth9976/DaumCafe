package net.daum.android.cafe.v5.data.repository;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class n implements h {
    public final h b;

    public n(h h0) {
        this.b = h0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        CafeReadUnreadHistoryRepositoryImpl.getPostLastCommentId..inlined.map.1.2 cafeReadUnreadHistoryRepositoryImpl$getPostLastCommentId$$inlined$map$1$20 = new CafeReadUnreadHistoryRepositoryImpl.getPostLastCommentId..inlined.map.1.2(i0);
        Object object0 = this.b.collect(cafeReadUnreadHistoryRepositoryImpl$getPostLastCommentId$$inlined$map$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

