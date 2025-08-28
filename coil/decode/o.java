package coil.decode;

public abstract class o {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[ExifOrientationPolicy.values().length];
        try {
            arr_v[ExifOrientationPolicy.RESPECT_PERFORMANCE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ExifOrientationPolicy.IGNORE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ExifOrientationPolicy.RESPECT_ALL.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        o.$EnumSwitchMapping$0 = arr_v;
    }
}

