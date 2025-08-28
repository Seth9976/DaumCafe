package com.google.common.collect;

import com.google.common.base.j0;
import com.google.common.base.k0;
import com.google.common.base.m0;
import com.google.common.primitives.l;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

public abstract class y5 {
    public static boolean a(j5 j50, Collection collection0) {
        j0.checkNotNull(j50);
        j0.checkNotNull(collection0);
        if(collection0 instanceof j5) {
            if(((j5)collection0) instanceof AbstractMapBasedMultiset) {
                if(!((AbstractMapBasedMultiset)(((j5)collection0))).isEmpty()) {
                    ((AbstractMapBasedMultiset)(((j5)collection0))).addTo(j50);
                    return true;
                }
            }
            else if(!((j5)collection0).isEmpty()) {
                for(Object object0: ((j5)collection0).entrySet()) {
                    j50.add(((i5)object0).getElement(), ((i5)object0).getCount());
                }
                return true;
            }
            return false;
        }
        return collection0.isEmpty() ? false : S2.addAll(j50, collection0.iterator());
    }

    public static boolean b(j5 j50, Object object0) {
        if(object0 == j50) {
            return true;
        }
        if(object0 instanceof j5 && j50.size() == ((j5)object0).size() && j50.entrySet().size() == ((j5)object0).entrySet().size()) {
            for(Object object1: ((j5)object0).entrySet()) {
                if(j50.count(((i5)object1).getElement()) != ((i5)object1).getCount()) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
            return true;
        }
        return false;
    }

    public static w5 c(j5 j50) {
        return new w5(j50, j50.entrySet().iterator());
    }

    public static boolean containsOccurrences(j5 j50, j5 j51) {
        j0.checkNotNull(j50);
        j0.checkNotNull(j51);
        for(Object object0: j51.entrySet()) {
            if(j50.count(((i5)object0).getElement()) < ((i5)object0).getCount()) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    public static ImmutableMultiset copyHighestCountFirst(j5 j50) {
        i5[] arr_i5 = (i5[])j50.entrySet().toArray(new i5[0]);
        Arrays.sort(arr_i5, r5.b);
        return ImmutableMultiset.copyFromEntries(Arrays.asList(arr_i5));
    }

    public static int d(j5 j50) {
        long v = 0L;
        for(Object object0: j50.entrySet()) {
            v += (long)((i5)object0).getCount();
        }
        return l.saturatedCast(v);
    }

    public static j5 difference(j5 j50, j5 j51) {
        j0.checkNotNull(j50);
        j0.checkNotNull(j51);
        return new p5(j50, j51);
    }

    public static j5 filter(j5 j50, k0 k00) {
        if(j50 instanceof v5) {
            k0 k01 = m0.and(((v5)j50).c, k00);
            return new v5(((v5)j50).b, k01);
        }
        return new v5(j50, k00);
    }

    public static i5 immutableEntry(Object object0, int v) {
        return new Multisets.ImmutableEntry(object0, v);
    }

    public static j5 intersection(j5 j50, j5 j51) {
        j0.checkNotNull(j50);
        j0.checkNotNull(j51);
        return new m5(j50, j51);
    }

    public static boolean removeOccurrences(j5 j50, j5 j51) {
        j0.checkNotNull(j50);
        j0.checkNotNull(j51);
        boolean z = false;
        Iterator iterator0 = j50.entrySet().iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            i5 i50 = (i5)object0;
            int v = j51.count(i50.getElement());
            if(v >= i50.getCount()) {
                iterator0.remove();
            }
            else {
                if(v <= 0) {
                    continue;
                }
                j50.remove(i50.getElement(), v);
            }
            z = true;
        }
        return z;
    }

    public static boolean removeOccurrences(j5 j50, Iterable iterable0) {
        if(iterable0 instanceof j5) {
            return y5.removeOccurrences(j50, ((j5)iterable0));
        }
        j0.checkNotNull(j50);
        j0.checkNotNull(iterable0);
        boolean z = false;
        for(Object object0: iterable0) {
            z |= j50.remove(object0);
        }
        return z;
    }

    public static boolean retainOccurrences(j5 j50, j5 j51) {
        j0.checkNotNull(j50);
        j0.checkNotNull(j51);
        boolean z = false;
        Iterator iterator0 = j50.entrySet().iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            i5 i50 = (i5)object0;
            int v = j51.count(i50.getElement());
            if(v == 0) {
                iterator0.remove();
            }
            else {
                if(v >= i50.getCount()) {
                    continue;
                }
                j50.setCount(i50.getElement(), v);
            }
            z = true;
        }
        return z;
    }

    public static j5 sum(j5 j50, j5 j51) {
        j0.checkNotNull(j50);
        j0.checkNotNull(j51);
        return new n5(j50, j51);
    }

    public static j5 union(j5 j50, j5 j51) {
        j0.checkNotNull(j50);
        j0.checkNotNull(j51);
        return new l5(j50, j51);
    }

    @Deprecated
    public static j5 unmodifiableMultiset(ImmutableMultiset immutableMultiset0) {
        return (j5)j0.checkNotNull(immutableMultiset0);
    }

    public static j5 unmodifiableMultiset(j5 j50) {
        return !(j50 instanceof Multisets.UnmodifiableMultiset) && !(j50 instanceof ImmutableMultiset) ? new Multisets.UnmodifiableMultiset(((j5)j0.checkNotNull(j50))) : j50;
    }

    public static s6 unmodifiableSortedMultiset(s6 s60) {
        return new UnmodifiableSortedMultiset(((s6)j0.checkNotNull(s60)));
    }
}

