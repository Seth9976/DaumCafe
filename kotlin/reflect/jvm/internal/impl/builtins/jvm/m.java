package kotlin.reflect.jvm.internal.impl.builtins.jvm;

public abstract class m {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[JvmBuiltInsCustomizer.JDKMemberStatus.values().length];
        try {
            arr_v[JvmBuiltInsCustomizer.JDKMemberStatus.HIDDEN.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[JvmBuiltInsCustomizer.JDKMemberStatus.NOT_CONSIDERED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[JvmBuiltInsCustomizer.JDKMemberStatus.DROP.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[JvmBuiltInsCustomizer.JDKMemberStatus.VISIBLE.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        m.$EnumSwitchMapping$0 = arr_v;
    }
}

