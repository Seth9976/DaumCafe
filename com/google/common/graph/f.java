package com.google.common.graph;

import com.bumptech.glide.h;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.x7;
import java.util.ArrayDeque;
import java.util.Iterator;

public final class f implements Iterable {
    public final ImmutableSet b;
    public final k c;

    public f(k k0, ImmutableSet immutableSet0) {
        super();
        this.c = k0;
        this.b = immutableSet0;
    }

    @Override
    public Iterator iterator() {
        h h0 = this.c.a();
        x7 x70 = this.b.iterator();
        ArrayDeque arrayDeque0 = new ArrayDeque();
        ArrayDeque arrayDeque1 = new ArrayDeque();
        arrayDeque1.add(x70);
        return new j(h0, arrayDeque1, arrayDeque0);
    }
}

