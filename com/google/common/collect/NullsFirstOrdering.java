package com.google.common.collect;

import com.google.common.base.z;
import java.io.Serializable;

final class NullsFirstOrdering extends H5 implements Serializable {
    final H5 ordering;
    private static final long serialVersionUID;

    public NullsFirstOrdering(H5 h50) {
        super();
        this.ordering = h50;
    }

    @Override  // com.google.common.collect.H5
    public int compare(Object object0, Object object1) {
        if(object0 == object1) {
            return 0;
        }
        if(object0 == null) {
            return -1;
        }
        return object1 == null ? 1 : this.ordering.compare(object0, object1);
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return object0 instanceof NullsFirstOrdering ? this.ordering.equals(((NullsFirstOrdering)object0).ordering) : false;
    }

    @Override
    public int hashCode() {
        return this.ordering.hashCode() ^ 0x39153A74;
    }

    @Override  // com.google.common.collect.H5
    public H5 nullsFirst() {
        return this;
    }

    @Override  // com.google.common.collect.H5
    public H5 nullsLast() {
        return this.ordering.nullsLast();
    }

    @Override  // com.google.common.collect.H5
    public H5 reverse() {
        return this.ordering.reverse().nullsLast();
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.ordering);
        return z.k(s.length() + 13, s, ".nullsFirst()");
    }
}

