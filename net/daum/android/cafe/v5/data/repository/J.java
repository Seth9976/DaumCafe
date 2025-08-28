package net.daum.android.cafe.v5.data.repository;

import Dc.b;
import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.model.push.NotiData;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;

public final class j implements b, CafeFlow {
    public static final int $stable = 8;
    public final r a;

    public j() {
        super();
        this.a = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object emit(r r0, Object object0, d d0) {
        return CafeFlow.super.emit(r0, object0, d0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object emit(t t0, Object object0, d d0) {
        return CafeFlow.super.emit(t0, object0, d0);
    }

    @Override  // Dc.b
    public h getNotificationEvent() {
        return this.a;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object invoke(t t0) {
        return CafeFlow.super.invoke(t0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object lastValue(r r0) {
        return CafeFlow.super.lastValue(r0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object lastValueOrNull(r r0) {
        return CafeFlow.super.lastValueOrNull(r0);
    }

    @Override  // Dc.b
    public Object setNotificationEvent(NotiData notiData0, d d0) {
        Object object0 = this.emit(this.a, notiData0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public boolean tryEmit(r r0, Object object0) {
        return CafeFlow.super.tryEmit(r0, object0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public boolean tryEmit(t t0, Object object0) {
        return CafeFlow.super.tryEmit(t0, object0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object update(e0 e00, p p0, d d0) {
        return CafeFlow.super.update(e00, p0, d0);
    }
}

