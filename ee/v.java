package ee;

import be.a;

public final class v extends a {
    public final z e;

    public v(String s, boolean z, z z1) {
        this.e = z1;
        super(s, z);
    }

    @Override  // be.a
    public long runOnce() {
        this.e.writePing(false, 2, 0);
        return -1L;
    }
}

