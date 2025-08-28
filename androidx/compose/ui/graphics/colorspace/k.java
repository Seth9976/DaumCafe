package androidx.compose.ui.graphics.colorspace;

import N5.a;
import kotlin.jvm.internal.A;

public final class k {
    public static final k INSTANCE;
    public static final float[] a;
    public static final float[] b;
    public static final D c;
    public static final Rgb d;
    public static final Rgb e;
    public static final Rgb f;
    public static final Rgb g;
    public static final Rgb h;
    public static final Rgb i;
    public static final Rgb j;
    public static final Rgb k;
    public static final Rgb l;
    public static final Rgb m;
    public static final Rgb n;
    public static final Rgb o;
    public static final Rgb p;
    public static final Rgb q;
    public static final F r;
    public static final t s;
    public static final Rgb t;
    public static final v u;
    public static final i[] v;

    static {
        k.INSTANCE = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
        float[] arr_f = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        k.a = arr_f;
        float[] arr_f1 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        k.b = arr_f1;
        D d0 = new D(2.4, 0.947867, 0.052133, 0.077399, 0.04045, 0.0, 0.0, 0x60, null);
        k.c = d0;
        D d1 = new D(2.2, 0.947867, 0.052133, 0.077399, 0.04045, 0.0, 0.0, 0x60, null);
        Rgb rgb0 = new Rgb("sRGB IEC61966-2.1", arr_f, r.INSTANCE.getD65(), d0, 0);
        k.d = rgb0;
        Rgb rgb1 = new Rgb("sRGB IEC61966-2.1 (Linear)", arr_f, r.INSTANCE.getD65(), 1.0, 0.0f, 1.0f, 1);
        k.e = rgb1;
        a a0 = new a(12);
        a a1 = new a(13);
        Rgb rgb2 = new Rgb("scRGB-nl IEC 61966-2-2:2003", arr_f, r.INSTANCE.getD65(), null, a0, a1, -0.799f, 2.399f, d0, 2);
        k.f = rgb2;
        Rgb rgb3 = new Rgb("scRGB IEC 61966-2-2:2003", arr_f, r.INSTANCE.getD65(), 1.0, -0.5f, 7.499f, 3);
        k.g = rgb3;
        D d2 = new D(2.222222, 0.909918, 0.090082, 0.222222, 0.081, 0.0, 0.0, 0x60, null);
        Rgb rgb4 = new Rgb("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, r.INSTANCE.getD65(), d2, 4);
        k.h = rgb4;
        D d3 = new D(2.222222, 0.90967, 0.09033, 0.222222, 0.08145, 0.0, 0.0, 0x60, null);
        Rgb rgb5 = new Rgb("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, r.INSTANCE.getD65(), d3, 5);
        k.i = rgb5;
        E e0 = new E(0.314f, 0.351f);
        Rgb rgb6 = new Rgb("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, e0, 2.6, 0.0f, 1.0f, 6);
        k.j = rgb6;
        Rgb rgb7 = new Rgb("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, r.INSTANCE.getD65(), d0, 7);
        k.k = rgb7;
        Rgb rgb8 = new Rgb("NTSC (1953)", arr_f1, r.INSTANCE.getC(), new D(2.222222, 0.909918, 0.090082, 0.222222, 0.081, 0.0, 0.0, 0x60, null), 8);
        k.l = rgb8;
        D d4 = new D(2.222222, 0.909918, 0.090082, 0.222222, 0.081, 0.0, 0.0, 0x60, null);
        Rgb rgb9 = new Rgb("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, r.INSTANCE.getD65(), d4, 9);
        k.m = rgb9;
        Rgb rgb10 = new Rgb("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, r.INSTANCE.getD65(), 2.2, 0.0f, 1.0f, 10);
        k.n = rgb10;
        E e1 = r.INSTANCE.getD50();
        D d5 = new D(1.8, 1.0, 0.0, 0.0625, 0.031248, 0.0, 0.0, 0x60, null);
        Rgb rgb11 = new Rgb("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 0.0001f}, e1, d5, 11);
        k.o = rgb11;
        E e2 = r.INSTANCE.getD60();
        Rgb rgb12 = new Rgb("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 0.0001f, -0.077f}, e2, 1.0, -65504.0f, 65504.0f, 12);
        k.p = rgb12;
        E e3 = r.INSTANCE.getD60();
        Rgb rgb13 = new Rgb("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, e3, 1.0, -65504.0f, 65504.0f, 13);
        k.q = rgb13;
        F f0 = new F("Generic XYZ", 14);
        k.r = f0;
        t t0 = new t("Generic L*a*b*", 15);
        k.s = t0;
        Rgb rgb14 = new Rgb("None", arr_f, r.INSTANCE.getD65(), d1, 16);
        k.t = rgb14;
        v v0 = new v("Oklab", 17);
        k.u = v0;
        k.v = new i[]{rgb0, rgb1, rgb2, rgb3, rgb4, rgb5, rgb6, rgb7, rgb8, rgb9, rgb10, rgb11, rgb12, rgb13, f0, t0, rgb14, v0};
    }

    public final Rgb getAces() {
        return k.p;
    }

    public final Rgb getAcescg() {
        return k.q;
    }

    public final Rgb getAdobeRgb() {
        return k.n;
    }

    public final Rgb getBt2020() {
        return k.i;
    }

    public final Rgb getBt709() {
        return k.h;
    }

    public final i getCieLab() {
        return k.s;
    }

    public final i getCieXyz() {
        return k.r;
    }

    public final i getColorSpace$ui_graphics_release(int v) {
        return this.getColorSpacesArray$ui_graphics_release()[v];
    }

    public final i[] getColorSpacesArray$ui_graphics_release() {
        return k.v;
    }

    public final Rgb getDciP3() {
        return k.j;
    }

    public final Rgb getDisplayP3() {
        return k.k;
    }

    public final Rgb getExtendedSrgb() {
        return k.f;
    }

    public final Rgb getLinearExtendedSrgb() {
        return k.g;
    }

    public final Rgb getLinearSrgb() {
        return k.e;
    }

    public final Rgb getNtsc1953() {
        return k.l;
    }

    public final float[] getNtsc1953Primaries$ui_graphics_release() {
        return k.b;
    }

    public final i getOklab() {
        return k.u;
    }

    public final Rgb getProPhotoRgb() {
        return k.o;
    }

    public final Rgb getSmpteC() {
        return k.m;
    }

    public final Rgb getSrgb() {
        return k.d;
    }

    public final float[] getSrgbPrimaries$ui_graphics_release() {
        return k.a;
    }

    public final D getSrgbTransferParameters$ui_graphics_release() {
        return k.c;
    }

    public final Rgb getUnspecified$ui_graphics_release() {
        return k.t;
    }

    public final i match(float[] arr_f, D d0) {
        i[] arr_i = k.v;
        for(int v = 0; v < arr_i.length; ++v) {
            i i0 = arr_i[v];
            if(g.equals-impl0(i0.getModel-xdoWZVw(), g.Companion.getRgb-xdoWZVw())) {
                i i1 = j.adapt$default(i0, r.INSTANCE.getD50(), null, 2, null);
                A.checkNotNull(i1, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
                if(j.compare(arr_f, ((Rgb)i1).getTransform$ui_graphics_release()) && j.compare(d0, ((Rgb)i1).getTransferParameters())) {
                    return i0;
                }
            }
        }
        return null;
    }
}

