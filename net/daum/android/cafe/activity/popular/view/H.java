package net.daum.android.cafe.activity.popular.view;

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
        PopularFragmentViewModel.special..inlined.observeEvents.1.2 popularFragmentViewModel$special$$inlined$observeEvents$1$20 = new PopularFragmentViewModel.special..inlined.observeEvents.1.2(i0);
        Object object0 = this.b.collect(popularFragmentViewModel$special$$inlined$observeEvents$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

