package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Comparator;
import java.util.SortedSet;

public abstract class o6 {
    public static Comparator comparator(SortedSet sortedSet0) {
        Comparator comparator0 = sortedSet0.comparator();
        return comparator0 == null ? H5.natural() : comparator0;
    }

    public static boolean hasSameComparator(Comparator comparator0, Iterable iterable0) {
        j0.checkNotNull(comparator0);
        j0.checkNotNull(iterable0);
        if(iterable0 instanceof SortedSet) {
            return comparator0.equals(o6.comparator(((SortedSet)iterable0)));
        }
        return iterable0 instanceof n6 ? comparator0.equals(((n6)iterable0).comparator()) : false;
    }
}

