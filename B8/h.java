package b8;

import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;

public abstract class h {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[FunctionClassKind.values().length];
        try {
            arr_v[FunctionClassKind.Function.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FunctionClassKind.SuspendFunction.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        h.$EnumSwitchMapping$0 = arr_v;
    }
}

