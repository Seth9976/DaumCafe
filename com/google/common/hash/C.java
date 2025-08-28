package com.google.common.hash;

import com.google.common.base.j0;

public abstract class c extends d {
    public final t[] b;

    public c(t[] arr_t) {
        super();
        for(int v = 0; v < arr_t.length; ++v) {
            j0.checkNotNull(arr_t[v]);
        }
        this.b = arr_t;
    }

    @Override  // com.google.common.hash.d
    public abstract int bits();

    @Override  // com.google.common.hash.d
    public u newHasher() {
        t[] arr_t = this.b;
        u[] arr_u = new u[arr_t.length];
        for(int v = 0; v < arr_t.length; ++v) {
            arr_u[v] = arr_t[v].newHasher();
        }
        return new b(this, arr_u);
    }

    @Override  // com.google.common.hash.d
    public u newHasher(int v) {
        j0.checkArgument(v >= 0);
        t[] arr_t = this.b;
        u[] arr_u = new u[arr_t.length];
        for(int v1 = 0; v1 < arr_t.length; ++v1) {
            arr_u[v1] = arr_t[v1].newHasher(v);
        }
        return new b(this, arr_u);
    }
}

