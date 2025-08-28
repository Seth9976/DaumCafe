package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.colorspace.Rgb;
import androidx.compose.ui.graphics.colorspace.k;
import kotlin.jvm.internal.s;

public final class a0 {
    public a0(s s0) {
        super();
    }

    public static float a(float f, float f1, float f2, int v) {
        float f3 = (f / 30.0f + ((float)v)) % 12.0f;
        return f2 - Math.max(-1.0f, Math.min(f3 - 3.0f, Math.min(9.0f - f3, 1.0f))) * (Math.min(f2, 1.0f - f2) * f1);
    }

    public static float b(float f, float f1, float f2, int v) {
        float f3 = (f / 60.0f + ((float)v)) % 6.0f;
        return f2 - Math.max(0.0f, Math.min(f3, Math.min(4.0f - f3, 1.0f))) * (f1 * f2);
    }

    public final long getBlack-0d7_KjU() {
        return b0.access$getBlack$cp();
    }

    public static void getBlack-0d7_KjU$annotations() {
    }

    public final long getBlue-0d7_KjU() {
        return b0.access$getBlue$cp();
    }

    public static void getBlue-0d7_KjU$annotations() {
    }

    public final long getCyan-0d7_KjU() {
        return b0.access$getCyan$cp();
    }

    public static void getCyan-0d7_KjU$annotations() {
    }

    public final long getDarkGray-0d7_KjU() {
        return b0.access$getDarkGray$cp();
    }

    public static void getDarkGray-0d7_KjU$annotations() {
    }

    public final long getGray-0d7_KjU() {
        return b0.access$getGray$cp();
    }

    public static void getGray-0d7_KjU$annotations() {
    }

    public final long getGreen-0d7_KjU() {
        return b0.access$getGreen$cp();
    }

    public static void getGreen-0d7_KjU$annotations() {
    }

    public final long getLightGray-0d7_KjU() {
        return b0.access$getLightGray$cp();
    }

    public static void getLightGray-0d7_KjU$annotations() {
    }

    public final long getMagenta-0d7_KjU() {
        return b0.access$getMagenta$cp();
    }

    public static void getMagenta-0d7_KjU$annotations() {
    }

    public final long getRed-0d7_KjU() {
        return b0.access$getRed$cp();
    }

    public static void getRed-0d7_KjU$annotations() {
    }

    public final long getTransparent-0d7_KjU() {
        return b0.access$getTransparent$cp();
    }

    public static void getTransparent-0d7_KjU$annotations() {
    }

    public final long getUnspecified-0d7_KjU() {
        return b0.access$getUnspecified$cp();
    }

    public static void getUnspecified-0d7_KjU$annotations() {
    }

    public final long getWhite-0d7_KjU() {
        return b0.access$getWhite$cp();
    }

    public static void getWhite-0d7_KjU$annotations() {
    }

    public final long getYellow-0d7_KjU() {
        return b0.access$getYellow$cp();
    }

    public static void getYellow-0d7_KjU$annotations() {
    }

    public final long hsl-JlNiLsg(float f, float f1, float f2, float f3, Rgb rgb0) {
        if(0.0f > f || f > 360.0f || 0.0f > f1 || f1 > 1.0f || 0.0f > f2 || f2 > 1.0f) {
            E0.throwIllegalArgumentException(("HSL (" + f + ", " + f1 + ", " + f2 + ") must be in range (0..360, 0..1, 0..1)"));
        }
        return e0.Color(a0.a(f, f1, f2, 0), a0.a(f, f1, f2, 8), a0.a(f, f1, f2, 4), f3, rgb0);
    }

    public static long hsl-JlNiLsg$default(a0 a00, float f, float f1, float f2, float f3, Rgb rgb0, int v, Object object0) {
        if((v & 8) != 0) {
            f3 = 1.0f;
        }
        if((v & 16) != 0) {
            rgb0 = k.INSTANCE.getSrgb();
        }
        return a00.hsl-JlNiLsg(f, f1, f2, f3, rgb0);
    }

    public final long hsv-JlNiLsg(float f, float f1, float f2, float f3, Rgb rgb0) {
        if(0.0f > f || f > 360.0f || 0.0f > f1 || f1 > 1.0f || 0.0f > f2 || f2 > 1.0f) {
            E0.throwIllegalArgumentException(("HSV (" + f + ", " + f1 + ", " + f2 + ") must be in range (0..360, 0..1, 0..1)"));
        }
        return e0.Color(a0.b(f, f1, f2, 5), a0.b(f, f1, f2, 3), a0.b(f, f1, f2, 1), f3, rgb0);
    }

    public static long hsv-JlNiLsg$default(a0 a00, float f, float f1, float f2, float f3, Rgb rgb0, int v, Object object0) {
        if((v & 8) != 0) {
            f3 = 1.0f;
        }
        if((v & 16) != 0) {
            rgb0 = k.INSTANCE.getSrgb();
        }
        return a00.hsv-JlNiLsg(f, f1, f2, f3, rgb0);
    }
}

