package coil.network;

import kotlin.jvm.internal.s;
import okhttp3.w0;

public final class c {
    public static final a Companion;
    public final w0 a;
    public final CacheResponse b;

    static {
        c.Companion = new a(null);
    }

    public c(w0 w00, CacheResponse cacheResponse0, s s0) {
        super();
        this.a = w00;
        this.b = cacheResponse0;
    }

    public final CacheResponse getCacheResponse() {
        return this.b;
    }

    public final w0 getNetworkRequest() {
        return this.a;
    }
}

