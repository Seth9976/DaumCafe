package m8;

import kotlin.reflect.jvm.internal.impl.protobuf.v;

public abstract class e {
    public final int bitWidth;
    public final int offset;

    public e(int v, int v1) {
        super();
        this.offset = v;
        this.bitWidth = v1;
    }

    public static e after(e e0, v[] arr_v) {
        return new d(e0.offset + e0.bitWidth, arr_v);
    }

    public static c booleanAfter(e e0) {
        return new c(e0.offset + e0.bitWidth);
    }

    public static c booleanFirst() {
        return new c(0);
    }

    public abstract Object get(int arg1);

    public abstract int toFlags(Object arg1);
}

