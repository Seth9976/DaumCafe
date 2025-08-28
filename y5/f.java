package Y5;

import com.google.firebase.encoders.proto.Protobuf.IntEncoding;

public abstract class f {
    public static final int[] a;

    static {
        int[] arr_v = new int[Protobuf.IntEncoding.values().length];
        f.a = arr_v;
        try {
            arr_v[Protobuf.IntEncoding.DEFAULT.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            f.a[Protobuf.IntEncoding.SIGNED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            f.a[Protobuf.IntEncoding.FIXED.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

