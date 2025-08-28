package kotlin.collections;

import M7.e;
import U7.l;
import Z7.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.random.g;

public class h0 extends f0 {
    public h0() {
        super();
    }

    public static final void a(int v, int v1, int v2) {
        if(v1 > v2) {
            throw new IllegalArgumentException("fromIndex (" + v1 + ") is greater than toIndex (" + v2 + ").");
        }
        if(v1 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + v1 + ") is less than zero.");
        }
        if(v2 > v) {
            throw new IndexOutOfBoundsException("toIndex (" + v2 + ") is greater than size (" + v + ").");
        }
    }

    public static ArrayList arrayListOf(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "elements");
        return arr_object.length == 0 ? new ArrayList() : new ArrayList(h0.asCollection(arr_object, true));
    }

    public static final Collection asCollection(Object[] arr_object, boolean z) {
        A.checkNotNullParameter(arr_object, "<this>");
        return new t(arr_object, z);
    }

    public static Collection asCollection$default(Object[] arr_object, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        return h0.asCollection(arr_object, z);
    }

    public static int binarySearch(List list0, int v, int v1, l l0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(l0, "comparison");
        h0.a(list0.size(), v, v1);
        int v2 = v1 - 1;
        while(v <= v2) {
            int v3 = v + v2 >>> 1;
            int v4 = ((Number)l0.invoke(list0.get(v3))).intValue();
            if(v4 < 0) {
                v = v3 + 1;
                continue;
            }
            if(v4 > 0) {
                v2 = v3 - 1;
                continue;
            }
            return v3;
        }
        return -(v + 1);
    }

    public static final int binarySearch(List list0, Comparable comparable0, int v, int v1) {
        A.checkNotNullParameter(list0, "<this>");
        h0.a(list0.size(), v, v1);
        int v2 = v1 - 1;
        while(v <= v2) {
            int v3 = v + v2 >>> 1;
            int v4 = e.compareValues(((Comparable)list0.get(v3)), comparable0);
            if(v4 < 0) {
                v = v3 + 1;
                continue;
            }
            if(v4 > 0) {
                v2 = v3 - 1;
                continue;
            }
            return v3;
        }
        return -(v + 1);
    }

    public static final int binarySearch(List list0, Object object0, Comparator comparator0, int v, int v1) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        h0.a(list0.size(), v, v1);
        int v2 = v1 - 1;
        while(v <= v2) {
            int v3 = v + v2 >>> 1;
            int v4 = comparator0.compare(list0.get(v3), object0);
            if(v4 < 0) {
                v = v3 + 1;
                continue;
            }
            if(v4 > 0) {
                v2 = v3 - 1;
                continue;
            }
            return v3;
        }
        return -(v + 1);
    }

    public static int binarySearch$default(List list0, int v, int v1, l l0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = list0.size();
        }
        return h0.binarySearch(list0, v, v1, l0);
    }

    public static int binarySearch$default(List list0, Comparable comparable0, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = list0.size();
        }
        return h0.binarySearch(list0, comparable0, v, v1);
    }

    public static int binarySearch$default(List list0, Object object0, Comparator comparator0, int v, int v1, int v2, Object object1) {
        if((v2 & 4) != 0) {
            v = 0;
        }
        if((v2 & 8) != 0) {
            v1 = list0.size();
        }
        return h0.binarySearch(list0, object0, comparator0, v, v1);
    }

    public static final int binarySearchBy(List list0, Comparable comparable0, int v, int v1, l l0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return h0.binarySearch(list0, v, v1, new g0(l0, comparable0));
    }

    public static int binarySearchBy$default(List list0, Comparable comparable0, int v, int v1, l l0, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = list0.size();
        }
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return h0.binarySearch(list0, v, v1, new g0(l0, comparable0));
    }

    public static final Object[] collectionToArrayCommonImpl(Collection collection0) {
        A.checkNotNullParameter(collection0, "collection");
        int v = 0;
        if(collection0.isEmpty()) {
            return new Object[0];
        }
        Object[] arr_object = new Object[collection0.size()];
        for(Object object0: collection0) {
            arr_object[v] = object0;
            ++v;
        }
        return arr_object;
    }

    public static final Object[] collectionToArrayCommonImpl(Collection collection0, Object[] arr_object) {
        A.checkNotNullParameter(collection0, "collection");
        A.checkNotNullParameter(arr_object, "array");
        int v = 0;
        if(collection0.isEmpty()) {
            return f0.terminateCollectionToArray(0, arr_object);
        }
        if(arr_object.length < collection0.size()) {
            arr_object = w.arrayOfNulls(arr_object, collection0.size());
        }
        for(Object object0: collection0) {
            arr_object[v] = object0;
            ++v;
        }
        return f0.terminateCollectionToArray(collection0.size(), arr_object);
    }

    public static List emptyList() {
        return EmptyList.INSTANCE;
    }

    public static q getIndices(Collection collection0) {
        A.checkNotNullParameter(collection0, "<this>");
        return new q(0, collection0.size() - 1);
    }

    public static int getLastIndex(List list0) {
        A.checkNotNullParameter(list0, "<this>");
        return list0.size() - 1;
    }

    public static List listOf(Object[] arr_object) [...] // Inlined contents

    public static List listOfNotNull(Object object0) {
        return object0 == null ? h0.emptyList() : f0.listOf(object0);
    }

    public static List listOfNotNull(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "elements");
        return b0.filterNotNull(arr_object);
    }

    public static List mutableListOf(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "elements");
        return arr_object.length == 0 ? new ArrayList() : new ArrayList(h0.asCollection(arr_object, true));
    }

    public static final List optimizeReadOnlyList(List list0) {
        A.checkNotNullParameter(list0, "<this>");
        switch(list0.size()) {
            case 0: {
                return h0.emptyList();
            }
            case 1: {
                return f0.listOf(list0.get(0));
            }
            default: {
                return list0;
            }
        }
    }

    public static final List shuffled(Iterable iterable0, g g0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(g0, "random");
        List list0 = s0.toMutableList(iterable0);
        s0.shuffle(list0, g0);
        return list0;
    }

    public static void throwCountOverflow() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void throwIndexOverflow() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}

