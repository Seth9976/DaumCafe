package net.daum.android.cafe.v5.domain.usecase.compat;

import Gc.i;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class e extends BaseUseCase {
    public static final int $stable = 8;
    public final CafeApiCoroutineConverter a;
    public final Hb.e b;

    public e(CafeApiCoroutineConverter cafeApiCoroutineConverter0, Hb.e e0) {
        A.checkNotNullParameter(cafeApiCoroutineConverter0, "converter");
        A.checkNotNullParameter(e0, "cafeApi");
        super();
        this.a = cafeApiCoroutineConverter0;
        this.b = e0;
    }

    public final Hb.e getCafeApi() {
        return this.b;
    }

    public final CafeApiCoroutineConverter getConverter() {
        return this.a;
    }

    public final h invoke() {
        i i0 = new i(this, 4);
        return BaseUseCase.toAsyncState$default(this, this.a.invoke(i0), false, 1, null);
    }
}

