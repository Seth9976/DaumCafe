package com.google.common.collect;

public abstract class g {
    public static final int[] a;

    static {
        int[] arr_v = new int[AbstractIterator.State.values().length];
        g.a = arr_v;
        try {
            arr_v[AbstractIterator.State.DONE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[AbstractIterator.State.READY.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

