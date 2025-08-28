package androidx.compose.ui.graphics;

import U7.a;
import androidx.compose.ui.graphics.colorspace.Rgb;
import androidx.compose.ui.graphics.colorspace.g;
import androidx.compose.ui.graphics.colorspace.i;
import androidx.compose.ui.graphics.colorspace.k;
import androidx.compose.ui.graphics.colorspace.q;
import kotlin.D;
import kotlin.jvm.internal.A;

public abstract class e0 {
    public static final long UnspecifiedColor = 16L;

    public static final long Color(float f, float f1, float f2, float f3, i i0) {
        int v18;
        int v16;
        int v12;
        int v10;
        int v6;
        int v4;
        float f4 = 1.0f;
        float f5 = 0.0f;
        if(i0.isSrgb()) {
            float f6 = f3 < 0.0f ? 0.0f : f3;
            if(f6 > 1.0f) {
                f6 = 1.0f;
            }
            float f7 = f < 0.0f ? 0.0f : f;
            if(f7 > 1.0f) {
                f7 = 1.0f;
            }
            float f8 = f1 < 0.0f ? 0.0f : f1;
            if(f8 > 1.0f) {
                f8 = 1.0f;
            }
            if(f2 >= 0.0f) {
                f5 = f2;
            }
            if(f5 <= 1.0f) {
                f4 = f5;
            }
            return ((long)(((int)(f6 * 255.0f + 0.5f)) << 24 | ((int)(f7 * 255.0f + 0.5f)) << 16 | ((int)(f8 * 255.0f + 0.5f)) << 8 | ((int)(f4 * 255.0f + 0.5f)))) << 0x20;
        }
        if(i0.getComponentCount() != 3) {
            E0.throwIllegalArgumentException("Color only works with ColorSpaces with 3 components");
        }
        int v = i0.getId$ui_graphics_release();
        if(v == -1) {
            E0.throwIllegalArgumentException("Unknown color space, please use a color space in ColorSpaces");
        }
        float f9 = i0.getMinValue(0);
        float f10 = i0.getMaxValue(0);
        if(f >= f9) {
            f9 = f;
        }
        if(f9 <= f10) {
            f10 = f9;
        }
        int v1 = Float.floatToRawIntBits(f10);
        int v2 = v1 >>> 23 & 0xFF;
        int v3 = 0x200;
        if(v2 == 0xFF) {
            v4 = ((v1 & 0x7FFFFF) == 0 ? 0 : 0x200) | (v1 >>> 0x1F << 15 | 0x7C00);
        }
        else if(v2 - 0x70 >= 0x1F) {
            v4 = v1 >>> 0x1F << 15 | 0xC400;
        }
        else if(v2 - 0x70 <= 0) {
            if(v2 - 0x70 >= -10) {
                int v5 = (v1 & 0x7FFFFF | 0x800000) >> 0x71 - v2;
                v6 = ((v5 & 0x1000) == 0 ? (v1 & 0x7FFFFF | 0x800000) >> 0x71 - v2 : v5 + 0x2000) >> 13;
            }
            else {
                v6 = 0;
            }
            v4 = v6 | v1 >>> 0x1F << 15;
        }
        else {
            int v7 = (v1 & 0x7FFFFF) >> 13;
            v4 = (v1 & 0x1000) == 0 ? v7 | (v1 >>> 0x1F << 15 | v2 - 0x70 << 10) : (v2 - 0x70 << 10 | v7) + 1 | v1 >>> 0x1F << 15;
        }
        float f11 = i0.getMinValue(1);
        float f12 = i0.getMaxValue(1);
        if(f1 >= f11) {
            f11 = f1;
        }
        if(f11 <= f12) {
            f12 = f11;
        }
        int v8 = Float.floatToRawIntBits(f12);
        int v9 = v8 >>> 23 & 0xFF;
        if(v9 == 0xFF) {
            v10 = ((v8 & 0x7FFFFF) == 0 ? 0 : 0x200) | (v8 >>> 0x1F << 15 | 0x7C00);
        }
        else if(v9 - 0x70 >= 0x1F) {
            v10 = v8 >>> 0x1F << 15 | 0xC400;
        }
        else if(v9 - 0x70 <= 0) {
            if(v9 - 0x70 >= -10) {
                int v11 = (v8 & 0x7FFFFF | 0x800000) >> 0x71 - v9;
                v12 = ((v11 & 0x1000) == 0 ? (v8 & 0x7FFFFF | 0x800000) >> 0x71 - v9 : v11 + 0x2000) >> 13;
            }
            else {
                v12 = 0;
            }
            v10 = v12 | v8 >>> 0x1F << 15;
        }
        else {
            int v13 = (v8 & 0x7FFFFF) >> 13;
            v10 = (v8 & 0x1000) == 0 ? v13 | (v8 >>> 0x1F << 15 | v9 - 0x70 << 10) : (v9 - 0x70 << 10 | v13) + 1 | v8 >>> 0x1F << 15;
        }
        float f13 = i0.getMinValue(2);
        float f14 = i0.getMaxValue(2);
        if(f2 >= f13) {
            f13 = f2;
        }
        if(f13 <= f14) {
            f14 = f13;
        }
        int v14 = Float.floatToRawIntBits(f14);
        int v15 = v14 >>> 23 & 0xFF;
        if(v15 == 0xFF) {
            if((0x7FFFFF & v14) == 0) {
                v3 = 0;
            }
            v16 = v14 >>> 0x1F << 15 | 0x7C00 | v3;
        }
        else if(v15 - 0x70 >= 0x1F) {
            v16 = v14 >>> 0x1F << 15 | 0xC400;
        }
        else if(v15 - 0x70 <= 0) {
            if(v15 - 0x70 >= -10) {
                int v17 = (0x7FFFFF & v14 | 0x800000) >> 0x71 - v15;
                v18 = ((v17 & 0x1000) == 0 ? (0x7FFFFF & v14 | 0x800000) >> 0x71 - v15 : v17 + 0x2000) >> 13;
            }
            else {
                v18 = 0;
            }
            v16 = v14 >>> 0x1F << 15 | v18;
        }
        else {
            int v19 = (0x7FFFFF & v14) >> 13;
            v16 = (v14 & 0x1000) == 0 ? v14 >>> 0x1F << 15 | v15 - 0x70 << 10 | v19 : (v15 - 0x70 << 10 | v19) + 1 | v14 >>> 0x1F << 15;
        }
        if(f3 >= 0.0f) {
            f5 = f3;
        }
        if(f5 <= 1.0f) {
            f4 = f5;
        }
        return ((long)v) & 0x3FL | ((((long)(((int)(f4 * 1023.0f + 0.5f)))) & 0x3FFL) << 6 | ((((long)(((short)v4))) & 0xFFFFL) << 0x30 | (((long)(((short)v10))) & 0xFFFFL) << 0x20 | (0xFFFFL & ((long)(((short)v16)))) << 16));
    }

    public static final long Color(int v) {
        return ((long)v) << 0x20;
    }

    public static final long Color(int v, int v1, int v2, int v3) {
        return e0.Color((v & 0xFF) << 16 | (v3 & 0xFF) << 24 | (v1 & 0xFF) << 8 | v2 & 0xFF);
    }

    public static final long Color(long v) {
        return v << 0x20;
    }

    public static long Color$default(float f, float f1, float f2, float f3, i i0, int v, Object object0) {
        if((v & 8) != 0) {
            f3 = 1.0f;
        }
        if((v & 16) != 0) {
            i0 = k.INSTANCE.getSrgb();
        }
        return e0.Color(f, f1, f2, f3, i0);
    }

    public static long Color$default(int v, int v1, int v2, int v3, int v4, Object object0) {
        if((v4 & 8) != 0) {
            v3 = 0xFF;
        }
        return e0.Color(v, v1, v2, v3);
    }

    public static final long UncheckedColor(float f, float f1, float f2, float f3, i i0) {
        int v11;
        int v9;
        int v5;
        int v3;
        if(i0.isSrgb()) {
            return ((long)(((int)(f3 * 255.0f + 0.5f)) << 24 | ((int)(f * 255.0f + 0.5f)) << 16 | ((int)(f1 * 255.0f + 0.5f)) << 8 | ((int)(255.0f * f2 + 0.5f)))) << 0x20;
        }
        int v = Float.floatToRawIntBits(f);
        int v1 = v >>> 23 & 0xFF;
        int v2 = 0x200;
        if(v1 == 0xFF) {
            v3 = ((v & 0x7FFFFF) == 0 ? 0 : 0x200) | (v >>> 0x1F << 15 | 0x7C00);
        }
        else if(v1 - 0x70 >= 0x1F) {
            v3 = v >>> 0x1F << 15 | 0xC400;
        }
        else if(v1 - 0x70 <= 0) {
            if(v1 - 0x70 >= -10) {
                int v4 = (v & 0x7FFFFF | 0x800000) >> 0x71 - v1;
                v5 = ((v4 & 0x1000) == 0 ? (v & 0x7FFFFF | 0x800000) >> 0x71 - v1 : v4 + 0x2000) >> 13;
            }
            else {
                v5 = 0;
            }
            v3 = v5 | v >>> 0x1F << 15;
        }
        else {
            int v6 = (v & 0x7FFFFF) >> 13;
            v3 = (v & 0x1000) == 0 ? v6 | (v >>> 0x1F << 15 | v1 - 0x70 << 10) : (v1 - 0x70 << 10 | v6) + 1 | v >>> 0x1F << 15;
        }
        int v7 = Float.floatToRawIntBits(f1);
        int v8 = v7 >>> 23 & 0xFF;
        if(v8 == 0xFF) {
            v9 = ((v7 & 0x7FFFFF) == 0 ? 0 : 0x200) | (v7 >>> 0x1F << 15 | 0x7C00);
        }
        else if(v8 - 0x70 >= 0x1F) {
            v9 = v7 >>> 0x1F << 15 | 0xC400;
        }
        else if(v8 - 0x70 <= 0) {
            if(v8 - 0x70 >= -10) {
                int v10 = (v7 & 0x7FFFFF | 0x800000) >> 0x71 - v8;
                v11 = ((v10 & 0x1000) == 0 ? (v7 & 0x7FFFFF | 0x800000) >> 0x71 - v8 : v10 + 0x2000) >> 13;
            }
            else {
                v11 = 0;
            }
            v9 = v11 | v7 >>> 0x1F << 15;
        }
        else {
            int v12 = (v7 & 0x7FFFFF) >> 13;
            v9 = (v7 & 0x1000) == 0 ? v12 | (v7 >>> 0x1F << 15 | v8 - 0x70 << 10) : (v8 - 0x70 << 10 | v12) + 1 | v7 >>> 0x1F << 15;
        }
        int v13 = Float.floatToRawIntBits(f2);
        int v14 = v13 >>> 23 & 0xFF;
        if(v14 == 0xFF) {
            if((0x7FFFFF & v13) == 0) {
                v2 = 0;
            }
            return (((long)(((short)v9))) & 0xFFFFL) << 0x20 | (((long)(((short)v3))) & 0xFFFFL) << 0x30 | (((long)(((short)(v13 >>> 0x1F << 15 | 0x7C00 | v2)))) & 0xFFFFL) << 16 | (((long)(((int)(Math.max(0.0f, Math.min(f3, 1.0f)) * 1023.0f + 0.5f)))) & 0x3FFL) << 6 | ((long)i0.getId$ui_graphics_release()) & 0x3FL;
        }
        if(v14 - 0x70 >= 0x1F) {
            return (((long)(((short)v9))) & 0xFFFFL) << 0x20 | (((long)(((short)v3))) & 0xFFFFL) << 0x30 | (((long)(((short)(v13 >>> 0x1F << 15 | 0xC400)))) & 0xFFFFL) << 16 | (((long)(((int)(Math.max(0.0f, Math.min(f3, 1.0f)) * 1023.0f + 0.5f)))) & 0x3FFL) << 6 | ((long)i0.getId$ui_graphics_release()) & 0x3FL;
        }
        if(v14 - 0x70 <= 0) {
            if(v14 - 0x70 >= -10) {
                int v15 = (0x7FFFFF & v13 | 0x800000) >> 0x71 - v14;
                return (((long)(((short)v9))) & 0xFFFFL) << 0x20 | (((long)(((short)v3))) & 0xFFFFL) << 0x30 | (((long)(((short)(v13 >>> 0x1F << 15 | ((v15 & 0x1000) == 0 ? (0x7FFFFF & v13 | 0x800000) >> 0x71 - v14 : v15 + 0x2000) >> 13)))) & 0xFFFFL) << 16 | (((long)(((int)(Math.max(0.0f, Math.min(f3, 1.0f)) * 1023.0f + 0.5f)))) & 0x3FFL) << 6 | ((long)i0.getId$ui_graphics_release()) & 0x3FL;
            }
            return (((long)(((short)v9))) & 0xFFFFL) << 0x20 | (((long)(((short)v3))) & 0xFFFFL) << 0x30 | (((long)(((short)(v13 >>> 0x1F << 15)))) & 0xFFFFL) << 16 | (((long)(((int)(Math.max(0.0f, Math.min(f3, 1.0f)) * 1023.0f + 0.5f)))) & 0x3FFL) << 6 | ((long)i0.getId$ui_graphics_release()) & 0x3FL;
        }
        int v16 = (0x7FFFFF & v13) >> 13;
        return (v13 & 0x1000) == 0 ? (((long)(((short)v9))) & 0xFFFFL) << 0x20 | (((long)(((short)v3))) & 0xFFFFL) << 0x30 | (((long)(((short)(v13 >>> 0x1F << 15 | v14 - 0x70 << 10 | v16)))) & 0xFFFFL) << 16 | (((long)(((int)(Math.max(0.0f, Math.min(f3, 1.0f)) * 1023.0f + 0.5f)))) & 0x3FFL) << 6 | ((long)i0.getId$ui_graphics_release()) & 0x3FL : (((long)(((short)v9))) & 0xFFFFL) << 0x20 | (((long)(((short)v3))) & 0xFFFFL) << 0x30 | (((long)(((short)((v14 - 0x70 << 10 | v16) + 1 | v13 >>> 0x1F << 15)))) & 0xFFFFL) << 16 | (((long)(((int)(Math.max(0.0f, Math.min(f3, 1.0f)) * 1023.0f + 0.5f)))) & 0x3FFL) << 6 | ((long)i0.getId$ui_graphics_release()) & 0x3FL;
    }

    public static long UncheckedColor$default(float f, float f1, float f2, float f3, i i0, int v, Object object0) {
        if((v & 8) != 0) {
            f3 = 1.0f;
        }
        if((v & 16) != 0) {
            i0 = k.INSTANCE.getSrgb();
        }
        return e0.UncheckedColor(f, f1, f2, f3, i0);
    }

    public static final long compositeOver--OWjLjI(long v, long v1) {
        long v2 = b0.convert-vNxB06k(v, b0.getColorSpace-impl(v1));
        float f = b0.getAlpha-impl(v1);
        float f1 = b0.getAlpha-impl(v2);
        float f2 = f * (1.0f - f1) + f1;
        float f3 = b0.getRed-impl(v2);
        float f4 = b0.getRed-impl(v1);
        float f5 = 0.0f;
        int v3 = Float.compare(f2, 0.0f);
        float f6 = b0.getGreen-impl(v2);
        float f7 = b0.getGreen-impl(v1);
        float f8 = b0.getBlue-impl(v2);
        float f9 = b0.getBlue-impl(v1);
        if(v3 != 0) {
            f5 = (f9 * f * (1.0f - f1) + f8 * f1) / f2;
        }
        return e0.UncheckedColor((v3 == 0 ? 0.0f : (f4 * f * (1.0f - f1) + f3 * f1) / f2), (v3 == 0 ? 0.0f : (f7 * f * (1.0f - f1) + f6 * f1) / f2), f5, f2, b0.getColorSpace-impl(v1));
    }

    public static void getUnspecifiedColor$annotations() {
    }

    public static final boolean isSpecified-8_81llA(long v) {
        return v != 16L;
    }

    public static void isSpecified-8_81llA$annotations(long v) {
    }

    public static final boolean isUnspecified-8_81llA(long v) {
        return v == 16L;
    }

    public static void isUnspecified-8_81llA$annotations(long v) {
    }

    public static final long lerp-jxsXWHM(long v, long v1, float f) {
        i i0 = k.INSTANCE.getOklab();
        long v2 = b0.convert-vNxB06k(v, i0);
        long v3 = b0.convert-vNxB06k(v1, i0);
        float f1 = b0.getAlpha-impl(v2);
        float f2 = b0.getRed-impl(v2);
        float f3 = b0.getGreen-impl(v2);
        float f4 = b0.getBlue-impl(v2);
        float f5 = b0.getAlpha-impl(v3);
        float f6 = b0.getRed-impl(v3);
        float f7 = b0.getGreen-impl(v3);
        float f8 = b0.getBlue-impl(v3);
        if(f < 0.0f) {
            f = 0.0f;
        }
        if(f > 1.0f) {
            f = 1.0f;
        }
        return b0.convert-vNxB06k(e0.UncheckedColor(f * f6 + (1.0f - f) * f2, f * f7 + (1.0f - f) * f3, f * f8 + (1.0f - f) * f4, f * f5 + (1.0f - f) * f1, i0), b0.getColorSpace-impl(v1));
    }

    public static final float luminance-8_81llA(long v) {
        i i0 = b0.getColorSpace-impl(v);
        if(!g.equals-impl0(i0.getModel-xdoWZVw(), g.Companion.getRgb-xdoWZVw())) {
            E0.throwIllegalArgumentException(("The specified color must be encoded in an RGB color space. The supplied color space is " + g.toString-impl(i0.getModel-xdoWZVw())));
        }
        A.checkNotNull(i0, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
        q q0 = ((Rgb)i0).getEotfFunc$ui_graphics_release();
        double f = q0.invoke(((double)b0.getRed-impl(v)));
        double f1 = q0.invoke(((double)b0.getGreen-impl(v)));
        float f2 = (float)(q0.invoke(((double)b0.getBlue-impl(v))) * 0.0722 + (f1 * 0.7152 + f * 0.2126));
        if(f2 < 0.0f) {
            f2 = 0.0f;
        }
        return f2 > 1.0f ? 1.0f : f2;
    }

    public static final long takeOrElse-DxMtmZc(long v, a a0) {
        return v == 16L ? ((b0)a0.invoke()).unbox-impl() : v;
    }

    public static final int toArgb-8_81llA(long v) {
        return (int)D.constructor-impl(b0.convert-vNxB06k(v, k.INSTANCE.getSrgb()) >>> 0x20);
    }
}

