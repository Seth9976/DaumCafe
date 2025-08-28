package net.daum.android.cafe.external.retrofit;

import ce.i;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.usecase.compat.CafeErrorCompatException;
import okhttp3.D0;
import okhttp3.e0;
import okhttp3.h0;

public final class b implements h0 {
    public static final int $stable;

    public b() {
        super();
    }

    @Override  // okhttp3.h0
    public D0 intercept(e0 e00) {
        A.checkNotNullParameter(e00, "chain");
        try {
            return ((i)e00).proceed(((i)e00).request());
        }
        catch(Exception exception0) {
            throw new CafeErrorCompatException(exception0, true);
        }
    }
}

