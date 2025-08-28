package kotlinx.serialization.internal;

import Z7.B;
import java.util.Arrays;
import kotlin.jvm.internal.A;

public final class w extends w0 {
    public double[] a;
    public int b;

    public w(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "bufferWithData");
        super();
        this.a = arr_f;
        this.b = arr_f.length;
        this.ensureCapacity$kotlinx_serialization_core(10);
    }

    public final void append$kotlinx_serialization_core(double f) {
        w0.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        int v = this.getPosition$kotlinx_serialization_core();
        this.b = v + 1;
        this.a[v] = f;
    }

    @Override  // kotlinx.serialization.internal.w0
    public Object build$kotlinx_serialization_core() {
        return this.build$kotlinx_serialization_core();
    }

    public double[] build$kotlinx_serialization_core() {
        double[] arr_f = Arrays.copyOf(this.a, this.getPosition$kotlinx_serialization_core());
        A.checkNotNullExpressionValue(arr_f, "copyOf(...)");
        return arr_f;
    }

    @Override  // kotlinx.serialization.internal.w0
    public void ensureCapacity$kotlinx_serialization_core(int v) {
        double[] arr_f = this.a;
        if(arr_f.length < v) {
            double[] arr_f1 = Arrays.copyOf(arr_f, B.coerceAtLeast(v, arr_f.length * 2));
            A.checkNotNullExpressionValue(arr_f1, "copyOf(...)");
            this.a = arr_f1;
        }
    }

    @Override  // kotlinx.serialization.internal.w0
    public int getPosition$kotlinx_serialization_core() {
        return this.b;
    }
}

