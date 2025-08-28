package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;

public class O4 extends n1 {
    public final Collection b;

    public O4(Collection collection0) {
        super();
        this.b = collection0;
    }

    @Override  // com.google.common.collect.n1
    public final Object delegate() {
        return this.b;
    }

    @Override  // com.google.common.collect.n1
    public final Collection delegate() {
        return this.b;
    }

    @Override  // com.google.common.collect.n1
    public Iterator iterator() {
        return new h4(this.b.iterator());
    }

    @Override  // com.google.common.collect.n1
    public Object[] toArray() {
        return this.standardToArray();
    }

    @Override  // com.google.common.collect.n1
    public Object[] toArray(Object[] arr_object) {
        return this.standardToArray(arr_object);
    }
}

