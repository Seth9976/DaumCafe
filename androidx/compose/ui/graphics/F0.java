package androidx.compose.ui.graphics;

import java.util.Arrays;
import kotlin.collections.G;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class f0 {
    public final float[] a;

    public f0(float[] arr_f) {
        super();
        this.a = arr_f;
    }

    public static final float a(float[] arr_f, int v, float[] arr_f1, int v1) {
        return arr_f[v * 5 + 3] * arr_f1[v1 + 15] + (arr_f[v * 5 + 2] * arr_f1[v1 + 10] + (arr_f[v * 5 + 1] * arr_f1[v1 + 5] + arr_f[v * 5] * arr_f1[v1]));
    }

    public static final f0 box-impl(float[] arr_f) {
        return new f0(arr_f);
    }

    public static float[] constructor-impl(float[] arr_f) [...] // Inlined contents

    public static float[] constructor-impl$default(float[] arr_f, int v, s s0) {
        return (v & 1) == 0 ? arr_f : new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    }

    public static final void convertRgbToYuv-impl(float[] arr_f) {
        f0.reset-impl(arr_f);
        arr_f[0] = 0.299f;
        arr_f[1] = 0.587f;
        arr_f[2] = 0.114f;
        arr_f[5] = -0.16874f;
        arr_f[6] = -0.33126f;
        arr_f[7] = 0.5f;
        arr_f[10] = 0.5f;
        arr_f[11] = -0.41869f;
        arr_f[12] = -0.08131f;
    }

    public static final void convertYuvToRgb-impl(float[] arr_f) {
        f0.reset-impl(arr_f);
        arr_f[2] = 1.402f;
        arr_f[5] = 1.0f;
        arr_f[6] = -0.34414f;
        arr_f[7] = -0.71414f;
        arr_f[10] = 1.0f;
        arr_f[11] = 1.772f;
        arr_f[12] = 0.0f;
    }

    @Override
    public boolean equals(Object object0) {
        return f0.equals-impl(this.a, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(float[] arr_f, Object object0) {
        return object0 instanceof f0 ? A.areEqual(arr_f, ((f0)object0).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(float[] arr_f, float[] arr_f1) {
        return A.areEqual(arr_f, arr_f1);
    }

    public static final float get-impl(float[] arr_f, int v, int v1) {
        return arr_f[v * 5 + v1];
    }

    public final float[] getValues() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return f0.hashCode-impl(this.a);
    }

    public static int hashCode-impl(float[] arr_f) {
        return Arrays.hashCode(arr_f);
    }

    public static final void reset-impl(float[] arr_f) {
        G.fill$default(arr_f, 0.0f, 0, 0, 6, null);
        arr_f[0] = 1.0f;
        arr_f[12] = 1.0f;
        arr_f[6] = 1.0f;
        arr_f[18] = 1.0f;
    }

    public static final void set-impl(float[] arr_f, int v, int v1, float f) {
        arr_f[v * 5 + v1] = f;
    }

    public static final void set-jHG-Opc(float[] arr_f, float[] arr_f1) {
        G.copyInto$default(arr_f1, arr_f, 0, 0, 0, 14, null);
    }

    public static final void setToRotateBlue-impl(float[] arr_f, float f) {
        f0.reset-impl(arr_f);
        double f1 = ((double)f) * 3.141593 / 180.0;
        float f2 = (float)Math.cos(f1);
        float f3 = (float)Math.sin(f1);
        arr_f[6] = f2;
        arr_f[0] = f2;
        arr_f[1] = f3;
        arr_f[5] = -f3;
    }

    public static final void setToRotateGreen-impl(float[] arr_f, float f) {
        f0.reset-impl(arr_f);
        double f1 = ((double)f) * 3.141593 / 180.0;
        float f2 = (float)Math.cos(f1);
        float f3 = (float)Math.sin(f1);
        arr_f[12] = f2;
        arr_f[0] = f2;
        arr_f[2] = -f3;
        arr_f[10] = f3;
    }

    public static final void setToRotateRed-impl(float[] arr_f, float f) {
        f0.reset-impl(arr_f);
        double f1 = ((double)f) * 3.141593 / 180.0;
        float f2 = (float)Math.cos(f1);
        float f3 = (float)Math.sin(f1);
        arr_f[12] = f2;
        arr_f[6] = f2;
        arr_f[7] = f3;
        arr_f[11] = -f3;
    }

    public static final void setToSaturation-impl(float[] arr_f, float f) {
        f0.reset-impl(arr_f);
        float f1 = 0.213f * (1.0f - f);
        float f2 = 0.715f * (1.0f - f);
        float f3 = (1.0f - f) * 0.072f;
        arr_f[0] = f1 + f;
        arr_f[1] = f2;
        arr_f[2] = f3;
        arr_f[5] = f1;
        arr_f[6] = f2 + f;
        arr_f[7] = f3;
        arr_f[10] = f1;
        arr_f[11] = f2;
        arr_f[12] = f3 + f;
    }

    public static final void setToScale-impl(float[] arr_f, float f, float f1, float f2, float f3) {
        f0.reset-impl(arr_f);
        arr_f[0] = f;
        arr_f[6] = f1;
        arr_f[12] = f2;
        arr_f[18] = f3;
    }

    public static final void timesAssign-jHG-Opc(float[] arr_f, float[] arr_f1) {
        float f = f0.a(arr_f, 0, arr_f1, 0);
        float f1 = f0.a(arr_f, 0, arr_f1, 1);
        float f2 = f0.a(arr_f, 0, arr_f1, 2);
        float f3 = f0.a(arr_f, 0, arr_f1, 3);
        float f4 = arr_f[3] * arr_f1[19] + (arr_f[2] * arr_f1[14] + (arr_f[1] * arr_f1[9] + arr_f[0] * arr_f1[4])) + arr_f[4];
        float f5 = f0.a(arr_f, 1, arr_f1, 0);
        float f6 = f0.a(arr_f, 1, arr_f1, 1);
        float f7 = f0.a(arr_f, 1, arr_f1, 2);
        float f8 = f0.a(arr_f, 1, arr_f1, 3);
        float f9 = arr_f[8] * arr_f1[19] + (arr_f[7] * arr_f1[14] + (arr_f[6] * arr_f1[9] + arr_f[5] * arr_f1[4])) + arr_f[9];
        float f10 = f0.a(arr_f, 2, arr_f1, 0);
        float f11 = f0.a(arr_f, 2, arr_f1, 1);
        float f12 = f0.a(arr_f, 2, arr_f1, 2);
        float f13 = f0.a(arr_f, 2, arr_f1, 3);
        float f14 = arr_f[13] * arr_f1[19] + (arr_f[12] * arr_f1[14] + (arr_f[11] * arr_f1[9] + arr_f[10] * arr_f1[4])) + arr_f[14];
        float f15 = f0.a(arr_f, 3, arr_f1, 0);
        float f16 = f0.a(arr_f, 3, arr_f1, 1);
        float f17 = f0.a(arr_f, 3, arr_f1, 2);
        float f18 = f0.a(arr_f, 3, arr_f1, 3);
        float f19 = arr_f[18] * arr_f1[19] + (arr_f[17] * arr_f1[14] + (arr_f[16] * arr_f1[9] + arr_f[15] * arr_f1[4])) + arr_f[19];
        arr_f[0] = f;
        arr_f[1] = f1;
        arr_f[2] = f2;
        arr_f[3] = f3;
        arr_f[4] = f4;
        arr_f[5] = f5;
        arr_f[6] = f6;
        arr_f[7] = f7;
        arr_f[8] = f8;
        arr_f[9] = f9;
        arr_f[10] = f10;
        arr_f[11] = f11;
        arr_f[12] = f12;
        arr_f[13] = f13;
        arr_f[14] = f14;
        arr_f[15] = f15;
        arr_f[16] = f16;
        arr_f[17] = f17;
        arr_f[18] = f18;
        arr_f[19] = f19;
    }

    @Override
    public String toString() {
        return f0.toString-impl(this.a);
    }

    public static String toString-impl(float[] arr_f) {
        return "ColorMatrix(values=" + Arrays.toString(arr_f) + ')';
    }

    public final float[] unbox-impl() {
        return this.a;
    }
}

