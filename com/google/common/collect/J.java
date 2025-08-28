package com.google.common.collect;

import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Objects;

public final class j extends o4 {
    public final l b;

    public j(l l0) {
        this.b = l0;
        super();
    }

    @Override  // com.google.common.collect.o4
    public final Map a() {
        return this.b;
    }

    @Override  // com.google.common.collect.o4
    public boolean contains(Object object0) {
        return n0.c(object0, this.b.e.entrySet());
    }

    @Override
    public Iterator iterator() {
        return new k(this.b);
    }

    @Override  // com.google.common.collect.o4
    public boolean remove(Object object0) {
        if(!this.contains(object0)) {
            return false;
        }
        Objects.requireNonNull(((Map.Entry)object0));
        Object object1 = ((Map.Entry)object0).getKey();
        this.b.f.removeValuesForKey(object1);
        return true;
    }
}

