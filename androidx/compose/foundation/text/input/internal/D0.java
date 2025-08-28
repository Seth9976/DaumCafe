package androidx.compose.foundation.text.input.internal;

import U7.q;
import java.util.Arrays;
import kotlin.jvm.internal.A;

public final class d0 {
    @Deprecated
    public static final int ElementSize = 3;
    public final int[] a;

    static {
        new c0(null);
    }

    public d0(int[] arr_v) {
        super();
        this.a = arr_v;
    }

    public static final d0 box-impl(int[] arr_v) {
        return new d0(arr_v);
    }

    public static int[] constructor-impl(int v) {
        return new int[v * 3];
    }

    public static final int[] copyOf-pSmdads(int[] arr_v, int v) {
        int[] arr_v1 = Arrays.copyOf(arr_v, v * 3);
        A.checkNotNullExpressionValue(arr_v1, "copyOf(this, newSize)");
        return arr_v1;
    }

    @Override
    public boolean equals(Object object0) {
        return d0.equals-impl(this.a, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(int[] arr_v, Object object0) {
        return object0 instanceof d0 ? A.areEqual(arr_v, ((d0)object0).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(int[] arr_v, int[] arr_v1) {
        return A.areEqual(arr_v, arr_v1);
    }

    public static final void forEach-impl(int[] arr_v, int v, boolean z, q q0) {
        if(v < 0) {
            return;
        }
        if(z) {
            for(int v1 = v - 1; -1 < v1; --v1) {
                q0.invoke(((int)arr_v[v1 * 3]), ((int)arr_v[v1 * 3 + 1]), ((int)arr_v[v1 * 3 + 2]));
            }
            return;
        }
        for(int v2 = 0; v2 < v; ++v2) {
            q0.invoke(((int)arr_v[v2 * 3]), ((int)arr_v[v2 * 3 + 1]), ((int)arr_v[v2 * 3 + 2]));
        }
    }

    public static void forEach-impl$default(int[] arr_v, int v, boolean z, q q0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            z = false;
        }
        if(v < 0) {
            return;
        }
        if(z) {
            for(int v3 = v - 1; -1 < v3; --v3) {
                q0.invoke(((int)arr_v[v3 * 3]), ((int)arr_v[v3 * 3 + 1]), ((int)arr_v[v3 * 3 + 2]));
            }
            return;
        }
        for(int v2 = 0; v2 < v; ++v2) {
            q0.invoke(((int)arr_v[v2 * 3]), ((int)arr_v[v2 * 3 + 1]), ((int)arr_v[v2 * 3 + 2]));
        }
    }

    public static final int getSize-impl(int[] arr_v) {
        return arr_v.length / 3;
    }

    @Override
    public int hashCode() {
        return d0.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int[] arr_v) {
        return Arrays.hashCode(arr_v);
    }

    public static final void set-impl(int[] arr_v, int v, int v1, int v2, int v3) {
        arr_v[v * 3] = v1;
        arr_v[v * 3 + 1] = v2;
        arr_v[v * 3 + 2] = v3;
    }

    @Override
    public String toString() {
        return d0.toString-impl(this.a);
    }

    public static String toString-impl(int[] arr_v) {
        return "OpArray(values=" + Arrays.toString(arr_v) + ')';
    }

    public final int[] unbox-impl() {
        return this.a;
    }
}

