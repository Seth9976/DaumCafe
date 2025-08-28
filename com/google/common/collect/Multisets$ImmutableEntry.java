package com.google.common.collect;

import java.io.Serializable;

class Multisets.ImmutableEntry extends q5 implements Serializable {
    private final int count;
    private final Object element;
    private static final long serialVersionUID;

    public Multisets.ImmutableEntry(Object object0, int v) {
        super();
        this.element = object0;
        this.count = v;
        V6.f(v, "count");
    }

    @Override  // com.google.common.collect.q5
    public final int getCount() {
        return this.count;
    }

    @Override  // com.google.common.collect.q5
    public final Object getElement() {
        return this.element;
    }

    public Multisets.ImmutableEntry nextInBucket() {
        return null;
    }
}

