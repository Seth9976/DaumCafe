package okhttp3.internal.connection;

import okio.g;

public final class i extends g {
    public final j l;

    public i(j j0) {
        this.l = j0;
        super();
    }

    @Override  // okio.g
    public final void b() {
        this.l.cancel();
    }
}

