package Qb;

import ce.i;
import kotlin.jvm.internal.A;
import okhttp3.C0;
import okhttp3.D0;
import okhttp3.H0;
import okhttp3.e0;
import okhttp3.h0;
import okhttp3.w0;

public final class n implements h0 {
    @Override  // okhttp3.h0
    public final D0 intercept(e0 e00) {
        A.checkNotNullParameter(e00, "chain");
        w0 w00 = ((i)e00).request();
        D0 d00 = ((i)e00).proceed(w00);
        q q0 = new q();
        C0 c00 = d00.newBuilder();
        H0 h00 = d00.body();
        A.checkNotNull(h00);
        return c00.body(new s(w00.url(), h00, q0)).build();
    }
}

