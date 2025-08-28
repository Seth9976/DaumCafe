package net.daum.android.cafe.activity.notice;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.O;
import kotlinx.coroutines.flow.U;
import kotlinx.coroutines.flow.Y;
import kotlinx.coroutines.flow.j;

public final class r {
    public static final int $stable = 8;
    public final O a;
    public final U b;

    public r() {
        super();
        O o0 = Y.MutableSharedFlow$default(0, 0, null, 7, null);
        this.a = o0;
        this.b = j.asSharedFlow(o0);
    }

    public final U getEvents() {
        return this.b;
    }

    public final Object produceEvent(f f0, d d0) {
        Object object0 = this.a.emit(f0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

