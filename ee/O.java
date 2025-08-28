package ee;

import be.a;

public final class o extends a {
    public final z e;
    public final int f;
    public final int g;

    public o(String s, boolean z, z z1, int v, int v1) {
        this.e = z1;
        this.f = v;
        this.g = v1;
        super(s, z);
    }

    @Override  // be.a
    public long runOnce() {
        this.e.writePing(true, this.f, this.g);
        return -1L;
    }
}

