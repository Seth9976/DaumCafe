package kotlin.reflect;

public abstract class H {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[KVariance.values().length];
        try {
            arr_v[KVariance.IN.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[KVariance.INVARIANT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[KVariance.OUT.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        H.$EnumSwitchMapping$0 = arr_v;
    }
}

