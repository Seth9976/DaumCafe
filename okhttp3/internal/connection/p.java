package okhttp3.internal.connection;

import be.a;

public final class p extends a {
    public final q e;

    public p(q q0, String s) {
        this.e = q0;
        super(s, false, 2, null);
    }

    @Override  // be.a
    public long runOnce() {
        return this.e.cleanup(System.nanoTime());
    }
}

