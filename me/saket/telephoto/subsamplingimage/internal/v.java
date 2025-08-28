package me.saket.telephoto.subsamplingimage.internal;

public abstract class v {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[ExifMetadata.ImageOrientation.values().length];
        try {
            arr_v[ExifMetadata.ImageOrientation.None.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ExifMetadata.ImageOrientation.Orientation90.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ExifMetadata.ImageOrientation.Orientation180.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ExifMetadata.ImageOrientation.Orientation270.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        v.$EnumSwitchMapping$0 = arr_v;
    }
}

