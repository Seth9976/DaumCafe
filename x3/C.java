package x3;

import j4.Y;

public final class c {
    public final long a;
    public final long b;
    public final long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;

    public c(long v, long v1, long v2, long v3, long v4, long v5, long v6) {
        super();
        this.a = v;
        this.b = v1;
        this.d = v2;
        this.e = v3;
        this.f = v4;
        this.g = v5;
        this.c = v6;
        this.h = c.a(v1, v2, v3, v4, v5, v6);
    }

    public static long a(long v, long v1, long v2, long v3, long v4, long v5) {
        if(v3 + 1L < v4 && v1 + 1L < v2) {
            long v6 = (long)(((float)(v - v1)) * (((float)(v4 - v3)) / ((float)(v2 - v1))));
            return Y.constrainValue(v6 + v3 - v5 - v6 / 20L, v3, v4 - 1L);
        }
        return v3;
    }
}

