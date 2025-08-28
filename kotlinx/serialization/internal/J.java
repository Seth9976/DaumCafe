package kotlinx.serialization.internal;

import Z7.B;
import java.util.Arrays;
import kotlin.jvm.internal.A;

public final class j extends w0 {
    public byte[] a;
    public int b;

    public j(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "bufferWithData");
        super();
        this.a = arr_b;
        this.b = arr_b.length;
        this.ensureCapacity$kotlinx_serialization_core(10);
    }

    public final void append$kotlinx_serialization_core(byte b) {
        w0.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        int v = this.getPosition$kotlinx_serialization_core();
        this.b = v + 1;
        this.a[v] = b;
    }

    @Override  // kotlinx.serialization.internal.w0
    public Object build$kotlinx_serialization_core() {
        return this.build$kotlinx_serialization_core();
    }

    public byte[] build$kotlinx_serialization_core() {
        byte[] arr_b = Arrays.copyOf(this.a, this.getPosition$kotlinx_serialization_core());
        A.checkNotNullExpressionValue(arr_b, "copyOf(...)");
        return arr_b;
    }

    @Override  // kotlinx.serialization.internal.w0
    public void ensureCapacity$kotlinx_serialization_core(int v) {
        byte[] arr_b = this.a;
        if(arr_b.length < v) {
            byte[] arr_b1 = Arrays.copyOf(arr_b, B.coerceAtLeast(v, arr_b.length * 2));
            A.checkNotNullExpressionValue(arr_b1, "copyOf(...)");
            this.a = arr_b1;
        }
    }

    @Override  // kotlinx.serialization.internal.w0
    public int getPosition$kotlinx_serialization_core() {
        return this.b;
    }
}

