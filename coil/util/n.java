package coil.util;

import coil.size.Precision;

public abstract class n {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[Precision.values().length];
        try {
            arr_v[Precision.EXACT.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Precision.INEXACT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Precision.AUTOMATIC.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        n.$EnumSwitchMapping$0 = arr_v;
    }
}

