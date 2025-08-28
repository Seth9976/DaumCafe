package androidx.compose.ui.node;

import java.util.Arrays;
import kotlin.jvm.internal.A;

public final class e {
    public final int[] a;

    public e(int[] arr_v) {
        super();
        this.a = arr_v;
    }

    public static final e box-impl(int[] arr_v) {
        return new e(arr_v);
    }

    public static int[] constructor-impl(int[] arr_v) {
        return arr_v;
    }

    @Override
    public boolean equals(Object object0) {
        return e.equals-impl(this.a, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(int[] arr_v, Object object0) {
        return object0 instanceof e ? A.areEqual(arr_v, ((e)object0).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(int[] arr_v, int[] arr_v1) {
        return A.areEqual(arr_v, arr_v1);
    }

    public static final int get-impl(int[] arr_v, int v) {
        return arr_v[arr_v.length / 2 + v];
    }

    @Override
    public int hashCode() {
        return e.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int[] arr_v) {
        return Arrays.hashCode(arr_v);
    }

    public static final void set-impl(int[] arr_v, int v, int v1) {
        arr_v[arr_v.length / 2 + v] = v1;
    }

    @Override
    public String toString() {
        return e.toString-impl(this.a);
    }

    public static String toString-impl(int[] arr_v) {
        return "CenteredArray(data=" + Arrays.toString(arr_v) + ')';
    }

    public final int[] unbox-impl() {
        return this.a;
    }
}

