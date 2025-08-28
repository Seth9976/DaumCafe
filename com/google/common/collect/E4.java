package com.google.common.collect;

import java.util.Collection;
import java.util.Set;
import java.util.SortedSet;

public final class e4 extends A1 {
    public final SortedSet b;

    public e4(SortedSet sortedSet0) {
        this.b = sortedSet0;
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

    @Override  // com.google.common.collect.A1
    public final SortedSet delegate() {
        return this.b;
    }

    @Override  // com.google.common.collect.A1
    public SortedSet headSet(Object object0) {
        return new e4(super.headSet(object0));
    }

    @Override  // com.google.common.collect.A1
    public SortedSet subSet(Object object0, Object object1) {
        return new e4(super.subSet(object0, object1));
    }

    @Override  // com.google.common.collect.A1
    public SortedSet tailSet(Object object0) {
        return new e4(super.tailSet(object0));
    }
}

