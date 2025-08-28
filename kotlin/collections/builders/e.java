package kotlin.collections.builders;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.A;

public abstract class e {
    public static final boolean access$subarrayContentEquals(Object[] arr_object, int v, int v1, List list0) {
        if(v1 == list0.size()) {
            for(int v2 = 0; v2 < v1; ++v2) {
                if(!A.areEqual(arr_object[v + v2], list0.get(v2))) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static final int access$subarrayContentHashCode(Object[] arr_object, int v, int v1) {
        int v2 = 1;
        for(int v3 = 0; v3 < v1; ++v3) {
            Object object0 = arr_object[v + v3];
            v2 = v2 * 0x1F + (object0 == null ? 0 : object0.hashCode());
        }
        return v2;
    }

    public static final String access$subarrayContentToString(Object[] arr_object, int v, int v1, Collection collection0) {
        StringBuilder stringBuilder0 = new StringBuilder(v1 * 3 + 2);
        stringBuilder0.append("[");
        for(int v2 = 0; v2 < v1; ++v2) {
            if(v2 > 0) {
                stringBuilder0.append(", ");
            }
            Object object0 = arr_object[v + v2];
            if(object0 == collection0) {
                stringBuilder0.append("(this Collection)");
            }
            else {
                stringBuilder0.append(object0);
            }
        }
        stringBuilder0.append("]");
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        return s;
    }

    public static final Object[] arrayOfUninitializedElements(int v) {
        if(v < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        return new Object[v];
    }

    public static final Object[] copyOfUninitializedElements(Object[] arr_object, int v) {
        A.checkNotNullParameter(arr_object, "<this>");
        Object[] arr_object1 = Arrays.copyOf(arr_object, v);
        A.checkNotNullExpressionValue(arr_object1, "copyOf(...)");
        return arr_object1;
    }

    public static final void resetAt(Object[] arr_object, int v) {
        A.checkNotNullParameter(arr_object, "<this>");
        arr_object[v] = null;
    }

    public static final void resetRange(Object[] arr_object, int v, int v1) {
        A.checkNotNullParameter(arr_object, "<this>");
        while(v < v1) {
            e.resetAt(arr_object, v);
            ++v;
        }
    }
}

