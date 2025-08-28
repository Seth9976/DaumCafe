package io.reactivex.internal.operators.flowable;

import io.reactivex.BackpressureOverflowStrategy;

public abstract class d2 {
    public static final int[] a;

    static {
        int[] arr_v = new int[BackpressureOverflowStrategy.values().length];
        d2.a = arr_v;
        try {
            arr_v[BackpressureOverflowStrategy.DROP_LATEST.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            d2.a[BackpressureOverflowStrategy.DROP_OLDEST.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

