package com.google.common.collect;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.Iterator;

final class ReverseNaturalOrdering extends H5 implements Serializable {
    static final ReverseNaturalOrdering INSTANCE;
    private static final long serialVersionUID;

    static {
        ReverseNaturalOrdering.INSTANCE = new ReverseNaturalOrdering();
    }

    private ReverseNaturalOrdering() {
        super();
    }

    public int compare(Comparable comparable0, Comparable comparable1) {
        j0.checkNotNull(comparable0);
        return comparable0 == comparable1 ? 0 : comparable1.compareTo(comparable0);
    }

    @Override  // com.google.common.collect.H5
    public int compare(Object object0, Object object1) {
        return this.compare(((Comparable)object0), ((Comparable)object1));
    }

    public Comparable max(Comparable comparable0, Comparable comparable1) {
        return (Comparable)NaturalOrdering.INSTANCE.min(comparable0, comparable1);
    }

    public Comparable max(Comparable comparable0, Comparable comparable1, Comparable comparable2, Comparable[] arr_comparable) {
        return (Comparable)NaturalOrdering.INSTANCE.min(comparable0, comparable1, comparable2, arr_comparable);
    }

    public Comparable max(Iterable iterable0) {
        return (Comparable)NaturalOrdering.INSTANCE.min(iterable0);
    }

    public Comparable max(Iterator iterator0) {
        return (Comparable)NaturalOrdering.INSTANCE.min(iterator0);
    }

    @Override  // com.google.common.collect.H5
    public Object max(Iterable iterable0) {
        return this.max(iterable0);
    }

    @Override  // com.google.common.collect.H5
    public Object max(Object object0, Object object1) {
        return this.max(((Comparable)object0), ((Comparable)object1));
    }

    @Override  // com.google.common.collect.H5
    public Object max(Object object0, Object object1, Object object2, Object[] arr_object) {
        return this.max(((Comparable)object0), ((Comparable)object1), ((Comparable)object2), ((Comparable[])arr_object));
    }

    @Override  // com.google.common.collect.H5
    public Object max(Iterator iterator0) {
        return this.max(iterator0);
    }

    public Comparable min(Comparable comparable0, Comparable comparable1) {
        return (Comparable)NaturalOrdering.INSTANCE.max(comparable0, comparable1);
    }

    public Comparable min(Comparable comparable0, Comparable comparable1, Comparable comparable2, Comparable[] arr_comparable) {
        return (Comparable)NaturalOrdering.INSTANCE.max(comparable0, comparable1, comparable2, arr_comparable);
    }

    public Comparable min(Iterable iterable0) {
        return (Comparable)NaturalOrdering.INSTANCE.max(iterable0);
    }

    public Comparable min(Iterator iterator0) {
        return (Comparable)NaturalOrdering.INSTANCE.max(iterator0);
    }

    @Override  // com.google.common.collect.H5
    public Object min(Iterable iterable0) {
        return this.min(iterable0);
    }

    @Override  // com.google.common.collect.H5
    public Object min(Object object0, Object object1) {
        return this.min(((Comparable)object0), ((Comparable)object1));
    }

    @Override  // com.google.common.collect.H5
    public Object min(Object object0, Object object1, Object object2, Object[] arr_object) {
        return this.min(((Comparable)object0), ((Comparable)object1), ((Comparable)object2), ((Comparable[])arr_object));
    }

    @Override  // com.google.common.collect.H5
    public Object min(Iterator iterator0) {
        return this.min(iterator0);
    }

    private Object readResolve() {
        return ReverseNaturalOrdering.INSTANCE;
    }

    @Override  // com.google.common.collect.H5
    public H5 reverse() {
        return H5.natural();
    }

    @Override
    public String toString() {
        return "Ordering.natural().reverse()";
    }
}

