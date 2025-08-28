package androidx.compose.ui.graphics;

import O.f;
import O.i;
import O.j;
import O.l;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import java.util.Arrays;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.G;

public final class I0 {
    public static final H0 Companion = null;
    public static final int Perspective0 = 3;
    public static final int Perspective1 = 7;
    public static final int Perspective2 = 15;
    public static final int ScaleX = 0;
    public static final int ScaleY = 5;
    public static final int ScaleZ = 10;
    public static final int SkewX = 4;
    public static final int SkewY = 1;
    public static final int TranslateX = 12;
    public static final int TranslateY = 13;
    public static final int TranslateZ = 14;
    public final float[] a;

    static {
        I0.Companion = new H0(null);
    }

    public I0(float[] arr_f) {
        super();
        this.a = arr_f;
    }

    public static final I0 box-impl(float[] arr_f) {
        return new I0(arr_f);
    }

    public static float[] constructor-impl(float[] arr_f) [...] // Inlined contents

    public static float[] constructor-impl$default(float[] arr_f, int v, s s0) {
        return (v & 1) == 0 ? arr_f : new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    @Override
    public boolean equals(Object object0) {
        return I0.equals-impl(this.a, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(float[] arr_f, Object object0) {
        return object0 instanceof I0 ? A.areEqual(arr_f, ((I0)object0).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(float[] arr_f, float[] arr_f1) {
        return A.areEqual(arr_f, arr_f1);
    }

    public static final float get-impl(float[] arr_f, int v, int v1) {
        return arr_f[v * 4 + v1];
    }

    public final float[] getValues() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return I0.hashCode-impl(this.a);
    }

    public static int hashCode-impl(float[] arr_f) {
        return Arrays.hashCode(arr_f);
    }

    public static final void invert-impl(float[] arr_f) {
        float f = arr_f[0];
        float f1 = arr_f[1];
        float f2 = arr_f[2];
        float f3 = arr_f[3];
        float f4 = arr_f[4];
        float f5 = arr_f[5];
        float f6 = arr_f[6];
        float f7 = arr_f[7];
        float f8 = arr_f[8];
        float f9 = arr_f[9];
        float f10 = arr_f[10];
        float f11 = arr_f[11];
        float f12 = arr_f[12];
        float f13 = arr_f[13];
        float f14 = arr_f[14];
        float f15 = arr_f[15];
        float f16 = f * f5 - f1 * f4;
        float f17 = f * f6 - f2 * f4;
        float f18 = f * f7 - f3 * f4;
        float f19 = f1 * f6 - f2 * f5;
        float f20 = f1 * f7 - f3 * f5;
        float f21 = f2 * f7 - f3 * f6;
        float f22 = f8 * f13 - f9 * f12;
        float f23 = f8 * f14 - f10 * f12;
        float f24 = f8 * f15 - f11 * f12;
        float f25 = f9 * f14 - f10 * f13;
        float f26 = f9 * f15 - f11 * f13;
        float f27 = f10 * f15 - f11 * f14;
        float f28 = f21 * f22 + (f19 * f24 + (f18 * f25 + (f16 * f27 - f17 * f26)) - f20 * f23);
        if(f28 == 0.0f) {
            return;
        }
        arr_f[0] = j0.a(f7, f25, f5 * f27 - f6 * f26, 1.0f / f28);
        arr_f[1] = a.a(f3, f25, f2 * f26 + -f1 * f27, 1.0f / f28);
        arr_f[2] = j0.a(f15, f19, f13 * f21 - f14 * f20, 1.0f / f28);
        arr_f[3] = a.a(f11, f19, f10 * f20 + -f9 * f21, 1.0f / f28);
        arr_f[4] = a.a(f7, f23, f6 * f24 + -f4 * f27, 1.0f / f28);
        arr_f[5] = j0.a(f3, f23, f * f27 - f2 * f24, 1.0f / f28);
        arr_f[6] = a.a(f15, f17, f14 * f18 + -f12 * f21, 1.0f / f28);
        arr_f[7] = j0.a(f11, f17, f8 * f21 - f10 * f18, 1.0f / f28);
        arr_f[8] = j0.a(f7, f22, f4 * f26 - f5 * f24, 1.0f / f28);
        arr_f[9] = a.a(f3, f22, f1 * f24 + -f * f26, 1.0f / f28);
        arr_f[10] = j0.a(f15, f16, f12 * f20 - f13 * f18, 1.0f / f28);
        arr_f[11] = a.a(f11, f16, f18 * f9 + -f8 * f20, 1.0f / f28);
        arr_f[12] = a.a(f6, f22, f5 * f23 + -f4 * f25, 1.0f / f28);
        arr_f[13] = j0.a(f2, f22, f * f25 - f1 * f23, 1.0f / f28);
        arr_f[14] = a.a(f14, f16, f13 * f17 + -f12 * f19, 1.0f / f28);
        arr_f[15] = j0.a(f10, f16, f8 * f19 - f9 * f17, 1.0f / f28);
    }

    public static final long map-MK-Hz9U(float[] arr_f, long v) {
        float f = i.getX-impl(v);
        float f1 = i.getY-impl(v);
        float f2 = 1.0f / (arr_f[7] * f1 + arr_f[3] * f + arr_f[15]);
        if(Float.isInfinite(f2) || Float.isNaN(f2)) {
            f2 = 0.0f;
        }
        return j.Offset((arr_f[4] * f1 + arr_f[0] * f + arr_f[12]) * f2, (arr_f[5] * f1 + arr_f[1] * f + arr_f[13]) * f2);
    }

    public static final l map-impl(float[] arr_f, l l0) {
        long v = I0.map-MK-Hz9U(arr_f, j.Offset(l0.getLeft(), l0.getTop()));
        long v1 = I0.map-MK-Hz9U(arr_f, j.Offset(l0.getLeft(), l0.getBottom()));
        long v2 = I0.map-MK-Hz9U(arr_f, j.Offset(l0.getRight(), l0.getTop()));
        long v3 = I0.map-MK-Hz9U(arr_f, j.Offset(l0.getRight(), l0.getBottom()));
        return new l(Math.min(Math.min(i.getX-impl(v), i.getX-impl(v1)), Math.min(i.getX-impl(v2), i.getX-impl(v3))), Math.min(Math.min(i.getY-impl(v), i.getY-impl(v1)), Math.min(i.getY-impl(v2), i.getY-impl(v3))), Math.max(Math.max(i.getX-impl(v), i.getX-impl(v1)), Math.max(i.getX-impl(v2), i.getX-impl(v3))), Math.max(Math.max(i.getY-impl(v), i.getY-impl(v1)), Math.max(i.getY-impl(v2), i.getY-impl(v3))));
    }

    public static final void map-impl(float[] arr_f, f f0) {
        long v = I0.map-MK-Hz9U(arr_f, j.Offset(f0.getLeft(), f0.getTop()));
        long v1 = I0.map-MK-Hz9U(arr_f, j.Offset(f0.getLeft(), f0.getBottom()));
        long v2 = I0.map-MK-Hz9U(arr_f, j.Offset(f0.getRight(), f0.getTop()));
        long v3 = I0.map-MK-Hz9U(arr_f, j.Offset(f0.getRight(), f0.getBottom()));
        f0.setLeft(Math.min(Math.min(i.getX-impl(v), i.getX-impl(v1)), Math.min(i.getX-impl(v2), i.getX-impl(v3))));
        f0.setTop(Math.min(Math.min(i.getY-impl(v), i.getY-impl(v1)), Math.min(i.getY-impl(v2), i.getY-impl(v3))));
        f0.setRight(Math.max(Math.max(i.getX-impl(v), i.getX-impl(v1)), Math.max(i.getX-impl(v2), i.getX-impl(v3))));
        f0.setBottom(Math.max(Math.max(i.getY-impl(v), i.getY-impl(v1)), Math.max(i.getY-impl(v2), i.getY-impl(v3))));
    }

    public static final void reset-impl(float[] arr_f) {
        for(int v = 0; v < 4; ++v) {
            for(int v1 = 0; v1 < 4; ++v1) {
                arr_f[v1 * 4 + v] = v == v1 ? 1.0f : 0.0f;
            }
        }
    }

    public static final void rotateX-impl(float[] arr_f, float f) {
        double f1 = ((double)f) * 3.141593 / 180.0;
        float f2 = (float)Math.cos(f1);
        float f3 = (float)Math.sin(f1);
        float f4 = arr_f[1];
        float f5 = f4 * f2 - arr_f[2] * f3;
        float f6 = arr_f[2] * f2 + f4 * f3;
        float f7 = arr_f[5];
        float f8 = f7 * f2 - arr_f[6] * f3;
        float f9 = arr_f[6] * f2 + f7 * f3;
        float f10 = arr_f[9];
        float f11 = f10 * f2 - arr_f[10] * f3;
        float f12 = arr_f[10] * f2 + f10 * f3;
        float f13 = arr_f[13];
        float f14 = f13 * f2 - arr_f[14] * f3;
        float f15 = arr_f[14] * f2 + f13 * f3;
        arr_f[1] = f5;
        arr_f[2] = f6;
        arr_f[5] = f8;
        arr_f[6] = f9;
        arr_f[9] = f11;
        arr_f[10] = f12;
        arr_f[13] = f14;
        arr_f[14] = f15;
    }

    public static final void rotateY-impl(float[] arr_f, float f) {
        double f1 = ((double)f) * 3.141593 / 180.0;
        float f2 = (float)Math.cos(f1);
        float f3 = (float)Math.sin(f1);
        float f4 = arr_f[0];
        float f5 = arr_f[2] * f3 + f4 * f2;
        float f6 = arr_f[2] * f2 + -f4 * f3;
        float f7 = arr_f[4];
        float f8 = arr_f[6] * f3 + f7 * f2;
        float f9 = arr_f[6] * f2 + -f7 * f3;
        float f10 = arr_f[8];
        float f11 = arr_f[10] * f3 + f10 * f2;
        float f12 = arr_f[10] * f2 + -f10 * f3;
        float f13 = arr_f[12];
        float f14 = arr_f[14] * f3 + f13 * f2;
        float f15 = arr_f[14] * f2 + -f13 * f3;
        arr_f[0] = f5;
        arr_f[2] = f6;
        arr_f[4] = f8;
        arr_f[6] = f9;
        arr_f[8] = f11;
        arr_f[10] = f12;
        arr_f[12] = f14;
        arr_f[14] = f15;
    }

    public static final void rotateZ-impl(float[] arr_f, float f) {
        double f1 = ((double)f) * 3.141593 / 180.0;
        float f2 = (float)Math.cos(f1);
        float f3 = (float)Math.sin(f1);
        float f4 = arr_f[0];
        float f5 = f3 * arr_f[4] + f2 * f4;
        float f6 = arr_f[4] * f2 + f4 * -f3;
        float f7 = arr_f[1];
        float f8 = f3 * arr_f[5] + f2 * f7;
        float f9 = arr_f[5] * f2 + f7 * -f3;
        float f10 = arr_f[2];
        float f11 = f3 * arr_f[6] + f2 * f10;
        float f12 = arr_f[6] * f2 + f10 * -f3;
        float f13 = arr_f[3];
        float f14 = f3 * arr_f[7] + f2 * f13;
        float f15 = f2 * arr_f[7] + -f3 * f13;
        arr_f[0] = f5;
        arr_f[1] = f8;
        arr_f[2] = f11;
        arr_f[3] = f14;
        arr_f[4] = f6;
        arr_f[5] = f9;
        arr_f[6] = f12;
        arr_f[7] = f15;
    }

    public static final void scale-impl(float[] arr_f, float f, float f1, float f2) {
        arr_f[0] *= f;
        arr_f[1] *= f;
        arr_f[2] *= f;
        arr_f[3] *= f;
        arr_f[4] *= f1;
        arr_f[5] *= f1;
        arr_f[6] *= f1;
        arr_f[7] *= f1;
        arr_f[8] *= f2;
        arr_f[9] *= f2;
        arr_f[10] *= f2;
        arr_f[11] *= f2;
    }

    public static void scale-impl$default(float[] arr_f, float f, float f1, float f2, int v, Object object0) {
        if((v & 1) != 0) {
            f = 1.0f;
        }
        if((v & 2) != 0) {
            f1 = 1.0f;
        }
        if((v & 4) != 0) {
            f2 = 1.0f;
        }
        I0.scale-impl(arr_f, f, f1, f2);
    }

    public static final void set-impl(float[] arr_f, int v, int v1, float f) {
        arr_f[v * 4 + v1] = f;
    }

    public static final void setFrom-58bKbWc(float[] arr_f, float[] arr_f1) {
        for(int v = 0; v < 16; ++v) {
            arr_f[v] = arr_f1[v];
        }
    }

    public static final void timesAssign-58bKbWc(float[] arr_f, float[] arr_f1) {
        float f = J0.access$dot-p89u6pk(arr_f, 0, arr_f1, 0);
        float f1 = J0.access$dot-p89u6pk(arr_f, 0, arr_f1, 1);
        float f2 = J0.access$dot-p89u6pk(arr_f, 0, arr_f1, 2);
        float f3 = J0.access$dot-p89u6pk(arr_f, 0, arr_f1, 3);
        float f4 = J0.access$dot-p89u6pk(arr_f, 1, arr_f1, 0);
        float f5 = J0.access$dot-p89u6pk(arr_f, 1, arr_f1, 1);
        float f6 = J0.access$dot-p89u6pk(arr_f, 1, arr_f1, 2);
        float f7 = J0.access$dot-p89u6pk(arr_f, 1, arr_f1, 3);
        float f8 = J0.access$dot-p89u6pk(arr_f, 2, arr_f1, 0);
        float f9 = J0.access$dot-p89u6pk(arr_f, 2, arr_f1, 1);
        float f10 = J0.access$dot-p89u6pk(arr_f, 2, arr_f1, 2);
        float f11 = J0.access$dot-p89u6pk(arr_f, 2, arr_f1, 3);
        float f12 = J0.access$dot-p89u6pk(arr_f, 3, arr_f1, 0);
        float f13 = J0.access$dot-p89u6pk(arr_f, 3, arr_f1, 1);
        float f14 = J0.access$dot-p89u6pk(arr_f, 3, arr_f1, 2);
        float f15 = J0.access$dot-p89u6pk(arr_f, 3, arr_f1, 3);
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
    }

    @Override
    public String toString() {
        return I0.toString-impl(this.a);
    }

    public static String toString-impl(float[] arr_f) {
        return G.trimIndent(("\n            |" + arr_f[0] + ' ' + arr_f[1] + ' ' + arr_f[2] + ' ' + arr_f[3] + "|\n            |" + arr_f[4] + ' ' + arr_f[5] + ' ' + arr_f[6] + ' ' + arr_f[7] + "|\n            |" + arr_f[8] + ' ' + arr_f[9] + ' ' + arr_f[10] + ' ' + arr_f[11] + "|\n            |" + arr_f[12] + ' ' + arr_f[13] + ' ' + arr_f[14] + ' ' + arr_f[15] + "|\n        "));
    }

    public static final void translate-impl(float[] arr_f, float f, float f1, float f2) {
        float f3 = arr_f[8] * f2 + (arr_f[4] * f1 + arr_f[0] * f) + arr_f[12];
        float f4 = arr_f[9] * f2 + (arr_f[5] * f1 + arr_f[1] * f) + arr_f[13];
        float f5 = arr_f[10] * f2 + (arr_f[6] * f1 + arr_f[2] * f) + arr_f[14];
        float f6 = arr_f[11] * f2 + (arr_f[7] * f1 + arr_f[3] * f) + arr_f[15];
        arr_f[12] = f3;
        arr_f[13] = f4;
        arr_f[14] = f5;
        arr_f[15] = f6;
    }

    public static void translate-impl$default(float[] arr_f, float f, float f1, float f2, int v, Object object0) {
        if((v & 1) != 0) {
            f = 0.0f;
        }
        if((v & 2) != 0) {
            f1 = 0.0f;
        }
        if((v & 4) != 0) {
            f2 = 0.0f;
        }
        I0.translate-impl(arr_f, f, f1, f2);
    }

    public final float[] unbox-impl() {
        return this.a;
    }
}

