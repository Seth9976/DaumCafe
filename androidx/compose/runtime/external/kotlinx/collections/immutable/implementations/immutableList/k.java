package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import H.j;

public abstract class k {
    public static final int LOG_MAX_BUFFER_SIZE = 5;
    public static final int MAX_BUFFER_SIZE = 0x20;
    public static final int MAX_BUFFER_SIZE_MINUS_ONE = 0x1F;
    public static final int MUTABLE_BUFFER_SIZE = 33;

    public static final int indexSegment(int v, int v1) [...] // Inlined contents

    public static final j persistentVectorOf() {
        return i.Companion.getEMPTY();
    }

    public static final Object[] presizedBufferWith(Object object0) {
        Object[] arr_object = new Object[0x20];
        arr_object[0] = object0;
        return arr_object;
    }

    public static final int rootSize(int v) [...] // Inlined contents
}

