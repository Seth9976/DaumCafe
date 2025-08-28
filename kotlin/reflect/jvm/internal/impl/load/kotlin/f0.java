package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.types.Variance;

public abstract class f0 {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[Variance.values().length];
        try {
            arr_v[Variance.IN_VARIANCE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Variance.INVARIANT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        f0.$EnumSwitchMapping$0 = arr_v;
    }
}

