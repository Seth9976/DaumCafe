package com.google.common.primitives;

import java.math.BigInteger;

public abstract class w {
    public static final long[] a;
    public static final int[] b;
    public static final int[] c;

    static {
        w.a = new long[37];
        w.b = new int[37];
        w.c = new int[37];
        BigInteger bigInteger0 = new BigInteger("10000000000000000", 16);
        for(int v = 2; v <= 36; ++v) {
            w.a[v] = x.divide(-1L, v);
            w.b[v] = (int)x.remainder(-1L, v);
            w.c[v] = bigInteger0.toString(v).length() - 1;
        }
    }
}

