package kotlin.jvm.internal;

import kotlin.collections.A0;
import kotlin.collections.B0;
import kotlin.collections.V0;
import kotlin.collections.c0;
import kotlin.collections.d0;
import kotlin.collections.e0;
import kotlin.collections.t0;
import kotlin.collections.v0;

public abstract class i {
    public static final A0 iterator(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "array");
        return new f(arr_v);
    }

    public static final B0 iterator(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "array");
        return new j(arr_v);
    }

    public static final V0 iterator(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "array");
        return new k(arr_v);
    }

    public static final c0 iterator(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "array");
        return new a(arr_z);
    }

    public static final d0 iterator(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "array");
        return new b(arr_b);
    }

    public static final e0 iterator(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "array");
        return new c(arr_c);
    }

    public static final t0 iterator(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "array");
        return new d(arr_f);
    }

    public static final v0 iterator(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "array");
        return new e(arr_f);
    }
}

