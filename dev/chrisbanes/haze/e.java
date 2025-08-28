package dev.chrisbanes.haze;

import androidx.compose.ui.graphics.b0;

public final class e {
    public static final int $stable = 0;
    public static final e INSTANCE = null;
    public static final float a = 0.0f;
    public static final float noiseFactor = 0.15f;
    public static final float tintAlpha = 0.7f;

    static {
        e.INSTANCE = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
        e.a = 20.0f;
    }

    public final float getBlurRadius-D9Ej5fM() {
        return e.a;
    }

    public final j style-gs-jSAA(long v, long v1, float f, float f1) {
        return new j(v1, f, f1, null);
    }

    public static j style-gs-jSAA$default(e e0, long v, long v1, float f, float f1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = b0.Companion.getUnspecified-0d7_KjU();
        }
        if((v2 & 2) != 0) {
            v1 = e0.tint-l2rxGTc(v);
        }
        if((v2 & 4) != 0) {
            f = e.a;
        }
        if((v2 & 8) != 0) {
            f1 = 0.15f;
        }
        return e0.style-gs-jSAA(v, v1, f, f1);
    }

    public final long tint-l2rxGTc(long v) {
        return v == b0.Companion.getUnspecified-0d7_KjU() ? v : b0.copy-wmQWz5c$default(v, b0.getAlpha-impl(v) * 0.7f, 0.0f, 0.0f, 0.0f, 14, null);
    }
}

