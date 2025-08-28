package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

public final class p implements q {
    @Override  // androidx.datastore.preferences.protobuf.q
    public byte[] copyFrom(byte[] arr_b, int v, int v1) {
        return Arrays.copyOfRange(arr_b, v, v1 + v);
    }
}

