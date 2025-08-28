package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

public abstract class s {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[NullabilityQualifier.values().length];
        try {
            arr_v[NullabilityQualifier.NULLABLE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[NullabilityQualifier.NOT_NULL.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        s.$EnumSwitchMapping$0 = arr_v;
    }
}

