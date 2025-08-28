package Gc;

import G9.a;
import Hb.w;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.usecase.compat.CafeApiCoroutineConverter;

public final class d extends BaseUseCase {
    public static final int $stable = 8;
    public final CafeApiCoroutineConverter a;
    public final w b;

    public d(CafeApiCoroutineConverter cafeApiCoroutineConverter0, w w0) {
        A.checkNotNullParameter(cafeApiCoroutineConverter0, "converter");
        A.checkNotNullParameter(w0, "api");
        super();
        this.a = cafeApiCoroutineConverter0;
        this.b = w0;
    }

    public final h invoke(String s) {
        A.checkNotNullParameter(s, "permLink");
        a a0 = new a(2, this, s);
        return BaseUseCase.toAsyncState$default(this, this.a.invoke(a0), false, 1, null);
    }
}

