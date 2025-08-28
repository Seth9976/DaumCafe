package kotlinx.collections.immutable.implementations.immutableMap;

import java.util.Arrays;
import kotlin.collections.G;
import kotlin.jvm.internal.A;

public abstract class y {
    public static final int ENTRY_SIZE = 2;
    public static final int LOG_MAX_BRANCHING_FACTOR = 5;
    public static final int MAX_BRANCHING_FACTOR = 0x20;
    public static final int MAX_BRANCHING_FACTOR_MINUS_ONE = 0x1F;
    public static final int MAX_SHIFT = 30;

    public static final Object[] access$insertEntryAtIndex(Object[] arr_object, int v, Object object0, Object object1) {
        Object[] arr_object1 = new Object[arr_object.length + 2];
        G.copyInto$default(arr_object, arr_object1, 0, 0, v, 6, null);
        G.copyInto(arr_object, arr_object1, v + 2, v, arr_object.length);
        arr_object1[v] = object0;
        arr_object1[v + 1] = object1;
        return arr_object1;
    }

    public static final Object[] access$removeEntryAtIndex(Object[] arr_object, int v) {
        Object[] arr_object1 = new Object[arr_object.length - 2];
        G.copyInto$default(arr_object, arr_object1, 0, 0, v, 6, null);
        G.copyInto(arr_object, arr_object1, v, v + 2, arr_object.length);
        return arr_object1;
    }

    public static final Object[] access$removeNodeAtIndex(Object[] arr_object, int v) {
        Object[] arr_object1 = new Object[arr_object.length - 1];
        G.copyInto$default(arr_object, arr_object1, 0, 0, v, 6, null);
        G.copyInto(arr_object, arr_object1, v, v + 1, arr_object.length);
        return arr_object1;
    }

    public static final Object[] access$replaceEntryWithNode(Object[] arr_object, int v, int v1, u u0) {
        Object[] arr_object1 = new Object[arr_object.length - 1];
        G.copyInto$default(arr_object, arr_object1, 0, 0, v, 6, null);
        G.copyInto(arr_object, arr_object1, v, v + 2, v1);
        arr_object1[v1 - 2] = u0;
        G.copyInto(arr_object, arr_object1, v1 - 1, v1, arr_object.length);
        return arr_object1;
    }

    public static final Object[] access$replaceNodeWithEntry(Object[] arr_object, int v, int v1, Object object0, Object object1) {
        Object[] arr_object1 = Arrays.copyOf(arr_object, arr_object.length + 1);
        A.checkNotNullExpressionValue(arr_object1, "copyOf(...)");
        G.copyInto(arr_object1, arr_object1, v + 2, v + 1, arr_object.length);
        G.copyInto(arr_object1, arr_object1, v1 + 2, v1, v);
        arr_object1[v1] = object0;
        arr_object1[v1 + 1] = object1;
        return arr_object1;
    }

    public static final int indexSegment(int v, int v1) [...] // Inlined contents
}

