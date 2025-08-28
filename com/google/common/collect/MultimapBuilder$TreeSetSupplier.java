package com.google.common.collect;

import com.google.common.base.E0;
import com.google.common.base.j0;
import java.io.Serializable;
import java.util.Comparator;
import java.util.SortedSet;
import java.util.TreeSet;

final class MultimapBuilder.TreeSetSupplier implements E0, Serializable {
    private final Comparator comparator;

    public MultimapBuilder.TreeSetSupplier(Comparator comparator0) {
        super();
        this.comparator = (Comparator)j0.checkNotNull(comparator0);
    }

    @Override  // com.google.common.base.E0
    public Object get() {
        return this.get();
    }

    public SortedSet get() {
        return new TreeSet(this.comparator);
    }
}

