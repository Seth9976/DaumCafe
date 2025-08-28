package kotlin.reflect.jvm.internal.impl.builtins.jvm;

public abstract class j {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[JvmBuiltIns.Kind.values().length];
        try {
            arr_v[JvmBuiltIns.Kind.FROM_DEPENDENCIES.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[JvmBuiltIns.Kind.FROM_CLASS_LOADER.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[JvmBuiltIns.Kind.FALLBACK.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        j.$EnumSwitchMapping$0 = arr_v;
    }
}

