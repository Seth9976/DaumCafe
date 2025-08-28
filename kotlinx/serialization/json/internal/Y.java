package kotlinx.serialization.json.internal;

import kotlinx.serialization.json.DecodeSequenceMode;

public abstract class y {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[DecodeSequenceMode.values().length];
        try {
            arr_v[DecodeSequenceMode.WHITESPACE_SEPARATED.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[DecodeSequenceMode.ARRAY_WRAPPED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[DecodeSequenceMode.AUTO_DETECT.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        y.$EnumSwitchMapping$0 = arr_v;
    }
}

