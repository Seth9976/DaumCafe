package net.daum.android.cafe.v5.domain.feature;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class q implements h {
    public final h b;

    public q(h h0) {
        this.b = h0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        SuggestShotQueriesFeature.collect..inlined.filter.1.2 suggestShotQueriesFeature$collect$$inlined$filter$1$20 = new SuggestShotQueriesFeature.collect..inlined.filter.1.2(i0);
        Object object0 = this.b.collect(suggestShotQueriesFeature$collect$$inlined$filter$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

