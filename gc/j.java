package Gc;

import Hb.e;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.usecase.compat.CafeApiCoroutineConverter;

public final class j extends BaseUseCase {
    public static final int $stable = 8;
    public final CafeApiCoroutineConverter a;
    public final e b;

    public j(CafeApiCoroutineConverter cafeApiCoroutineConverter0, e e0) {
        A.checkNotNullParameter(cafeApiCoroutineConverter0, "converter");
        A.checkNotNullParameter(e0, "api");
        super();
        this.a = cafeApiCoroutineConverter0;
        this.b = e0;
    }

    public final h invoke() {
        i i0 = new i(this, 0);
        return BaseUseCase.toAsyncState$default(this, this.a.invoke(i0), false, 1, null);
    }
}

