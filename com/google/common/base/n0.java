package com.google.common.base;

import java.util.BitSet;

public final class n0 extends y {
    public final char[] c;
    public final boolean d;
    public final long e;

    public n0(char[] arr_c, long v, boolean z, String s) {
        super(s);
        this.c = arr_c;
        this.e = v;
        this.d = z;
    }

    @Override  // com.google.common.base.H
    public final void d(BitSet bitSet0) {
        if(this.d) {
            bitSet0.set(0);
        }
        char[] arr_c = this.c;
        for(int v = 0; v < arr_c.length; ++v) {
            int v1 = arr_c[v];
            if(v1 != 0) {
                bitSet0.set(v1);
            }
        }
    }

    @Override  // com.google.common.base.H
    public boolean matches(char c) {
        if(c == 0) {
            return this.d;
        }
        if(Long.compare(1L, this.e >> c & 1L) == 0) {
            char[] arr_c = this.c;
            int v = arr_c.length - 1;
            int v1 = Integer.rotateLeft(0xCC9E2D51 * c, 15) * 461845907 & v;
            int v2 = v1;
            while(true) {
                int v3 = arr_c[v2];
                if(v3 == 0) {
                    return false;
                }
                if(v3 == c) {
                    return true;
                }
                v2 = v2 + 1 & v;
                if(v2 == v1) {
                    break;
                }
            }
        }
        return false;
    }
}

