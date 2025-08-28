package kotlin.reflect.full;

import kotlin.reflect.KVariance;

public abstract class d {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[KVariance.values().length];
        try {
            arr_v[KVariance.INVARIANT.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[KVariance.IN.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[KVariance.OUT.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        d.$EnumSwitchMapping$0 = arr_v;
    }
}

