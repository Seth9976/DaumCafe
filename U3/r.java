package U3;

import j4.Y;

public abstract class r {
    public final i a;
    public final long b;
    public final long c;

    public r(i i0, long v, long v1) {
        super();
        this.a = i0;
        this.b = v;
        this.c = v1;
    }

    public i getInitialization(l l0) {
        return this.a;
    }

    public long getPresentationTimeOffsetUs() {
        return Y.scaleLargeTimestamp(this.c, 1000000L, this.b);
    }
}

