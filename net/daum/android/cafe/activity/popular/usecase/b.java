package net.daum.android.cafe.activity.popular.usecase;

import Gc.i;
import Ia.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.usecase.compat.CafeApiCoroutineConverter;

public final class b extends BaseUseCase {
    public static final int $stable = 8;
    public final CafeApiCoroutineConverter a;
    public final a b;

    public b(CafeApiCoroutineConverter cafeApiCoroutineConverter0, a a0) {
        A.checkNotNullParameter(cafeApiCoroutineConverter0, "converter");
        A.checkNotNullParameter(a0, "popularApi");
        super();
        this.a = cafeApiCoroutineConverter0;
        this.b = a0;
    }

    public final h invoke() {
        i i0 = new i(this, 2);
        return BaseUseCase.toAsyncState$default(this, this.a.invoke(i0), false, 1, null);
    }
}

