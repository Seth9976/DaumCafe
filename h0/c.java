package h0;

import java.util.Arrays;
import kotlin.jvm.internal.s;

public final class c {
    public c(s s0) {
        super();
    }

    public static final float access$lookupAndInterpolate(c c0, float f, float[] arr_f, float[] arr_f1) {
        c0.getClass();
        float f1 = Math.abs(f);
        float f2 = Math.signum(f);
        int v = Arrays.binarySearch(arr_f, f1);
        if(v >= 0) {
            return f2 * arr_f1[v];
        }
        int v1 = -(v + 1) - 1;
        if(v1 >= arr_f.length - 1) {
            float f3 = arr_f[arr_f.length - 1];
            return f3 == 0.0f ? 0.0f : arr_f1[arr_f.length - 1] / f3 * f;
        }
        return v1 == -1 ? f2 * e.INSTANCE.constrainedMap(0.0f, arr_f1[0], 0.0f, arr_f[0], f1) : f2 * e.INSTANCE.constrainedMap(arr_f1[v1], arr_f1[-(v + 1)], arr_f[v1], arr_f[-(v + 1)], f1);
    }
}

