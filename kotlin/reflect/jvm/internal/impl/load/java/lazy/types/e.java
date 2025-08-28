package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

public abstract class e {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[JavaTypeFlexibility.values().length];
        try {
            arr_v[JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[JavaTypeFlexibility.INFLEXIBLE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        e.$EnumSwitchMapping$0 = arr_v;
    }
}

