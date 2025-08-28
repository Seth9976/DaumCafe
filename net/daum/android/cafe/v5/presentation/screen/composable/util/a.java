package net.daum.android.cafe.v5.presentation.screen.composable.util;

import Z7.B;
import g0.j;

public abstract class a {
    public static final float animateDpSize-73KfpEQ(float f, float f1, float f2, float f3, float f4) {
        return j.constructor-impl(j.constructor-impl((f2 - f1) * B.coerceIn((f - f3) / (f4 - f3), 0.0f, 1.0f)) + f1);
    }

    public static float animateDpSize-73KfpEQ$default(float f, float f1, float f2, float f3, float f4, int v, Object object0) {
        if((v & 4) != 0) {
            f3 = 0.0f;
        }
        if((v & 8) != 0) {
            f4 = 1.0f;
        }
        return a.animateDpSize-73KfpEQ(f, f1, f2, f3, f4);
    }

    public static final float animateFadeIn(float f, float f1, float f2, float f3) {
        return B.coerceIn((f - f2) / (f3 - f2) * f1, 0.0f, f1);
    }

    public static float animateFadeIn$default(float f, float f1, float f2, float f3, int v, Object object0) {
        if((v & 1) != 0) {
            f1 = 1.0f;
        }
        if((v & 2) != 0) {
            f2 = 0.0f;
        }
        if((v & 4) != 0) {
            f3 = 1.0f;
        }
        return a.animateFadeIn(f, f1, f2, f3);
    }

    public static final float animateFadeOut(float f, float f1, float f2) {
        return 1.0f - B.coerceIn((f - f1) / (f2 - f1), 0.0f, 1.0f);
    }

    public static float animateFadeOut$default(float f, float f1, float f2, int v, Object object0) {
        if((v & 1) != 0) {
            f1 = 0.0f;
        }
        if((v & 2) != 0) {
            f2 = 1.0f;
        }
        return a.animateFadeOut(f, f1, f2);
    }

    public static final int animateIntOffset(float f, float f1) {
        return (int)B.coerceIn(f * f1, 0.0f, f1);
    }
}

