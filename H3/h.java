package H3;

import j4.Y;
import x3.A;
import x3.C;
import x3.D;

public final class h implements C {
    public final e a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public h(e e0, int v, long v1, long v2) {
        super();
        this.a = e0;
        this.b = v;
        this.c = v1;
        long v3 = (v2 - v1) / ((long)e0.blockSize);
        this.d = v3;
        this.e = Y.scaleLargeTimestamp(v3 * ((long)v), 1000000L, e0.frameRateHz);
    }

    @Override  // x3.C
    public long getDurationUs() {
        return this.e;
    }

    @Override  // x3.C
    public A getSeekPoints(long v) {
        long v1 = Y.constrainValue(((long)this.a.frameRateHz) * v / (((long)this.b) * 1000000L), 0L, this.d - 1L);
        long v2 = Y.scaleLargeTimestamp(v1 * ((long)this.b), 1000000L, this.a.frameRateHz);
        D d0 = new D(v2, ((long)this.a.blockSize) * v1 + this.c);
        return v2 >= v || v1 == this.d - 1L ? new A(d0) : new A(d0, new D(Y.scaleLargeTimestamp((v1 + 1L) * ((long)this.b), 1000000L, this.a.frameRateHz), ((long)this.a.blockSize) * (v1 + 1L) + this.c));
    }

    @Override  // x3.C
    public boolean isSeekable() {
        return true;
    }
}

