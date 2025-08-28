package kotlin.collections;

import B.e;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class c {
    public c(s s0) {
        super();
    }

    public final void checkBoundsIndexes$kotlin_stdlib(int v, int v1, int v2) {
        if(v >= 0 && v1 <= v2) {
            if(v > v1) {
                throw new IllegalArgumentException("startIndex: " + v + " > endIndex: " + v1);
            }
            return;
        }
        StringBuilder stringBuilder0 = e.t(v, v1, "startIndex: ", ", endIndex: ", ", size: ");
        stringBuilder0.append(v2);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public final void checkElementIndex$kotlin_stdlib(int v, int v1) {
        if(v < 0 || v >= v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
    }

    public final void checkPositionIndex$kotlin_stdlib(int v, int v1) {
        if(v < 0 || v > v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
    }

    public final void checkRangeIndexes$kotlin_stdlib(int v, int v1, int v2) {
        if(v >= 0 && v1 <= v2) {
            if(v > v1) {
                throw new IllegalArgumentException("fromIndex: " + v + " > toIndex: " + v1);
            }
            return;
        }
        StringBuilder stringBuilder0 = e.t(v, v1, "fromIndex: ", ", toIndex: ", ", size: ");
        stringBuilder0.append(v2);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public final int newCapacity$kotlin_stdlib(int v, int v1) {
        int v2 = v + (v >> 1) - v1 >= 0 ? v + (v >> 1) : v1;
        if(v2 - 0x7FFFFFF7 > 0) {
            return v1 <= 0x7FFFFFF7 ? 0x7FFFFFF7 : 0x7FFFFFFF;
        }
        return v2;
    }

    public final boolean orderedEquals$kotlin_stdlib(Collection collection0, Collection collection1) {
        A.checkNotNullParameter(collection0, "c");
        A.checkNotNullParameter(collection1, "other");
        if(collection0.size() != collection1.size()) {
            return false;
        }
        Iterator iterator0 = collection1.iterator();
        for(Object object0: collection0) {
            Object object1 = iterator0.next();
            if(!A.areEqual(object0, object1)) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    public final int orderedHashCode$kotlin_stdlib(Collection collection0) {
        A.checkNotNullParameter(collection0, "c");
        int v = 1;
        for(Object object0: collection0) {
            v = v * 0x1F + (object0 == null ? 0 : object0.hashCode());
        }
        return v;
    }
}

