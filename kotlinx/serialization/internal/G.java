package kotlinx.serialization.internal;

import Z7.B;
import java.util.Arrays;
import kotlin.jvm.internal.A;

public final class g extends w0 {
    public boolean[] a;
    public int b;

    public g(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "bufferWithData");
        super();
        this.a = arr_z;
        this.b = arr_z.length;
        this.ensureCapacity$kotlinx_serialization_core(10);
    }

    public final void append$kotlinx_serialization_core(boolean z) {
        w0.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        int v = this.getPosition$kotlinx_serialization_core();
        this.b = v + 1;
        this.a[v] = z;
    }

    @Override  // kotlinx.serialization.internal.w0
    public Object build$kotlinx_serialization_core() {
        return this.build$kotlinx_serialization_core();
    }

    public boolean[] build$kotlinx_serialization_core() {
        boolean[] arr_z = Arrays.copyOf(this.a, this.getPosition$kotlinx_serialization_core());
        A.checkNotNullExpressionValue(arr_z, "copyOf(...)");
        return arr_z;
    }

    @Override  // kotlinx.serialization.internal.w0
    public void ensureCapacity$kotlinx_serialization_core(int v) {
        boolean[] arr_z = this.a;
        if(arr_z.length < v) {
            boolean[] arr_z1 = Arrays.copyOf(arr_z, B.coerceAtLeast(v, arr_z.length * 2));
            A.checkNotNullExpressionValue(arr_z1, "copyOf(...)");
            this.a = arr_z1;
        }
    }

    @Override  // kotlinx.serialization.internal.w0
    public int getPosition$kotlinx_serialization_core() {
        return this.b;
    }
}

