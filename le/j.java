package le;

import be.a;

public final class j extends a {
    public final l e;
    public final long f;

    public j(String s, l l0, long v) {
        this.e = l0;
        this.f = v;
        super(s, false, 2, null);
    }

    @Override  // be.a
    public long runOnce() {
        this.e.writePingFrame$okhttp();
        return this.f;
    }
}

