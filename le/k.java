package le;

import be.a;

public final class k extends a {
    public final l e;

    public k(String s, boolean z, l l0) {
        this.e = l0;
        super(s, z);
    }

    @Override  // be.a
    public long runOnce() {
        this.e.cancel();
        return -1L;
    }
}

