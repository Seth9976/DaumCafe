package o2;

import x2.b;
import x2.c;

public final class h extends c {
    public final c d;

    public h(c c0) {
        this.d = c0;
        super();
    }

    public Float getValue(b b0) {
        Float float0 = (Float)this.d.getValue(b0);
        return float0 == null ? null : ((float)(((float)float0) * 2.55f));
    }

    @Override  // x2.c
    public Object getValue(b b0) {
        return this.getValue(b0);
    }
}

