package coil.util;

import coil.size.Scale;
import coil.transform.PixelOpacity;

public abstract class g {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;

    static {
        int[] arr_v = new int[PixelOpacity.values().length];
        try {
            arr_v[PixelOpacity.UNCHANGED.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PixelOpacity.TRANSLUCENT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PixelOpacity.OPAQUE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        g.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[Scale.values().length];
        try {
            arr_v1[Scale.FILL.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[Scale.FIT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        g.$EnumSwitchMapping$1 = arr_v1;
    }
}

