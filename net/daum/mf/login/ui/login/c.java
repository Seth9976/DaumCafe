package net.daum.mf.login.ui.login;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class c implements h {
    public final h b;

    public c(h h0) {
        this.b = h0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        DaumLoginInfoActivity.setupLoginInfo..inlined.filterIsInstance.1.2 daumLoginInfoActivity$setupLoginInfo$$inlined$filterIsInstance$1$20 = new DaumLoginInfoActivity.setupLoginInfo..inlined.filterIsInstance.1.2(i0);
        Object object0 = this.b.collect(daumLoginInfoActivity$setupLoginInfo$$inlined$filterIsInstance$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

