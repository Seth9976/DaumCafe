package com.google.common.cache;

public abstract class h {
    public static final int[] a;

    static {
        int[] arr_v = new int[LocalCache.Strength.values().length];
        h.a = arr_v;
        try {
            arr_v[LocalCache.Strength.WEAK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            h.a[LocalCache.Strength.SOFT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

