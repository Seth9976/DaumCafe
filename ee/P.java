package ee;

import be.a;

public final class p extends a {
    public final q e;
    public final boolean f;
    public final U g;

    public p(String s, boolean z, q q0, boolean z1, U u0) {
        this.e = q0;
        this.f = z1;
        this.g = u0;
        super(s, z);
    }

    @Override  // be.a
    public long runOnce() {
        this.e.applyAndAckSettings(this.f, this.g);
        return -1L;
    }
}

