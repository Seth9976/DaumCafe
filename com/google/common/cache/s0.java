package com.google.common.cache;

import sun.misc.Unsafe;

public final class s0 {
    public volatile long a;
    public static final Unsafe b;
    public static final long c;

    static {
        try {
            Unsafe unsafe0 = Striped64.getUnsafe();
            s0.b = unsafe0;
            s0.c = unsafe0.objectFieldOffset(s0.class.getDeclaredField("a"));
        }
        catch(Exception exception0) {
            throw new Error(exception0);
        }
    }

    public s0(long v) {
        super();
        this.a = v;
    }

    public final boolean a(long v, long v1) {
        return s0.b.compareAndSwapLong(this, s0.c, v, v1);
    }
}

