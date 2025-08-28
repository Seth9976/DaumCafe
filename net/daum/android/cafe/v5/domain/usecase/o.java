package net.daum.android.cafe.v5.domain.usecase;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class o implements h {
    public final h b;
    public final long c;

    public o(h h0, long v) {
        this.b = h0;
        this.c = v;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        TimerUseCase.timer..inlined.map.1.2 timerUseCase$timer$$inlined$map$1$20 = new TimerUseCase.timer..inlined.map.1.2(i0, this.c);
        Object object0 = this.b.collect(timerUseCase$timer$$inlined$map$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

