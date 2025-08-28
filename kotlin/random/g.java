package kotlin.random;

import B.e;
import P7.c;
import kotlin.jvm.internal.A;

public abstract class g {
    public static final Random.Default Default;
    private static final g defaultRandom;

    static {
        g.Default = new Random.Default(null);
        g.defaultRandom = c.IMPLEMENTATIONS.defaultPlatformRandom();
    }

    public g() {
        super();
    }

    public abstract int nextBits(int arg1);

    public boolean nextBoolean() {
        return this.nextBits(1) != 0;
    }

    public byte[] nextBytes(int v) {
        return this.nextBytes(new byte[v]);
    }

    public byte[] nextBytes(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "array");
        return this.nextBytes(arr_b, 0, arr_b.length);
    }

    public byte[] nextBytes(byte[] arr_b, int v, int v1) {
        A.checkNotNullParameter(arr_b, "array");
        if(v < 0 || v > arr_b.length || v1 < 0 || v1 > arr_b.length) {
            throw new IllegalArgumentException(e.r(e.t(v, v1, "fromIndex (", ") or toIndex (", ") are out of range: 0.."), arr_b.length, '.').toString());
        }
        if(v > v1) {
            throw new IllegalArgumentException(("fromIndex (" + v + ") must be not greater than toIndex (" + v1 + ").").toString());
        }
        int v2 = (v1 - v) / 4;
        for(int v4 = 0; v4 < v2; ++v4) {
            int v5 = this.nextInt();
            arr_b[v] = (byte)v5;
            arr_b[v + 1] = (byte)(v5 >>> 8);
            arr_b[v + 2] = (byte)(v5 >>> 16);
            arr_b[v + 3] = (byte)(v5 >>> 24);
            v += 4;
        }
        int v6 = v1 - v;
        int v7 = this.nextBits(v6 * 8);
        for(int v3 = 0; v3 < v6; ++v3) {
            arr_b[v + v3] = (byte)(v7 >>> v3 * 8);
        }
        return arr_b;
    }

    public static byte[] nextBytes$default(g g0, byte[] arr_b, int v, int v1, int v2, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: nextBytes");
        }
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = arr_b.length;
        }
        return g0.nextBytes(arr_b, v, v1);
    }

    public double nextDouble() {
        return f.doubleFromParts(this.nextBits(26), this.nextBits(27));
    }

    public double nextDouble(double f) {
        return this.nextDouble(0.0, f);
    }

    public double nextDouble(double f, double f1) {
        double f4;
        h.checkRangeBounds(f, f1);
        double f2 = f1 - f;
        if(Double.isInfinite(f2) && Math.abs(f) <= 1.797693E+308 && Math.abs(f1) <= 1.797693E+308) {
            double f3 = (f1 / 2.0 - f / 2.0) * this.nextDouble();
            f4 = f + f3 + f3;
            return f4 >= f1 ? Math.nextAfter(f1, -Infinity) : f4;
        }
        f4 = f + this.nextDouble() * f2;
        return f4 >= f1 ? Math.nextAfter(f1, -Infinity) : f4;
    }

    public float nextFloat() {
        return ((float)this.nextBits(24)) / 16777216.0f;
    }

    public int nextInt() {
        return this.nextBits(0x20);
    }

    public int nextInt(int v) {
        return this.nextInt(0, v);
    }

    public int nextInt(int v, int v1) {
        int v5;
        int v3;
        h.checkRangeBounds(v, v1);
        int v2 = v1 - v;
        if(v2 <= 0 && v2 != 0x80000000) {
            do {
                v3 = this.nextInt();
            }
            while(v > v3 || v3 >= v1);
            return v3;
        }
        if((-v2 & v2) == v2) {
            return v + this.nextBits(h.fastLog2(v2));
        }
        do {
            int v4 = this.nextInt();
            v5 = (v4 >>> 1) % v2;
        }
        while(v2 - 1 + ((v4 >>> 1) - v5) < 0);
        return v + v5;
    }

    public long nextLong() {
        return (((long)this.nextInt()) << 0x20) + ((long)this.nextInt());
    }

    public long nextLong(long v) {
        return this.nextLong(0L, v);
    }

    public long nextLong(long v, long v1) {
        long v5;
        long v4;
        h.checkRangeBounds(v, v1);
        long v2 = v1 - v;
        if(v2 > 0L) {
            if(Long.compare(-v2 & v2, v2) == 0) {
                if(((int)v2) != 0) {
                    return v + (((long)this.nextBits(h.fastLog2(((int)v2)))) & 0xFFFFFFFFL);
                }
                return ((int)(v2 >>> 0x20)) == 1 ? v + (((long)this.nextInt()) & 0xFFFFFFFFL) : v + ((((long)this.nextBits(h.fastLog2(((int)(v2 >>> 0x20))))) << 0x20) + (((long)this.nextInt()) & 0xFFFFFFFFL));
            }
            do {
                long v3 = this.nextLong();
                v4 = (v3 >>> 1) % v2;
            }
            while(v2 - 1L + ((v3 >>> 1) - v4) < 0L);
            return v + v4;
        }
        do {
            v5 = this.nextLong();
        }
        while(v > v5 || v5 >= v1);
        return v5;
    }
}

