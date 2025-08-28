package com.google.common.collect;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.Comparator;

final class ComparatorOrdering extends H5 implements Serializable {
    final Comparator comparator;
    private static final long serialVersionUID;

    public ComparatorOrdering(Comparator comparator0) {
        super();
        this.comparator = (Comparator)j0.checkNotNull(comparator0);
    }

    @Override  // com.google.common.collect.H5
    public int compare(Object object0, Object object1) {
        return this.comparator.compare(object0, object1);
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return object0 instanceof ComparatorOrdering ? this.comparator.equals(((ComparatorOrdering)object0).comparator) : false;
    }

    @Override
    public int hashCode() {
        return this.comparator.hashCode();
    }

    @Override
    public String toString() {
        return this.comparator.toString();
    }
}

