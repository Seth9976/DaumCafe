package com.google.common.collect;

import com.google.common.base.Q;
import com.google.common.base.j0;
import com.google.common.base.k0;
import com.google.common.base.m0;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

public abstract class n0 {
    public static boolean a(List list0, List list1) {
        if(list0.size() == list1.size()) {
            D5 d50 = new D5();
            for(Object object0: list0) {
                d50.put(object0, d50.get(object0) + 1);
            }
            D5 d51 = new D5();
            for(Object object1: list1) {
                d51.put(object1, d51.get(object1) + 1);
            }
            if(list0.size() == list1.size()) {
                for(int v = 0; v < list0.size(); ++v) {
                    if(d50.d(v) != d51.get(d50.c(v))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static boolean b(Collection collection0, Collection collection1) {
        for(Object object0: collection1) {
            if(!collection0.contains(object0)) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    public static boolean c(Object object0, Collection collection0) {
        j0.checkNotNull(collection0);
        try {
            return collection0.contains(object0);
        }
        catch(ClassCastException | NullPointerException unused_ex) {
            return false;
        }
    }

    public static Collection filter(Collection collection0, k0 k00) {
        if(collection0 instanceof h0) {
            k0 k01 = m0.and(((h0)collection0).c, k00);
            return new h0(((h0)collection0).b, k01);
        }
        return new h0(((Collection)j0.checkNotNull(collection0)), ((k0)j0.checkNotNull(k00)));
    }

    public static Collection orderedPermutations(Iterable iterable0) {
        return n0.orderedPermutations(iterable0, H5.natural());
    }

    public static Collection orderedPermutations(Iterable iterable0, Comparator comparator0) {
        return new i0(iterable0, comparator0);
    }

    public static Collection permutations(Collection collection0) {
        return new com.google.common.collect.k0(ImmutableList.copyOf(collection0));
    }

    public static Collection transform(Collection collection0, Q q0) {
        return new com.google.common.collect.m0(collection0, q0);
    }
}

