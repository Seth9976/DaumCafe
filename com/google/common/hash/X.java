package com.google.common.hash;

public final class x {
    public long a;

    public x(long v) {
        super();
        this.a = v;
    }

    public double nextDouble() {
        long v = this.a * 0x27BB2EE687B0B0FDL + 1L;
        this.a = v;
        return ((double)(((int)(v >>> 33)) + 1)) / 2147483648.0;
    }
}

