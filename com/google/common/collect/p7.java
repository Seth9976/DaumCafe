package com.google.common.collect;

public abstract class p7 {
    public static final int[] a;

    static {
        int[] arr_v = new int[BoundType.values().length];
        p7.a = arr_v;
        try {
            arr_v[BoundType.OPEN.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            p7.a[BoundType.CLOSED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

