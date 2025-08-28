package Qb;

import ce.i;
import kotlin.jvm.internal.A;
import okhttp3.D0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.h0;
import okhttp3.w0;

public final class w implements h0 {
    public static final int $stable;

    public w() {
        super();
    }

    @Override  // okhttp3.h0
    public D0 intercept(e0 e00) {
        A.checkNotNullParameter(e00, "chain");
        w0 w00 = ((i)e00).request();
        d0 d00 = w00.url();
        if(!d00.isHttps()) {
            d0 d01 = d00.newBuilder().scheme("https").build();
            return ((i)e00).proceed(w00.newBuilder().url(d01).build());
        }
        return ((i)e00).proceed(w00);
    }
}

