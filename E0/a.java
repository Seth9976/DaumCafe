package e0;

public abstract class a {
    public static final int[] EMPTY_INTS;
    public static final Object[] EMPTY_OBJECTS;

    static {
        a.EMPTY_INTS = new int[0];
        a.EMPTY_OBJECTS = new Object[0];
    }

    public static final int binarySearchInternal(int[] arr_v, int v, int v1) {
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
}

