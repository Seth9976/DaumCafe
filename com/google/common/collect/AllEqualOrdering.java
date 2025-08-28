package com.google.common.collect;

import java.io.Serializable;
import java.util.List;

final class AllEqualOrdering extends H5 implements Serializable {
    static final AllEqualOrdering INSTANCE;
    private static final long serialVersionUID;

    static {
        AllEqualOrdering.INSTANCE = new AllEqualOrdering();
    }

    public AllEqualOrdering() {
        super();
    }

    @Override  // com.google.common.collect.H5
    public int compare(Object object0, Object object1) {
        return 0;
    }

    @Override  // com.google.common.collect.H5
    public ImmutableList immutableSortedCopy(Iterable iterable0) {
        return ImmutableList.copyOf(iterable0);
    }

    private Object readResolve() {
        return AllEqualOrdering.INSTANCE;
    }

    @Override  // com.google.common.collect.H5
    public H5 reverse() {
        return this;
    }

    @Override  // com.google.common.collect.H5
    public List sortedCopy(Iterable iterable0) {
        return p3.newArrayList(iterable0);
    }

    @Override
    public String toString() {
        return "Ordering.allEqual()";
    }
}

