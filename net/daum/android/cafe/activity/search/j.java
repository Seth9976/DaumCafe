package net.daum.android.cafe.activity.search;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class j implements h {
    public final h b;

    public j(h h0) {
        this.b = h0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        SearchActivityViewModel.special..inlined.map.1.2 searchActivityViewModel$special$$inlined$map$1$20 = new SearchActivityViewModel.special..inlined.map.1.2(i0);
        Object object0 = this.b.collect(searchActivityViewModel$special$$inlined$map$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

