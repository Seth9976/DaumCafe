package com.google.common.hash;

import com.google.common.base.j0;
import com.google.common.primitives.l;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLongArray;

public final class k {
    public final AtomicLongArray a;
    public final J b;

    public k(long v) {
        super();
        j0.checkArgument(v > 0L, "data length is zero!");
        this.a = new AtomicLongArray(l.checkedCast(com.google.common.math.k.divide(v, 0x40L, RoundingMode.CEILING)));
        this.b = M.create();
    }

    public k(long[] arr_v) {
        super();
        j0.checkArgument(arr_v.length > 0, "data length is zero!");
        this.a = new AtomicLongArray(arr_v);
        this.b = M.create();
        long v1 = 0L;
        for(int v = 0; v < arr_v.length; ++v) {
            v1 += (long)Long.bitCount(arr_v[v]);
        }
        this.b.add(v1);
    }

    public final long a() {
        return ((long)this.a.length()) * 0x40L;
    }

    public final boolean b(long v) {
        return (1L << ((int)v) & this.a.get(((int)(v >>> 6)))) != 0L;
    }

    public final void c(int v, long v1) {
        while(true) {
            long v2 = this.a.get(v);
            long v3 = v2 | v1;
            if(v2 == v3) {
                break;
            }
            if(this.a.compareAndSet(v, v2, v3)) {
                this.b.add(((long)(Long.bitCount(v3) - Long.bitCount(v2))));
                return;
            }
        }
    }

    public final boolean d(long v) {
        if(this.b(v)) {
            return false;
        }
        do {
            long v1 = this.a.get(((int)(v >>> 6)));
            long v2 = v1 | 1L << ((int)v);
            if(v1 == v2) {
                return false;
            }
        }
        while(!this.a.compareAndSet(((int)(v >>> 6)), v1, v2));
        this.b.increment();
        return true;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof k ? Arrays.equals(k.toPlainArray(this.a), k.toPlainArray(((k)object0).a)) : false;
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(k.toPlainArray(this.a));
    }

    public static long[] toPlainArray(AtomicLongArray atomicLongArray0) {
        int v = atomicLongArray0.length();
        long[] arr_v = new long[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_v[v1] = atomicLongArray0.get(v1);
        }
        return arr_v;
    }
}

