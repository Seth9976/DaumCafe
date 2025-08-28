package io.reactivex.internal.operators.parallel;

import io.reactivex.parallel.ParallelFailureHandling;

public abstract class c {
    public static final int[] a;

    static {
        int[] arr_v = new int[ParallelFailureHandling.values().length];
        c.a = arr_v;
        try {
            arr_v[ParallelFailureHandling.RETRY.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            c.a[ParallelFailureHandling.SKIP.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            c.a[ParallelFailureHandling.STOP.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

