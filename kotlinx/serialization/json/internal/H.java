package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.A;

public final class h extends i {
    public static final h INSTANCE;

    static {
        h.INSTANCE = new h();  // 初始化器: Lkotlinx/serialization/json/internal/i;-><init>()V
    }

    public final void release(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "array");
        this.a(arr_c);
    }

    public final char[] take() {
        return this.b(0x80);
    }
}

