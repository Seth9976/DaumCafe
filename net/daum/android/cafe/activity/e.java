package net.daum.android.cafe.activity;

import kotlin.L;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.U;
import kotlinx.coroutines.flow.h;

public class e {
    public static final int $stable = 8;
    public final d a;

    public e(d d0) {
        A.checkNotNullParameter(d0, "eventBus");
        super();
        this.a = d0;
    }

    public final d getEventBus() {
        return this.a;
    }

    public final h observeEvents() {
        U u0 = this.getEventBus().getEvents();
        A.needClassReification();
        return new CafeEventFeature.observeEvents..inlined.filterIsInstance.1(u0);
    }

    public final Object produceEvent(c c0, kotlin.coroutines.d d0) {
        Object object0 = this.a.produceEvent(c0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

