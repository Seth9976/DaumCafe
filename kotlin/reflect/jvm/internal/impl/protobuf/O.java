package kotlin.reflect.jvm.internal.impl.protobuf;

public abstract class o {
    public static final int[] a;

    static {
        int[] arr_v = new int[WireFormat.JavaType.values().length];
        o.a = arr_v;
        try {
            arr_v[WireFormat.JavaType.MESSAGE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            o.a[WireFormat.JavaType.ENUM.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

