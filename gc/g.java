package Gc;

import Hb.e;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.usecase.compat.CafeApiCoroutineConverter;

public final class g extends BaseUseCase {
    public static final int $stable = 8;
    public final CafeApiCoroutineConverter a;
    public final e b;

    public g(CafeApiCoroutineConverter cafeApiCoroutineConverter0, e e0) {
        A.checkNotNullParameter(cafeApiCoroutineConverter0, "converter");
        A.checkNotNullParameter(e0, "api");
        super();
        this.a = cafeApiCoroutineConverter0;
        this.b = e0;
    }

    public final h invoke(String s, String s1) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(s1, "receiverUserId");
        f f0 = new f(this, s, s1);
        return BaseUseCase.toAsyncState$default(this, this.a.invoke(f0), false, 1, null);
    }
}

