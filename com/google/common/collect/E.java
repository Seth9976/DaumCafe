package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public final class e extends y1 {
    public final Set b;
    public final AbstractBiMap c;

    public e(AbstractBiMap abstractBiMap0) {
        this.c = abstractBiMap0;
        super();
        this.b = abstractBiMap0.inverse.keySet();
    }

    @Override  // com.google.common.collect.y1
    public final Object delegate() {
        return this.b;
    }

    @Override  // com.google.common.collect.y1
    public final Collection delegate() {
        return this.b;
    }

    @Override  // com.google.common.collect.y1
    public final Set delegate() {
        return this.b;
    }

    @Override  // com.google.common.collect.n1
    public Iterator iterator() {
        return new S(this.c.entrySet().iterator(), 1);
    }

    @Override  // com.google.common.collect.n1
    public Object[] toArray() {
        return this.standardToArray();
    }

    @Override  // com.google.common.collect.n1
    public Object[] toArray(Object[] arr_object) {
        return this.standardToArray(arr_object);
    }

    @Override  // com.google.common.collect.w1
    public String toString() {
        return this.standardToString();
    }
}

