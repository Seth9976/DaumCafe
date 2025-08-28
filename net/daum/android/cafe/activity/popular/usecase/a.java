package net.daum.android.cafe.activity.popular.usecase;

import Gc.i;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.usecase.compat.CafeApiCoroutineConverter;

public final class a extends BaseUseCase {
    public static final int $stable = 8;
    public final CafeApiCoroutineConverter a;
    public final Ia.a b;

    public a(CafeApiCoroutineConverter cafeApiCoroutineConverter0, Ia.a a0) {
        A.checkNotNullParameter(cafeApiCoroutineConverter0, "converter");
        A.checkNotNullParameter(a0, "popularApi");
        super();
        this.a = cafeApiCoroutineConverter0;
        this.b = a0;
    }

    public final h invoke() {
        i i0 = new i(this, 1);
        return BaseUseCase.toAsyncState$default(this, this.a.invoke(i0), false, 1, null);
    }
}

