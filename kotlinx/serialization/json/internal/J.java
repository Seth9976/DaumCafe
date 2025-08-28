package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.A;

public final class j extends i {
    public static final j INSTANCE;

    static {
        j.INSTANCE = new j();  // 初始化器: Lkotlinx/serialization/json/internal/i;-><init>()V
    }

    public final void release(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "array");
        if(arr_c.length != 0x4000) {
            throw new IllegalArgumentException(("Inconsistent internal invariant: unexpected array size " + arr_c.length).toString());
        }
        this.a(arr_c);
    }

    public final char[] take() {
        return this.b(0x4000);
    }
}

