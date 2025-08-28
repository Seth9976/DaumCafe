package com.google.common.collect;

import com.google.common.base.j0;
import java.io.Serializable;

final class NaturalOrdering extends H5 implements Serializable {
    static final NaturalOrdering INSTANCE;
    private transient H5 nullsFirst;
    private transient H5 nullsLast;
    private static final long serialVersionUID;

    static {
        NaturalOrdering.INSTANCE = new NaturalOrdering();
    }

    private NaturalOrdering() {
        super();
    }

    public int compare(Comparable comparable0, Comparable comparable1) {
        j0.checkNotNull(comparable0);
        j0.checkNotNull(comparable1);
        return comparable0.compareTo(comparable1);
    }

    @Override  // com.google.common.collect.H5
    public int compare(Object object0, Object object1) {
        return this.compare(((Comparable)object0), ((Comparable)object1));
    }

    @Override  // com.google.common.collect.H5
    public H5 nullsFirst() {
        H5 h50 = this.nullsFirst;
        if(h50 == null) {
            h50 = super.nullsFirst();
            this.nullsFirst = h50;
        }
        return h50;
    }

    @Override  // com.google.common.collect.H5
    public H5 nullsLast() {
        H5 h50 = this.nullsLast;
        if(h50 == null) {
            h50 = super.nullsLast();
            this.nullsLast = h50;
        }
        return h50;
    }

    private Object readResolve() {
        return NaturalOrdering.INSTANCE;
    }

    @Override  // com.google.common.collect.H5
    public H5 reverse() {
        return ReverseNaturalOrdering.INSTANCE;
    }

    @Override
    public String toString() {
        return "Ordering.natural()";
    }
}

