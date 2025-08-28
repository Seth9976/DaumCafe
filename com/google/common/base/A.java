package com.google.common.base;

public abstract class a {
    public static final int[] a;

    static {
        int[] arr_v = new int[AbstractIterator.State.values().length];
        a.a = arr_v;
        try {
            arr_v[AbstractIterator.State.DONE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            a.a[AbstractIterator.State.READY.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

