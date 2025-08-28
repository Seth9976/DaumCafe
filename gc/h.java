package Gc;

import G9.a;
import Hb.e;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.usecase.compat.CafeApiCoroutineConverter;

public final class h extends BaseUseCase {
    public static final int $stable = 8;
    public final CafeApiCoroutineConverter a;
    public final e b;

    public h(CafeApiCoroutineConverter cafeApiCoroutineConverter0, e e0) {
        A.checkNotNullParameter(cafeApiCoroutineConverter0, "converter");
        A.checkNotNullParameter(e0, "api");
        super();
        this.a = cafeApiCoroutineConverter0;
        this.b = e0;
    }

    public final kotlinx.coroutines.flow.h invoke(String s) {
        A.checkNotNullParameter(s, "grpId");
        a a0 = new a(3, this, s);
        return BaseUseCase.toAsyncState$default(this, this.a.invoke(a0), false, 1, null);
    }
}

