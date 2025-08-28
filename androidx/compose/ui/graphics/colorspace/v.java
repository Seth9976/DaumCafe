package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.e0;
import i0.b;

public final class v extends i {
    public static final u Companion;
    public static final float[] d;
    public static final float[] e;
    public static final float[] f;
    public static final float[] g;

    static {
        v.Companion = new u(null);
        float[] arr_f = r.INSTANCE.getD50().toXyz$ui_graphics_release();
        float[] arr_f1 = r.INSTANCE.getD65().toXyz$ui_graphics_release();
        float[] arr_f2 = j.chromaticAdaptation(e.Companion.getBradford().getTransform$ui_graphics_release(), arr_f, arr_f1);
        float[] arr_f3 = j.mul3x3(new float[]{0.818933f, 0.032985f, 0.0482f, 0.361867f, 0.929312f, 0.264366f, -0.12886f, 0.036146f, 0.633852f}, arr_f2);
        v.d = arr_f3;
        float[] arr_f4 = {0.210454f, 1.977998f, 0.025904f, 0.793618f, -2.428592f, 0.782772f, -0.004072f, 0.450594f, -0.808676f};
        v.e = arr_f4;
        v.f = j.inverse3x3(arr_f3);
        v.g = j.inverse3x3(arr_f4);
    }

    public v(String s, int v) {
        super(s, g.Companion.getLab-xdoWZVw(), v, null);
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public float[] fromXyz(float[] arr_f) {
        j.mul3x3Float3(v.d, arr_f);
        arr_f[0] = b.fastCbrt(arr_f[0]);
        arr_f[1] = b.fastCbrt(arr_f[1]);
        arr_f[2] = b.fastCbrt(arr_f[2]);
        j.mul3x3Float3(v.e, arr_f);
        return arr_f;
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public float getMaxValue(int v) {
        return v == 0 ? 1.0f : 0.5f;
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public float getMinValue(int v) {
        return v == 0 ? 0.0f : -0.5f;
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public boolean isWideGamut() {
        return true;
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public long toXy$ui_graphics_release(float f, float f1, float f2) {
        if(f < 0.0f) {
            f = 0.0f;
        }
        if(f > 1.0f) {
            f = 1.0f;
        }
        if(f1 < -0.5f) {
            f1 = -0.5f;
        }
        float f3 = 0.5f;
        if(f1 > 0.5f) {
            f1 = 0.5f;
        }
        if(f2 < -0.5f) {
            f2 = -0.5f;
        }
        if(f2 <= 0.5f) {
            f3 = f2;
        }
        float f4 = v.g[6] * f3 + (v.g[3] * f1 + v.g[0] * f);
        float f5 = v.g[7] * f3 + (v.g[4] * f1 + v.g[1] * f);
        float f6 = v.g[8] * f3 + (v.g[5] * f1 + v.g[2] * f);
        float f7 = f4 * f4 * f4;
        float f8 = f5 * f5 * f5;
        float f9 = f6 * f6 * f6;
        return ((long)Float.floatToRawIntBits(v.f[7] * f9 + (v.f[4] * f8 + v.f[1] * f7))) & 0xFFFFFFFFL | ((long)Float.floatToRawIntBits(v.f[6] * f9 + (v.f[3] * f8 + v.f[0] * f7))) << 0x20;
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public float[] toXyz(float[] arr_f) {
        float f = arr_f[0];
        if(f < 0.0f) {
            f = 0.0f;
        }
        if(f > 1.0f) {
            f = 1.0f;
        }
        arr_f[0] = f;
        float f1 = arr_f[1];
        float f2 = -0.5f;
        if(f1 < -0.5f) {
            f1 = -0.5f;
        }
        float f3 = 0.5f;
        if(f1 > 0.5f) {
            f1 = 0.5f;
        }
        arr_f[1] = f1;
        float f4 = arr_f[2];
        if(f4 >= -0.5f) {
            f2 = f4;
        }
        if(f2 <= 0.5f) {
            f3 = f2;
        }
        arr_f[2] = f3;
        j.mul3x3Float3(v.g, arr_f);
        float f5 = arr_f[0];
        arr_f[0] = f5 * f5 * f5;
        float f6 = arr_f[1];
        arr_f[1] = f6 * f6 * f6;
        float f7 = arr_f[2];
        arr_f[2] = f7 * f7 * f7;
        j.mul3x3Float3(v.f, arr_f);
        return arr_f;
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public float toZ$ui_graphics_release(float f, float f1, float f2) {
        if(f < 0.0f) {
            f = 0.0f;
        }
        if(f > 1.0f) {
            f = 1.0f;
        }
        if(f1 < -0.5f) {
            f1 = -0.5f;
        }
        float f3 = 0.5f;
        if(f1 > 0.5f) {
            f1 = 0.5f;
        }
        if(f2 < -0.5f) {
            f2 = -0.5f;
        }
        if(f2 <= 0.5f) {
            f3 = f2;
        }
        float f4 = v.g[6] * f3 + (v.g[3] * f1 + v.g[0] * f);
        float f5 = v.g[7] * f3 + (v.g[4] * f1 + v.g[1] * f);
        float f6 = v.g[8] * f3 + (v.g[5] * f1 + v.g[2] * f);
        return v.f[8] * (f6 * f6 * f6) + (v.f[5] * (f5 * f5 * f5) + v.f[2] * (f4 * f4 * f4));
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public long xyzaToColor-JlNiLsg$ui_graphics_release(float f, float f1, float f2, float f3, i i0) {
        float f4 = v.d[6] * f2 + (v.d[3] * f1 + v.d[0] * f);
        float f5 = v.d[7] * f2 + (v.d[4] * f1 + v.d[1] * f);
        float f6 = v.d[8] * f2 + (v.d[5] * f1 + v.d[2] * f);
        float f7 = b.fastCbrt(f4);
        float f8 = b.fastCbrt(f5);
        float f9 = b.fastCbrt(f6);
        return e0.Color(v.e[6] * f9 + (v.e[3] * f8 + v.e[0] * f7), v.e[7] * f9 + (v.e[4] * f8 + v.e[1] * f7), v.e[8] * f9 + (v.e[5] * f8 + v.e[2] * f7), f3, i0);
    }
}

