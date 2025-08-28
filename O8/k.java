package o8;

import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes.Record.Operation;

public abstract class k {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[Operation.values().length];
        try {
            arr_v[Operation.NONE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Operation.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Operation.DESC_TO_CLASS_ID.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        k.$EnumSwitchMapping$0 = arr_v;
    }
}

