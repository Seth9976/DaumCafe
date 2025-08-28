package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.e0;

public final class t extends i {
    public static final s Companion;

    static {
        t.Companion = new s(null);
    }

    public t(String s, int v) {
        super(s, g.Companion.getLab-xdoWZVw(), v, null);
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public float[] fromXyz(float[] arr_f) {
        float f = arr_f[0] / r.INSTANCE.getD50Xyz$ui_graphics_release()[0];
        float f1 = arr_f[1] / r.INSTANCE.getD50Xyz$ui_graphics_release()[1];
        float f2 = arr_f[2] / r.INSTANCE.getD50Xyz$ui_graphics_release()[2];
        float f3 = f1 > 0.008856f ? ((float)Math.cbrt(f1)) : f1 * 7.787037f + 0.137931f;
        float f4 = 116.0f * f3 - 16.0f;
        float f5 = ((Float.compare(f, 0.008856f) <= 0 ? f * 7.787037f + 0.137931f : ((float)Math.cbrt(f))) - f3) * 500.0f;
        float f6 = (f3 - (f2 > 0.008856f ? ((float)Math.cbrt(f2)) : f2 * 7.787037f + 0.137931f)) * 200.0f;
        if(f4 < 0.0f) {
            f4 = 0.0f;
        }
        if(f4 > 100.0f) {
            f4 = 100.0f;
        }
        arr_f[0] = f4;
        if(f5 < -128.0f) {
            f5 = -128.0f;
        }
        float f7 = 128.0f;
        if(f5 > 128.0f) {
            f5 = 128.0f;
        }
        arr_f[1] = f5;
        if(f6 < -128.0f) {
            f6 = -128.0f;
        }
        if(f6 <= 128.0f) {
            f7 = f6;
        }
        arr_f[2] = f7;
        return arr_f;
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public float getMaxValue(int v) {
        return v == 0 ? 100.0f : 128.0f;
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public float getMinValue(int v) {
        return v == 0 ? 0.0f : -128.0f;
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
        if(f > 100.0f) {
            f = 100.0f;
        }
        if(f1 < -128.0f) {
            f1 = -128.0f;
        }
        if(f1 > 128.0f) {
            f1 = 128.0f;
        }
        float f3 = (f + 16.0f) / 116.0f;
        float f4 = f1 * 0.002f + f3;
        float f5 = Float.compare(f4, 0.206897f) <= 0 ? (f4 - 0.137931f) * 0.128419f : f4 * f4 * f4;
        return f3 > 0.206897f ? ((long)Float.floatToRawIntBits(f3 * f3 * f3 * r.INSTANCE.getD50Xyz$ui_graphics_release()[1])) & 0xFFFFFFFFL | ((long)Float.floatToRawIntBits(f5 * r.INSTANCE.getD50Xyz$ui_graphics_release()[0])) << 0x20 : ((long)Float.floatToRawIntBits((f3 - 0.137931f) * 0.128419f * r.INSTANCE.getD50Xyz$ui_graphics_release()[1])) & 0xFFFFFFFFL | ((long)Float.floatToRawIntBits(f5 * r.INSTANCE.getD50Xyz$ui_graphics_release()[0])) << 0x20;
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public float[] toXyz(float[] arr_f) {
        float f = arr_f[0];
        if(f < 0.0f) {
            f = 0.0f;
        }
        if(f > 100.0f) {
            f = 100.0f;
        }
        arr_f[0] = f;
        float f1 = arr_f[1];
        float f2 = -128.0f;
        if(f1 < -128.0f) {
            f1 = -128.0f;
        }
        float f3 = 128.0f;
        if(f1 > 128.0f) {
            f1 = 128.0f;
        }
        arr_f[1] = f1;
        float f4 = arr_f[2];
        if(f4 >= -128.0f) {
            f2 = f4;
        }
        if(f2 <= 128.0f) {
            f3 = f2;
        }
        arr_f[2] = f3;
        float f5 = (f + 16.0f) / 116.0f;
        float f6 = f1 * 0.002f + f5;
        float f7 = f5 - f3 * 0.005f;
        arr_f[0] = (Float.compare(f6, 0.206897f) <= 0 ? (f6 - 0.137931f) * 0.128419f : f6 * f6 * f6) * r.INSTANCE.getD50Xyz$ui_graphics_release()[0];
        arr_f[1] = (f5 > 0.206897f ? f5 * f5 * f5 : (f5 - 0.137931f) * 0.128419f) * r.INSTANCE.getD50Xyz$ui_graphics_release()[1];
        arr_f[2] = (f7 > 0.206897f ? f7 * f7 * f7 : (f7 - 0.137931f) * 0.128419f) * r.INSTANCE.getD50Xyz$ui_graphics_release()[2];
        return arr_f;
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public float toZ$ui_graphics_release(float f, float f1, float f2) {
        if(f < 0.0f) {
            f = 0.0f;
        }
        if(f > 100.0f) {
            f = 100.0f;
        }
        if(f2 < -128.0f) {
            f2 = -128.0f;
        }
        if(f2 > 128.0f) {
            f2 = 128.0f;
        }
        float f3 = (f + 16.0f) / 116.0f - f2 * 0.005f;
        return f3 > 0.206897f ? f3 * f3 * f3 * r.INSTANCE.getD50Xyz$ui_graphics_release()[2] : 0.128419f * (f3 - 0.137931f) * r.INSTANCE.getD50Xyz$ui_graphics_release()[2];
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public long xyzaToColor-JlNiLsg$ui_graphics_release(float f, float f1, float f2, float f3, i i0) {
        float f4 = f / r.INSTANCE.getD50Xyz$ui_graphics_release()[0];
        float f5 = f1 / r.INSTANCE.getD50Xyz$ui_graphics_release()[1];
        float f6 = f2 / r.INSTANCE.getD50Xyz$ui_graphics_release()[2];
        float f7 = f5 > 0.008856f ? ((float)Math.cbrt(f5)) : f5 * 7.787037f + 0.137931f;
        float f8 = 116.0f * f7 - 16.0f;
        float f9 = ((Float.compare(f4, 0.008856f) <= 0 ? f4 * 7.787037f + 0.137931f : ((float)Math.cbrt(f4))) - f7) * 500.0f;
        float f10 = (f7 - (f6 > 0.008856f ? ((float)Math.cbrt(f6)) : f6 * 7.787037f + 0.137931f)) * 200.0f;
        if(f8 < 0.0f) {
            f8 = 0.0f;
        }
        if(f8 > 100.0f) {
            f8 = 100.0f;
        }
        if(f9 < -128.0f) {
            f9 = -128.0f;
        }
        float f11 = 128.0f;
        if(f9 > 128.0f) {
            f9 = 128.0f;
        }
        if(f10 < -128.0f) {
            f10 = -128.0f;
        }
        if(f10 <= 128.0f) {
            f11 = f10;
        }
        return e0.Color(f8, f9, f11, f3, i0);
    }
}

