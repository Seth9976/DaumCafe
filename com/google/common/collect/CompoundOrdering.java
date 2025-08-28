package com.google.common.collect;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;

final class CompoundOrdering extends H5 implements Serializable {
    final Comparator[] comparators;
    private static final long serialVersionUID;

    public CompoundOrdering(Iterable iterable0) {
        super();
        Collection collection0 = iterable0 instanceof Collection ? ((Collection)iterable0) : p3.newArrayList(iterable0.iterator());
        this.comparators = (Comparator[])collection0.toArray(new Comparator[0]);
    }

    public CompoundOrdering(Comparator comparator0, Comparator comparator1) {
        super();
        this.comparators = new Comparator[]{comparator0, comparator1};
    }

    @Override  // com.google.common.collect.H5
    public int compare(Object object0, Object object1) {
        for(int v = 0; true; ++v) {
            Comparator[] arr_comparator = this.comparators;
            if(v >= arr_comparator.length) {
                break;
            }
            int v1 = arr_comparator[v].compare(object0, object1);
            if(v1 != 0) {
                return v1;
            }
        }
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return object0 instanceof CompoundOrdering ? Arrays.equals(this.comparators, ((CompoundOrdering)object0).comparators) : false;
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(this.comparators);
    }

    @Override
    public String toString() {
        return "Ordering.compound(" + Arrays.toString(this.comparators) + ")";
    }
}

