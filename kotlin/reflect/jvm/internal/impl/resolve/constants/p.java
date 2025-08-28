package kotlin.reflect.jvm.internal.impl.resolve.constants;

public abstract class p {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[IntegerLiteralTypeConstructor.Companion.Mode.values().length];
        try {
            arr_v[IntegerLiteralTypeConstructor.Companion.Mode.COMMON_SUPER_TYPE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[IntegerLiteralTypeConstructor.Companion.Mode.INTERSECTION_TYPE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        p.$EnumSwitchMapping$0 = arr_v;
    }
}

