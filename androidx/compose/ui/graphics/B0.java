package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.colorspace.i;
import androidx.compose.ui.graphics.colorspace.j;
import androidx.compose.ui.graphics.colorspace.k;
import kotlin.D;

public final class b0 {
    public static final a0 Companion;
    public final long a;
    public static final long b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;
    public static final long h;
    public static final long i;
    public static final long j;
    public static final long k;
    public static final long l;
    public static final long m;
    public static final long n;

    static {
        b0.Companion = new a0(null);
        b0.b = e0.Color(0xFF000000L);
        b0.c = e0.Color(0xFF444444L);
        b0.d = e0.Color(0xFF888888L);
        b0.e = e0.Color(0xFFCCCCCCL);
        b0.f = e0.Color(0xFFFFFFFFL);
        b0.g = e0.Color(0xFFFF0000L);
        b0.h = e0.Color(0xFF00FF00L);
        b0.i = e0.Color(0xFF0000FFL);
        b0.j = e0.Color(0xFFFFFF00L);
        b0.k = e0.Color(0xFF00FFFFL);
        b0.l = e0.Color(0xFFFF00FFL);
        b0.m = e0.Color(0);
        b0.n = e0.Color(0.0f, 0.0f, 0.0f, 0.0f, k.INSTANCE.getUnspecified$ui_graphics_release());
    }

    public b0(long v) {
        super();
        this.a = v;
    }

    public static final long access$getBlack$cp() {
        return b0.b;
    }

    public static final long access$getBlue$cp() {
        return b0.i;
    }

    public static final long access$getCyan$cp() {
        return b0.k;
    }

    public static final long access$getDarkGray$cp() {
        return b0.c;
    }

    public static final long access$getGray$cp() {
        return b0.d;
    }

    public static final long access$getGreen$cp() {
        return b0.h;
    }

    public static final long access$getLightGray$cp() {
        return b0.e;
    }

    public static final long access$getMagenta$cp() {
        return b0.l;
    }

    public static final long access$getRed$cp() {
        return b0.g;
    }

    public static final long access$getTransparent$cp() {
        return b0.m;
    }

    public static final long access$getUnspecified$cp() {
        return b0.n;
    }

    public static final long access$getWhite$cp() {
        return b0.f;
    }

    public static final long access$getYellow$cp() {
        return b0.j;
    }

    public static final b0 box-impl(long v) {
        return new b0(v);
    }

    public static final float component1-impl(long v) {
        return b0.getRed-impl(v);
    }

    public static final float component2-impl(long v) {
        return b0.getGreen-impl(v);
    }

    public static final float component3-impl(long v) {
        return b0.getBlue-impl(v);
    }

    public static final float component4-impl(long v) {
        return b0.getAlpha-impl(v);
    }

    public static final i component5-impl(long v) {
        return b0.getColorSpace-impl(v);
    }

    public static long constructor-impl(long v) [...] // Inlined contents

    public static final long convert-vNxB06k(long v, i i0) {
        return j.connect-YBCOT_4$default(b0.getColorSpace-impl(v), i0, 0, 2, null).transformToColor-l2rxGTc$ui_graphics_release(v);
    }

    public static final long copy-wmQWz5c(long v, float f, float f1, float f2, float f3) {
        return e0.Color(f1, f2, f3, f, b0.getColorSpace-impl(v));
    }

    public static long copy-wmQWz5c$default(long v, float f, float f1, float f2, float f3, int v1, Object object0) {
        if((v1 & 1) != 0) {
            f = b0.getAlpha-impl(v);
        }
        if((v1 & 2) != 0) {
            f1 = b0.getRed-impl(v);
        }
        if((v1 & 4) != 0) {
            f2 = b0.getGreen-impl(v);
        }
        if((v1 & 8) != 0) {
            f3 = b0.getBlue-impl(v);
        }
        return b0.copy-wmQWz5c(v, f, f1, f2, f3);
    }

    @Override
    public boolean equals(Object object0) {
        return b0.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(long v, Object object0) {
        return object0 instanceof b0 ? v == ((b0)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(long v, long v1) {
        return D.equals-impl0(v, v1);
    }

    public static void getAlpha$annotations() {
    }

    public static final float getAlpha-impl(long v) {
        return (0x3FL & v) == 0L ? ((float)(((double)((v >>> 56 & 0xFFL) >>> 11)) * 2048.0 + ((double)(v >>> 56 & 0xFFL)))) / 255.0f : ((float)(((double)((v >>> 6 & 0x3FFL) >>> 11)) * 2048.0 + ((double)(v >>> 6 & 0x3FFL)))) / 1023.0f;
    }

    public static void getBlue$annotations() {
    }

    public static final float getBlue-impl(long v) {
        if((0x3FL & v) == 0L) {
            return ((float)(((double)((v >>> 0x20 & 0xFFL) >>> 11)) * 2048.0 + ((double)(v >>> 0x20 & 0xFFL)))) / 255.0f;
        }
        int v1 = (short)(((int)(v >>> 16 & 0xFFFFL)));
        int v2 = (0xFFFF & v1) >>> 10 & 0x1F;
        if(v2 == 0) {
            if((v1 & 0x3FF) != 0) {
                float f = Float.intBitsToFloat((v1 & 0x3FF) + 0x3F000000) - t0.access$getFp32DenormalFloat$p();
                return (0x8000 & v1) == 0 ? f : -f;
            }
            return Float.intBitsToFloat((0x8000 & v1) << 16);
        }
        int v3 = (v1 & 0x3FF) << 13;
        if(v2 == 0x1F) {
            if(v3 != 0) {
                v3 |= 0x400000;
            }
            return Float.intBitsToFloat(0x7F800000 | (0x8000 & v1) << 16 | v3);
        }
        return Float.intBitsToFloat(v2 + 0x70 << 23 | (0x8000 & v1) << 16 | v3);
    }

    public static void getColorSpace$annotations() {
    }

    public static final i getColorSpace-impl(long v) {
        return k.INSTANCE.getColorSpacesArray$ui_graphics_release()[((int)(v & 0x3FL))];
    }

    public static void getGreen$annotations() {
    }

    public static final float getGreen-impl(long v) {
        if((0x3FL & v) == 0L) {
            return ((float)(((double)((v >>> 40 & 0xFFL) >>> 11)) * 2048.0 + ((double)(v >>> 40 & 0xFFL)))) / 255.0f;
        }
        int v1 = (short)(((int)(v >>> 0x20 & 0xFFFFL)));
        int v2 = (0xFFFF & v1) >>> 10 & 0x1F;
        if(v2 == 0) {
            if((v1 & 0x3FF) != 0) {
                float f = Float.intBitsToFloat((v1 & 0x3FF) + 0x3F000000) - t0.access$getFp32DenormalFloat$p();
                return (0x8000 & v1) == 0 ? f : -f;
            }
            return Float.intBitsToFloat((0x8000 & v1) << 16);
        }
        int v3 = (v1 & 0x3FF) << 13;
        if(v2 == 0x1F) {
            if(v3 != 0) {
                v3 |= 0x400000;
            }
            return Float.intBitsToFloat(0x7F800000 | (0x8000 & v1) << 16 | v3);
        }
        return Float.intBitsToFloat(v2 + 0x70 << 23 | (0x8000 & v1) << 16 | v3);
    }

    public static void getRed$annotations() {
    }

    public static final float getRed-impl(long v) {
        if(Long.compare(0x3FL & v, 0L) == 0) {
            return ((float)(((double)((v >>> 0x30 & 0xFFL) >>> 11)) * 2048.0 + ((double)(v >>> 0x30 & 0xFFL)))) / 255.0f;
        }
        int v1 = (short)(((int)(v >>> 0x30 & 0xFFFFL)));
        int v2 = (0xFFFF & v1) >>> 10 & 0x1F;
        if(v2 == 0) {
            if((v1 & 0x3FF) != 0) {
                float f = Float.intBitsToFloat((v1 & 0x3FF) + 0x3F000000) - t0.access$getFp32DenormalFloat$p();
                return (0x8000 & v1) == 0 ? f : -f;
            }
            return Float.intBitsToFloat((0x8000 & v1) << 16);
        }
        int v3 = (v1 & 0x3FF) << 13;
        if(v2 == 0x1F) {
            if(v3 != 0) {
                v3 |= 0x400000;
            }
            return Float.intBitsToFloat(0x7F800000 | (0x8000 & v1) << 16 | v3);
        }
        return Float.intBitsToFloat(v2 + 0x70 << 23 | (0x8000 & v1) << 16 | v3);
    }

    public final long getValue-s-VKNKU() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return b0.hashCode-impl(this.a);
    }

    public static int hashCode-impl(long v) {
        return D.hashCode-impl(v);
    }

    @Override
    public String toString() {
        return b0.toString-impl(this.a);
    }

    public static String toString-impl(long v) {
        return "Color(" + b0.getRed-impl(v) + ", " + b0.getGreen-impl(v) + ", " + b0.getBlue-impl(v) + ", " + b0.getAlpha-impl(v) + ", " + b0.getColorSpace-impl(v).getName() + ')';
    }

    public final long unbox-impl() {
        return this.a;
    }
}

