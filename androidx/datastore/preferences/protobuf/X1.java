package androidx.datastore.preferences.protobuf;

public abstract class x1 {
    public static final int[] a;

    static {
        int[] arr_v = new int[ProtoSyntax.values().length];
        x1.a = arr_v;
        try {
            arr_v[ProtoSyntax.PROTO3.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

