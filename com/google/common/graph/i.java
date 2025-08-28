package com.google.common.graph;

import com.google.common.collect.h;
import java.util.ArrayDeque;

public final class i extends h {
    public final ArrayDeque d;
    public final com.bumptech.glide.h e;

    public i(com.bumptech.glide.h h0, ArrayDeque arrayDeque0, Traverser.InsertionOrder traverser$InsertionOrder0) {
        this.e = h0;
        this.d = arrayDeque0;
        super();
    }

    @Override  // com.google.common.collect.h
    public final Object computeNext() {
        while(true) {
            ArrayDeque arrayDeque0 = this.d;
            if(this.e.j0(arrayDeque0) != null) {
                break;
            }
            if(arrayDeque0.isEmpty()) {
                this.a();
                return null;
            }
        }
        throw null;
    }
}

