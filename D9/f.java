package D9;

import A7.g;

public final class f implements g {
    public final l b;
    public final long c;

    public f(l l0, long v) {
        super();
        this.b = l0;
        this.c = v;
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        Long long0 = (Long)object0;
        l l0 = this.b;
        if(this.c == l0.f) {
            l0.f = 0L;
        }
    }
}

