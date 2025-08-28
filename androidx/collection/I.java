package androidx.collection;

import A.a;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Set;
import kotlin.collections.G;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public abstract class i {
    public static final int ARRAY_SET_BASE_SIZE = 4;

    public static final void addAllInternal(h h0, h h1) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(h1, "array");
        int v = h1.get_size$collection();
        h0.ensureCapacity(h0.get_size$collection() + v);
        if(h0.get_size$collection() != 0) {
            for(int v1 = 0; v1 < v; ++v1) {
                h0.add(h1.valueAt(v1));
            }
        }
        else if(v > 0) {
            G.copyInto$default(h1.getHashes$collection(), h0.getHashes$collection(), 0, 0, v, 6, null);
            G.copyInto$default(h1.getArray$collection(), h0.getArray$collection(), 0, 0, v, 6, null);
            if(h0.get_size$collection() != 0) {
                throw new ConcurrentModificationException();
            }
            h0.set_size$collection(v);
        }
    }

    public static final boolean addAllInternal(h h0, Collection collection0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(collection0, "elements");
        h0.ensureCapacity(collection0.size() + h0.get_size$collection());
        boolean z = false;
        for(Object object0: collection0) {
            z |= h0.add(object0);
        }
        return z;
    }

    public static final boolean addInternal(h h0, Object object0) {
        int v2;
        int v1;
        A.checkNotNullParameter(h0, "<this>");
        int v = h0.get_size$collection();
        if(object0 == null) {
            v1 = i.indexOfNull(h0);
            v2 = 0;
        }
        else {
            int v3 = object0.hashCode();
            v2 = v3;
            v1 = i.indexOf(h0, object0, v3);
        }
        int v4 = 8;
        if(v1 >= 0) {
            return false;
        }
        if(v >= h0.getHashes$collection().length) {
            if(v >= 8) {
                v4 = (v >> 1) + v;
            }
            else if(v < 4) {
                v4 = 4;
            }
            int[] arr_v = h0.getHashes$collection();
            Object[] arr_object = h0.getArray$collection();
            i.allocArrays(h0, v4);
            if(v != h0.get_size$collection()) {
                throw new ConcurrentModificationException();
            }
            if(h0.getHashes$collection().length != 0) {
                G.copyInto$default(arr_v, h0.getHashes$collection(), 0, 0, arr_v.length, 6, null);
                G.copyInto$default(arr_object, h0.getArray$collection(), 0, 0, arr_object.length, 6, null);
            }
        }
        if(~v1 < v) {
            G.copyInto(h0.getHashes$collection(), h0.getHashes$collection(), -v1, ~v1, v);
            G.copyInto(h0.getArray$collection(), h0.getArray$collection(), -v1, ~v1, v);
        }
        if(v != h0.get_size$collection() || ~v1 >= h0.getHashes$collection().length) {
            throw new ConcurrentModificationException();
        }
        h0.getHashes$collection()[~v1] = v2;
        h0.getArray$collection()[~v1] = object0;
        h0.set_size$collection(h0.get_size$collection() + 1);
        return true;
    }

    public static final void allocArrays(h h0, int v) {
        A.checkNotNullParameter(h0, "<this>");
        h0.setHashes$collection(new int[v]);
        h0.setArray$collection(new Object[v]);
    }

    public static final h arraySetOf() {
        return new h(0, 1, null);
    }

    public static final h arraySetOf(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "values");
        h h0 = new h(arr_object.length);
        for(int v = 0; v < arr_object.length; ++v) {
            h0.add(arr_object[v]);
        }
        return h0;
    }

    public static final int binarySearchInternal(h h0, int v) {
        A.checkNotNullParameter(h0, "<this>");
        try {
            return a.binarySearch(h0.getHashes$collection(), h0.get_size$collection(), v);
        }
        catch(IndexOutOfBoundsException unused_ex) {
            throw new ConcurrentModificationException();
        }
    }

    public static final void clearInternal(h h0) {
        A.checkNotNullParameter(h0, "<this>");
        if(h0.get_size$collection() != 0) {
            h0.setHashes$collection(a.EMPTY_INTS);
            h0.setArray$collection(a.EMPTY_OBJECTS);
            h0.set_size$collection(0);
        }
        if(h0.get_size$collection() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    public static final boolean containsAllInternal(h h0, Collection collection0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(collection0, "elements");
        for(Object object0: collection0) {
            if(!h0.contains(object0)) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    public static final boolean containsInternal(h h0, Object object0) {
        A.checkNotNullParameter(h0, "<this>");
        return h0.indexOf(object0) >= 0;
    }

    public static final void ensureCapacityInternal(h h0, int v) {
        A.checkNotNullParameter(h0, "<this>");
        int v1 = h0.get_size$collection();
        if(h0.getHashes$collection().length < v) {
            int[] arr_v = h0.getHashes$collection();
            Object[] arr_object = h0.getArray$collection();
            i.allocArrays(h0, v);
            if(h0.get_size$collection() > 0) {
                G.copyInto$default(arr_v, h0.getHashes$collection(), 0, 0, h0.get_size$collection(), 6, null);
                G.copyInto$default(arr_object, h0.getArray$collection(), 0, 0, h0.get_size$collection(), 6, null);
            }
        }
        if(h0.get_size$collection() != v1) {
            throw new ConcurrentModificationException();
        }
    }

    public static final boolean equalsInternal(h h0, Object object0) {
        A.checkNotNullParameter(h0, "<this>");
        if(h0 == object0) {
            return true;
        }
        if(!(object0 instanceof Set) || h0.size() != ((Set)object0).size()) {
            return false;
        }
        try {
            int v = h0.get_size$collection();
            for(int v1 = 0; true; ++v1) {
                if(v1 >= v) {
                    return true;
                }
                if(!((Set)object0).contains(h0.valueAt(v1))) {
                    break;
                }
            }
        }
        catch(NullPointerException | ClassCastException unused_ex) {
        }
        return false;
    }

    public static final int hashCodeInternal(h h0) {
        A.checkNotNullParameter(h0, "<this>");
        int[] arr_v = h0.getHashes$collection();
        int v = h0.get_size$collection();
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            v2 += arr_v[v1];
        }
        return v2;
    }

    public static final int indexOf(h h0, Object object0, int v) {
        A.checkNotNullParameter(h0, "<this>");
        int v1 = h0.get_size$collection();
        if(v1 == 0) {
            return -1;
        }
        int v2 = i.binarySearchInternal(h0, v);
        if(v2 < 0) {
            return v2;
        }
        if(A.areEqual(object0, h0.getArray$collection()[v2])) {
            return v2;
        }
        int v3;
        for(v3 = v2 + 1; v3 < v1 && h0.getHashes$collection()[v3] == v; ++v3) {
            if(A.areEqual(object0, h0.getArray$collection()[v3])) {
                return v3;
            }
        }
        for(int v4 = v2 - 1; v4 >= 0 && h0.getHashes$collection()[v4] == v; --v4) {
            if(A.areEqual(object0, h0.getArray$collection()[v4])) {
                return v4;
            }
        }
        return ~v3;
    }

    public static final int indexOfInternal(h h0, Object object0) {
        A.checkNotNullParameter(h0, "<this>");
        return object0 == null ? i.indexOfNull(h0) : i.indexOf(h0, object0, object0.hashCode());
    }

    public static final int indexOfNull(h h0) {
        A.checkNotNullParameter(h0, "<this>");
        return i.indexOf(h0, null, 0);
    }

    public static final boolean isEmptyInternal(h h0) {
        A.checkNotNullParameter(h0, "<this>");
        return h0.get_size$collection() <= 0;
    }

    public static final boolean removeAllInternal(h h0, h h1) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(h1, "array");
        int v = h1.get_size$collection();
        int v1 = h0.get_size$collection();
        for(int v2 = 0; v2 < v; ++v2) {
            h0.remove(h1.valueAt(v2));
        }
        return v1 != h0.get_size$collection();
    }

    public static final boolean removeAllInternal(h h0, Collection collection0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(collection0, "elements");
        boolean z = false;
        for(Object object0: collection0) {
            z |= h0.remove(object0);
        }
        return z;
    }

    public static final Object removeAtInternal(h h0, int v) {
        int v1 = 8;
        A.checkNotNullParameter(h0, "<this>");
        int v2 = h0.get_size$collection();
        Object object0 = h0.getArray$collection()[v];
        if(v2 <= 1) {
            h0.clear();
            return object0;
        }
        if(h0.getHashes$collection().length <= 8 || h0.get_size$collection() >= h0.getHashes$collection().length / 3) {
            if(v < v2 - 1) {
                G.copyInto(h0.getHashes$collection(), h0.getHashes$collection(), v, v + 1, v2);
                G.copyInto(h0.getArray$collection(), h0.getArray$collection(), v, v + 1, v2);
            }
            h0.getArray$collection()[v2 - 1] = null;
        }
        else {
            if(h0.get_size$collection() > 8) {
                v1 = h0.get_size$collection() + (h0.get_size$collection() >> 1);
            }
            int[] arr_v = h0.getHashes$collection();
            Object[] arr_object = h0.getArray$collection();
            i.allocArrays(h0, v1);
            if(v > 0) {
                G.copyInto$default(arr_v, h0.getHashes$collection(), 0, 0, v, 6, null);
                G.copyInto$default(arr_object, h0.getArray$collection(), 0, 0, v, 6, null);
            }
            if(v < v2 - 1) {
                G.copyInto(arr_v, h0.getHashes$collection(), v, v + 1, v2);
                G.copyInto(arr_object, h0.getArray$collection(), v, v + 1, v2);
            }
        }
        if(v2 != h0.get_size$collection()) {
            throw new ConcurrentModificationException();
        }
        h0.set_size$collection(v2 - 1);
        return object0;
    }

    public static final boolean removeInternal(h h0, Object object0) {
        A.checkNotNullParameter(h0, "<this>");
        int v = h0.indexOf(object0);
        if(v >= 0) {
            h0.removeAt(v);
            return true;
        }
        return false;
    }

    public static final boolean retainAllInternal(h h0, Collection collection0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(collection0, "elements");
        int v = h0.get_size$collection() - 1;
        boolean z = false;
        while(-1 < v) {
            if(!s0.contains(collection0, h0.getArray$collection()[v])) {
                h0.removeAt(v);
                z = true;
            }
            --v;
        }
        return z;
    }

    public static final String toStringInternal(h h0) {
        A.checkNotNullParameter(h0, "<this>");
        if(h0.isEmpty()) {
            return "{}";
        }
        StringBuilder stringBuilder0 = new StringBuilder(h0.get_size$collection() * 14);
        stringBuilder0.append('{');
        int v = h0.get_size$collection();
        for(int v1 = 0; v1 < v; ++v1) {
            if(v1 > 0) {
                stringBuilder0.append(", ");
            }
            Object object0 = h0.valueAt(v1);
            if(object0 == h0) {
                stringBuilder0.append("(this Set)");
            }
            else {
                stringBuilder0.append(object0);
            }
        }
        stringBuilder0.append('}');
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "StringBuilder(capacity).…builderAction).toString()");
        return s;
    }

    public static final Object valueAtInternal(h h0, int v) {
        A.checkNotNullParameter(h0, "<this>");
        return h0.getArray$collection()[v];
    }
}

