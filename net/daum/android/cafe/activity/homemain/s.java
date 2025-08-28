package net.daum.android.cafe.activity.homemain;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class s implements h {
    public final h b;

    public s(h h0) {
        this.b = h0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        HomeMainActivityViewModel.special..inlined.observeEvents.1.2 homeMainActivityViewModel$special$$inlined$observeEvents$1$20 = new HomeMainActivityViewModel.special..inlined.observeEvents.1.2(i0);
        Object object0 = this.b.collect(homeMainActivityViewModel$special$$inlined$observeEvents$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

