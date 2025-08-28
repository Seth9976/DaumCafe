package kotlin.collections;

import U7.l;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.sequences.t;

public class n0 extends m0 {
    public n0() {
        super();
    }

    public static boolean addAll(Collection collection0, Iterable iterable0) {
        A.checkNotNullParameter(collection0, "<this>");
        A.checkNotNullParameter(iterable0, "elements");
        if(iterable0 instanceof Collection) {
            return collection0.addAll(((Collection)iterable0));
        }
        boolean z = false;
        for(Object object0: iterable0) {
            if(collection0.add(object0)) {
                z = true;
            }
        }
        return z;
    }

    public static boolean addAll(Collection collection0, t t0) {
        A.checkNotNullParameter(collection0, "<this>");
        A.checkNotNullParameter(t0, "elements");
        boolean z = false;
        for(Object object0: t0) {
            if(collection0.add(object0)) {
                z = true;
            }
        }
        return z;
    }

    public static boolean addAll(Collection collection0, Object[] arr_object) {
        A.checkNotNullParameter(collection0, "<this>");
        A.checkNotNullParameter(arr_object, "elements");
        return collection0.addAll(G.asList(arr_object));
    }

    public static final boolean b(Iterable iterable0, l l0, boolean z) {
        boolean z1 = false;
        Iterator iterator0 = iterable0.iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            if(((Boolean)l0.invoke(object0)).booleanValue() == z) {
                iterator0.remove();
                z1 = true;
            }
        }
        return z1;
    }

    public static final boolean c(List list0, boolean z, l l0) {
        int v2;
        if(!(list0 instanceof RandomAccess)) {
            A.checkNotNull(list0, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
            return n0.b(M.asMutableIterable(list0), l0, z);
        }
        int v = h0.getLastIndex(list0);
        if(v >= 0) {
            v2 = 0;
            for(int v1 = 0; true; ++v1) {
                Object object0 = list0.get(v1);
                if(((Boolean)l0.invoke(object0)).booleanValue() != z) {
                    if(v2 != v1) {
                        list0.set(v2, object0);
                    }
                    ++v2;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        else {
            v2 = 0;
        }
        if(v2 < list0.size()) {
            int v3 = h0.getLastIndex(list0);
            if(v2 <= v3) {
                while(true) {
                    list0.remove(v3);
                    if(v3 == v2) {
                        break;
                    }
                    --v3;
                }
            }
            return true;
        }
        return false;
    }

    public static Collection convertToListIfNotCollection(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        return iterable0 instanceof Collection ? ((Collection)iterable0) : s0.toList(iterable0);
    }

    public static boolean removeAll(Iterable iterable0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        return n0.b(iterable0, l0, true);
    }

    public static boolean removeAll(Collection collection0, Iterable iterable0) {
        A.checkNotNullParameter(collection0, "<this>");
        A.checkNotNullParameter(iterable0, "elements");
        return collection0.removeAll(n0.convertToListIfNotCollection(iterable0));
    }

    public static boolean removeAll(Collection collection0, t t0) {
        A.checkNotNullParameter(collection0, "<this>");
        A.checkNotNullParameter(t0, "elements");
        Collection collection1 = SequencesKt___SequencesKt.toList(t0);
        return !collection1.isEmpty() && collection0.removeAll(collection1);
    }

    public static boolean removeAll(Collection collection0, Object[] arr_object) {
        A.checkNotNullParameter(collection0, "<this>");
        A.checkNotNullParameter(arr_object, "elements");
        return arr_object.length != 0 && collection0.removeAll(G.asList(arr_object));
    }

    public static boolean removeAll(List list0, l l0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        return n0.c(list0, true, l0);
    }

    public static Object removeFirst(List list0) {
        A.checkNotNullParameter(list0, "<this>");
        if(list0.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list0.remove(0);
    }

    public static Object removeFirstOrNull(List list0) {
        A.checkNotNullParameter(list0, "<this>");
        return list0.isEmpty() ? null : list0.remove(0);
    }

    public static Object removeLast(List list0) {
        A.checkNotNullParameter(list0, "<this>");
        if(list0.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list0.remove(h0.getLastIndex(list0));
    }

    public static Object removeLastOrNull(List list0) {
        A.checkNotNullParameter(list0, "<this>");
        return list0.isEmpty() ? null : list0.remove(h0.getLastIndex(list0));
    }

    public static boolean retainAll(Iterable iterable0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        return n0.b(iterable0, l0, false);
    }

    public static boolean retainAll(Collection collection0, Iterable iterable0) {
        A.checkNotNullParameter(collection0, "<this>");
        A.checkNotNullParameter(iterable0, "elements");
        return collection0.retainAll(n0.convertToListIfNotCollection(iterable0));
    }

    public static final boolean retainAll(Collection collection0, t t0) {
        A.checkNotNullParameter(collection0, "<this>");
        A.checkNotNullParameter(t0, "elements");
        Collection collection1 = SequencesKt___SequencesKt.toList(t0);
        if(!collection1.isEmpty()) {
            return collection0.retainAll(collection1);
        }
        collection0.clear();
        return !collection0.isEmpty();
    }

    public static final boolean retainAll(Collection collection0, Object[] arr_object) {
        A.checkNotNullParameter(collection0, "<this>");
        A.checkNotNullParameter(arr_object, "elements");
        if(arr_object.length == 0) {
            collection0.clear();
            return !collection0.isEmpty();
        }
        return collection0.retainAll(G.asList(arr_object));
    }

    public static final boolean retainAll(List list0, l l0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        return n0.c(list0, false, l0);
    }
}

