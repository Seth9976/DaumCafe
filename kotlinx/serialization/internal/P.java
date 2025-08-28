package kotlinx.serialization.internal;

import Z7.B;
import java.util.Arrays;
import kotlin.jvm.internal.A;

public final class p extends w0 {
    public char[] a;
    public int b;

    public p(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "bufferWithData");
        super();
        this.a = arr_c;
        this.b = arr_c.length;
        this.ensureCapacity$kotlinx_serialization_core(10);
    }

    public final void append$kotlinx_serialization_core(char c) {
        w0.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        int v = this.getPosition$kotlinx_serialization_core();
        this.b = v + 1;
        this.a[v] = c;
    }

    @Override  // kotlinx.serialization.internal.w0
    public Object build$kotlinx_serialization_core() {
        return this.build$kotlinx_serialization_core();
    }

    public char[] build$kotlinx_serialization_core() {
        char[] arr_c = Arrays.copyOf(this.a, this.getPosition$kotlinx_serialization_core());
        A.checkNotNullExpressionValue(arr_c, "copyOf(...)");
        return arr_c;
    }

    @Override  // kotlinx.serialization.internal.w0
    public void ensureCapacity$kotlinx_serialization_core(int v) {
        char[] arr_c = this.a;
        if(arr_c.length < v) {
            char[] arr_c1 = Arrays.copyOf(arr_c, B.coerceAtLeast(v, arr_c.length * 2));
            A.checkNotNullExpressionValue(arr_c1, "copyOf(...)");
            this.a = arr_c1;
        }
    }

    @Override  // kotlinx.serialization.internal.w0
    public int getPosition$kotlinx_serialization_core() {
        return this.b;
    }
}

