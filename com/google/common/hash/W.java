package com.google.common.hash;

import com.google.common.base.j0;
import java.util.Arrays;

public final class w extends c {
    public w(t[] arr_t) {
        super(arr_t);
        for(int v = 0; v < arr_t.length; ++v) {
            t t0 = arr_t[v];
            j0.checkArgument(t0.bits() % 8 == 0, "the number of bits (%s) in hashFunction (%s) must be divisible by 8", t0.bits(), t0);
        }
    }

    @Override  // com.google.common.hash.c
    public int bits() {
        t[] arr_t = this.b;
        int v1 = 0;
        for(int v = 0; v < arr_t.length; ++v) {
            v1 += arr_t[v].bits();
        }
        return v1;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof w ? Arrays.equals(this.b, ((w)object0).b) : false;
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(this.b);
    }
}

