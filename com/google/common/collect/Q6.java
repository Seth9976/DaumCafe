package com.google.common.collect;

import com.google.common.base.Q;
import com.google.common.base.j0;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

public abstract class q6 {
    public static int binarySearch(List list0, Q q0, Comparable comparable0, SortedLists.KeyPresentBehavior sortedLists$KeyPresentBehavior0, SortedLists.KeyAbsentBehavior sortedLists$KeyAbsentBehavior0) {
        j0.checkNotNull(comparable0);
        return q6.binarySearch(list0, q0, comparable0, H5.natural(), sortedLists$KeyPresentBehavior0, sortedLists$KeyAbsentBehavior0);
    }

    public static int binarySearch(List list0, Q q0, Object object0, Comparator comparator0, SortedLists.KeyPresentBehavior sortedLists$KeyPresentBehavior0, SortedLists.KeyAbsentBehavior sortedLists$KeyAbsentBehavior0) {
        return q6.binarySearch(p3.transform(list0, q0), object0, comparator0, sortedLists$KeyPresentBehavior0, sortedLists$KeyAbsentBehavior0);
    }

    public static int binarySearch(List list0, Comparable comparable0, SortedLists.KeyPresentBehavior sortedLists$KeyPresentBehavior0, SortedLists.KeyAbsentBehavior sortedLists$KeyAbsentBehavior0) {
        j0.checkNotNull(comparable0);
        return q6.binarySearch(list0, comparable0, H5.natural(), sortedLists$KeyPresentBehavior0, sortedLists$KeyAbsentBehavior0);
    }

    public static int binarySearch(List list0, Object object0, Comparator comparator0, SortedLists.KeyPresentBehavior sortedLists$KeyPresentBehavior0, SortedLists.KeyAbsentBehavior sortedLists$KeyAbsentBehavior0) {
        j0.checkNotNull(comparator0);
        j0.checkNotNull(list0);
        j0.checkNotNull(sortedLists$KeyPresentBehavior0);
        j0.checkNotNull(sortedLists$KeyAbsentBehavior0);
        if(!(list0 instanceof RandomAccess)) {
            list0 = p3.newArrayList(list0);
        }
        int v = list0.size() - 1;
        int v1 = 0;
        while(v1 <= v) {
            int v2 = v1 + v >>> 1;
            int v3 = comparator0.compare(object0, list0.get(v2));
            if(v3 < 0) {
                v = v2 - 1;
                continue;
            }
            if(v3 > 0) {
                v1 = v2 + 1;
                continue;
            }
            return v1 + sortedLists$KeyPresentBehavior0.resultIndex(comparator0, object0, list0.subList(v1, v + 1), v2 - v1);
        }
        return sortedLists$KeyAbsentBehavior0.resultIndex(v1);
    }
}

