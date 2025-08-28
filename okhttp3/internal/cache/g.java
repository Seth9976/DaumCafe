package okhttp3.internal.cache;

import okhttp3.D0;
import okhttp3.w0;

public final class g {
    public static final e Companion;
    public final w0 a;
    public final D0 b;

    static {
        g.Companion = new e(null);
    }

    public g(w0 w00, D0 d00) {
        super();
        this.a = w00;
        this.b = d00;
    }

    public final D0 getCacheResponse() {
        return this.b;
    }

    public final w0 getNetworkRequest() {
        return this.a;
    }
}

