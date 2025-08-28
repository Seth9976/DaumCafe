package net.daum.android.cafe.v5.domain.feature;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.data.local.CafeDataStore;

public final class o {
    public static final int $stable = 8;
    public final CafeDataStore a;

    public o(CafeDataStore cafeDataStore0) {
        A.checkNotNullParameter(cafeDataStore0, "dataStore");
        super();
        this.a = cafeDataStore0;
    }

    public final h get() {
        return this.a.getSignatureFlow();
    }

    public final Object set(String s, d d0) {
        Object object0 = this.a.setSignature(s, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

