package com.google.common.graph;

import com.google.common.collect.h;
import java.util.ArrayDeque;

public final class j extends h {
    public final ArrayDeque d;
    public final ArrayDeque e;
    public final com.bumptech.glide.h f;

    public j(com.bumptech.glide.h h0, ArrayDeque arrayDeque0, ArrayDeque arrayDeque1) {
        this.f = h0;
        this.d = arrayDeque0;
        this.e = arrayDeque1;
        super();
    }

    @Override  // com.google.common.collect.h
    public final Object computeNext() {
        if(this.f.j0(this.d) != null) {
            throw null;
        }
        ArrayDeque arrayDeque0 = this.e;
        if(!arrayDeque0.isEmpty()) {
            return arrayDeque0.pop();
        }
        this.a();
        return null;
    }
}

