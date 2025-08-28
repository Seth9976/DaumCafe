package okhttp3.internal.connection;

import le.g;
import okio.n;

public final class m extends g {
    public final e e;

    public m(n n0, okio.m m0, e e0) {
        this.e = e0;
        super(true, n0, m0);
    }

    @Override
    public void close() {
        this.e.bodyComplete(-1L, true, true, null);
    }
}

