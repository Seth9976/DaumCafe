package A;

import kotlin.jvm.internal.A;

public abstract class a {
    public static final int[] EMPTY_INTS;
    public static final long[] EMPTY_LONGS;
    public static final Object[] EMPTY_OBJECTS;

    static {
        a.EMPTY_INTS = new int[0];
        a.EMPTY_LONGS = new long[0];
        a.EMPTY_OBJECTS = new Object[0];
    }

    public static final int binarySearch(int[] arr_v, int v, int v1) {
        A.checkNotNullParameter(arr_v, "array");
        int v2 = v - 1;
        int v3 = 0;
        while(v3 <= v2) {
            int v4 = v3 + v2 >>> 1;
            int v5 = arr_v[v4];
            if(v5 < v1) {
                v3 = v4 + 1;
                continue;
            }
            if(v5 > v1) {
                v2 = v4 - 1;
                continue;
            }
            return v4;
        }
        return ~v3;
    }

    public static final int binarySearch(long[] arr_v, int v, long v1) {
        A.checkNotNullParameter(arr_v, "array");
        int v2 = v - 1;
        int v3 = 0;
        while(v3 <= v2) {
            int v4 = v3 + v2 >>> 1;
            int v5 = Long.compare(arr_v[v4], v1);
            if(v5 < 0) {
                v3 = v4 + 1;
                continue;
            }
            if(v5 > 0) {
                v2 = v4 - 1;
                continue;
            }
            return v4;
        }
        return ~v3;
    }

    public static final boolean equal(Object object0, Object object1) {
        return A.areEqual(object0, object1);
    }

    public static final int idealByteArraySize(int v) {
        for(int v1 = 4; v1 < 0x20; ++v1) {
            int v2 = (1 << v1) - 12;
            if(v <= v2) {
                return v2;
            }
        }
        return v;
    }

    public static final int idealIntArraySize(int v) {
        return a.idealByteArraySize(v * 4) / 4;
    }

    public static final int idealLongArraySize(int v) {
        return a.idealByteArraySize(v * 8) / 8;
    }
}

