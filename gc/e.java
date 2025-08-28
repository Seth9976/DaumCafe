package Gc;

import Hb.w;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.data.repository.b;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.usecase.compat.CafeApiCoroutineConverter;

public final class e extends BaseUseCase {
    public static final int $stable = 8;
    public final CafeApiCoroutineConverter a;
    public final w b;

    public e(CafeApiCoroutineConverter cafeApiCoroutineConverter0, w w0) {
        A.checkNotNullParameter(cafeApiCoroutineConverter0, "converter");
        A.checkNotNullParameter(w0, "repository");
        super();
        this.a = cafeApiCoroutineConverter0;
        this.b = w0;
    }

    public final h invoke(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(s2, "dataId");
        b b0 = new b(s, s1, s2, 5, this);
        return BaseUseCase.toAsyncState$default(this, this.a.invoke(b0), false, 1, null);
    }
}

