package kotlinx.serialization.internal;

import Z7.B;
import java.util.Arrays;
import kotlin.jvm.internal.A;

public final class b0 extends w0 {
    public long[] a;
    public int b;

    public b0(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "bufferWithData");
        super();
        this.a = arr_v;
        this.b = arr_v.length;
        this.ensureCapacity$kotlinx_serialization_core(10);
    }

    public final void append$kotlinx_serialization_core(long v) {
        w0.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        int v1 = this.getPosition$kotlinx_serialization_core();
        this.b = v1 + 1;
        this.a[v1] = v;
    }

    @Override  // kotlinx.serialization.internal.w0
    public Object build$kotlinx_serialization_core() {
        return this.build$kotlinx_serialization_core();
    }

    public long[] build$kotlinx_serialization_core() {
        long[] arr_v = Arrays.copyOf(this.a, this.getPosition$kotlinx_serialization_core());
        A.checkNotNullExpressionValue(arr_v, "copyOf(...)");
        return arr_v;
    }

    @Override  // kotlinx.serialization.internal.w0
    public void ensureCapacity$kotlinx_serialization_core(int v) {
        long[] arr_v = this.a;
        if(arr_v.length < v) {
            long[] arr_v1 = Arrays.copyOf(arr_v, B.coerceAtLeast(v, arr_v.length * 2));
            A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
            this.a = arr_v1;
        }
    }

    @Override  // kotlinx.serialization.internal.w0
    public int getPosition$kotlinx_serialization_core() {
        return this.b;
    }
}

