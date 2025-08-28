package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

public final class d4 extends y1 {
    public final Set b;

    public d4(Set set0) {
        this.b = set0;
        super();
    }

    @Override  // com.google.common.collect.n1
    public boolean add(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.n1
    public boolean addAll(Collection collection0) {
        throw new UnsupportedOperationException();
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
}

